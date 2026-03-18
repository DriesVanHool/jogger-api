package com.dries.joggerapi.mapper;

import com.dries.joggerapi.dto.JoggerRequestDto;
import com.dries.joggerapi.dto.JoggerResponseDto;
import com.dries.joggerapi.model.Jogger;

public class JoggerMapper {

    public static JoggerResponseDto mapJoggerToResponseDto(Jogger jogger){
        JoggerResponseDto joggerResponseDTO = new JoggerResponseDto();
        joggerResponseDTO.setName(jogger.getName());
        joggerResponseDTO.setBibNumber(jogger.getBibNumber());
        joggerResponseDTO.setYearOfBirth(jogger.getYearOfBirth());
        if (jogger.getClub() != null){
            joggerResponseDTO.setClubName(jogger.getClub().getName());
        } else {
            joggerResponseDTO.setClubName("No club");
        }
        return joggerResponseDTO;
    }

    public static Jogger mapRequestDtoToJogger(JoggerRequestDto joggerRequestDto) {
        Jogger jogger = new Jogger();
        updateJoggerFromRequestDto(jogger, joggerRequestDto);
        return jogger;
    }

    public static void updateJoggerFromRequestDto(Jogger jogger, JoggerRequestDto joggerRequestDto) {
        jogger.setBibNumber(joggerRequestDto.getBibNumber());
        jogger.setName(joggerRequestDto.getName());
        jogger.setYearOfBirth(joggerRequestDto.getYearOfBirth());
        jogger.setLocation(joggerRequestDto.getLocation());
        jogger.setTime(joggerRequestDto.getTime());
        jogger.setGender(joggerRequestDto.getGender());
    }
}
