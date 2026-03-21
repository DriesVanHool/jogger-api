package com.dries.joggerapi.controller;

import com.dries.joggerapi.dto.ClubRequestDto;
import com.dries.joggerapi.model.Club;
import com.dries.joggerapi.service.ClubService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/clubs")
public class ClubController {
    private final ClubService clubService;

    public ClubController(ClubService clubService) {
        this.clubService = clubService;
    }

    @GetMapping("/")
    public List<Club> getAllClubs() {
        return clubService.findAll();
    }

    @GetMapping("/{id}")
    public Club getClubById(@PathVariable Long id) {
        return clubService.findClub(id);
    }

    @PostMapping("/")
    @ResponseStatus(HttpStatus.CREATED)
    public Club createClub(@RequestBody ClubRequestDto clubRequestDto) {
        return clubService.createClub(clubRequestDto);
    }
}
