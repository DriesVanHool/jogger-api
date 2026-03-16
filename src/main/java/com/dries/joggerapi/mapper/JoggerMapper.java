package com.dries.joggerapi.mapper;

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
}
