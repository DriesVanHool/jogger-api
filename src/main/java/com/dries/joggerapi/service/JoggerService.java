package com.dries.joggerapi.service;

import com.dries.joggerapi.dto.JoggerRequestDto;
import com.dries.joggerapi.dto.JoggerResponseDto;
import com.dries.joggerapi.mapper.JoggerMapper;
import com.dries.joggerapi.model.Jogger;
import com.dries.joggerapi.repository.JoggerRepository;
import com.dries.joggerapi.util.JoggerNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JoggerService {
    private final JoggerRepository joggerRepository;


    public JoggerService(JoggerRepository joggerRepository) {
        this.joggerRepository = joggerRepository;
    }

    public List<JoggerResponseDto> findAll() {
        return joggerRepository.findAll().stream().map(JoggerMapper::mapJoggerToResponseDto).toList();
    }

    public JoggerResponseDto findJogger(Long id) {
        return JoggerMapper.mapJoggerToResponseDto(joggerRepository.findById(id).orElseThrow(() -> new JoggerNotFoundException(id)));
    }

    public void deleteJogger(Long id) {
        findJogger(id);
        joggerRepository.deleteById(id);
    }

    public JoggerResponseDto createJogger(JoggerRequestDto joggerRequestDto) {
        Jogger jogger = JoggerMapper.mapRequestDtoToJogger(joggerRequestDto);
        Jogger savedJogger = joggerRepository.save(jogger);
        return JoggerMapper.mapJoggerToResponseDto(savedJogger);
    }

    public JoggerResponseDto editJogger(Long id, JoggerRequestDto joggerRequestDto) {
        Jogger jogger = joggerRepository.findById(id).orElseThrow(() -> new JoggerNotFoundException(id));
        jogger.setBibNumber(joggerRequestDto.getBibNumber());
        jogger.setName(joggerRequestDto.getName());
        jogger.setYearOfBirth(joggerRequestDto.getYearOfBirth());
        jogger.setLocation(joggerRequestDto.getLocation());
        jogger.setTime(joggerRequestDto.getTime());
        jogger.setGender(joggerRequestDto.getGender());
        Jogger savedJogger = joggerRepository.save(jogger);
        return JoggerMapper.mapJoggerToResponseDto(savedJogger);
    }
}
