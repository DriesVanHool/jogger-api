package com.dries.joggerapi.service;

import com.dries.joggerapi.dto.ClubRequestDto;
import com.dries.joggerapi.model.Club;
import com.dries.joggerapi.repository.ClubRepository;
import com.dries.joggerapi.util.ClubNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClubService {
    private final ClubRepository clubRepository;


    public ClubService(ClubRepository clubRepository) {
        this.clubRepository = clubRepository;
    }

    public List<Club> findAll() {
        return clubRepository.findAll();
    }

    public Club findClub(Long id) {
        return clubRepository.findById(id).orElseThrow(() -> new ClubNotFoundException(id));
    }

    public Club createClub(ClubRequestDto clubRequestDto) {
        Club club = new Club();
        club.setName(clubRequestDto.getName());
        club.setLocation(clubRequestDto.getLocation());
        club.setMemberFee(clubRequestDto.getMemberFee());
        return clubRepository.save(club);
    }
}
