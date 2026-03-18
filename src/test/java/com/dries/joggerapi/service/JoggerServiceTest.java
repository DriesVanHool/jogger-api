package com.dries.joggerapi.service;

import com.dries.joggerapi.dto.JoggerRequestDto;
import com.dries.joggerapi.dto.JoggerResponseDto;
import com.dries.joggerapi.model.Gender;
import com.dries.joggerapi.model.Jogger;
import com.dries.joggerapi.model.Time;
import com.dries.joggerapi.repository.JoggerRepository;
import com.dries.joggerapi.util.JoggerNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class JoggerServiceTest {

    @Mock
    private JoggerRepository joggerRepository;

    @InjectMocks
    private JoggerService joggerService;

    @Test
    void createJoggerSavesAndReturnsResponseDto() {
        Time time = new Time();
        time.setMinutes(21);
        time.setSeconds(45);

        JoggerRequestDto requestDto = new JoggerRequestDto();
        requestDto.setBibNumber(12);
        requestDto.setName("Samwise Fastgee");
        requestDto.setYearOfBirth(1990);
        requestDto.setLocation("Brecht");
        requestDto.setTime(time);
        requestDto.setGender(Gender.MAN);

        Jogger savedJogger = new Jogger();
        savedJogger.setId(1L);
        savedJogger.setBibNumber(12);
        savedJogger.setName("Samwise Fastgee");
        savedJogger.setYearOfBirth(1990);
        savedJogger.setLocation("Brecht");
        savedJogger.setTime(time);
        savedJogger.setGender(Gender.MAN);

        when(joggerRepository.save(any(Jogger.class))).thenReturn(savedJogger);

        JoggerResponseDto responseDto = joggerService.createJogger(requestDto);

        assertEquals("Samwise Fastgee", responseDto.getName());
        assertEquals(12, responseDto.getBibNumber());
        assertEquals(1990, responseDto.getYearOfBirth());
        assertEquals("No club", responseDto.getClubName());
        verify(joggerRepository).save(any(Jogger.class));
    }

    @Test
    void deleteJoggerDeletesExistingJogger() {
        Long joggerId = 1L;
        Jogger jogger = new Jogger();
        jogger.setId(joggerId);
        when(joggerRepository.findById(joggerId)).thenReturn(Optional.of(jogger));

        joggerService.deleteJogger(joggerId);

        verify(joggerRepository).deleteById(joggerId);
    }

    @Test
    void deleteJoggerThrowsWhenJoggerDoesNotExist() {
        Long joggerId = 99L;
        when(joggerRepository.findById(joggerId)).thenReturn(Optional.empty());

        assertThrows(JoggerNotFoundException.class, () -> joggerService.deleteJogger(joggerId));

        verify(joggerRepository, never()).deleteById(joggerId);
    }
}
