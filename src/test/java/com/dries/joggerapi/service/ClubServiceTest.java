package com.dries.joggerapi.service;

import com.dries.joggerapi.dto.ClubRequestDto;
import com.dries.joggerapi.model.Club;
import com.dries.joggerapi.repository.ClubRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClubServiceTest {

    @Mock
    private ClubRepository clubRepository;

    @InjectMocks
    private ClubService clubService;

    @Test
    void createClubSavesAndReturnsClub() {
        ClubRequestDto requestDto = new ClubRequestDto();
        requestDto.setName("Bree Running Club");
        requestDto.setLocation("Bree");
        requestDto.setMemberFee(25.0);

        Club savedClub = new Club();
        savedClub.setId(1L);
        savedClub.setName("Bree Running Club");
        savedClub.setLocation("Bree");
        savedClub.setMemberFee(25.0);

        when(clubRepository.save(any(Club.class))).thenReturn(savedClub);

        Club result = clubService.createClub(requestDto);

        assertEquals("Bree Running Club", result.getName());
        assertEquals("Bree", result.getLocation());
        assertEquals(25.0, result.getMemberFee());
        verify(clubRepository).save(any(Club.class));
    }
}
