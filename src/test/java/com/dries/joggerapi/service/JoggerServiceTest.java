package com.dries.joggerapi.service;

import com.dries.joggerapi.model.Jogger;
import com.dries.joggerapi.repository.JoggerRepository;
import com.dries.joggerapi.util.JoggerNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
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
