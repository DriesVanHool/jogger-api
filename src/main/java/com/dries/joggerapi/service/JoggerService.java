package com.dries.joggerapi.service;

import com.dries.joggerapi.dto.JoggerResponseDto;
import com.dries.joggerapi.mapper.JoggerMapper;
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
        joggerRepository.findById(id).orElseThrow(() -> new JoggerNotFoundException(id));
        joggerRepository.deleteById(id);
    }
}
