package com.dries.joggerapi.controller;

import com.dries.joggerapi.dto.JoggerRequestDto;
import com.dries.joggerapi.dto.JoggerResponseDto;
import com.dries.joggerapi.service.JoggerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/joggers")
public class JoggerController {
    private final JoggerService joggerService;

    public JoggerController(JoggerService joggerService){
        this.joggerService = joggerService;
    }

    @GetMapping("/")
    public List<JoggerResponseDto> getAllJoggers() { return joggerService.findAll(); }

    @GetMapping("/{id}")
    public JoggerResponseDto getJoggerById(@PathVariable Long id) { return joggerService.findJogger(id); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJogger(@PathVariable Long id) {
        joggerService.deleteJogger(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/")
    @ResponseStatus(HttpStatus.CREATED)
    public JoggerResponseDto createJogger(@RequestBody JoggerRequestDto joggerRequestDto) {
        return joggerService.createJogger(joggerRequestDto);
    }

    @PutMapping("/{id}")
    public JoggerResponseDto editJogger(@PathVariable Long id, @RequestBody JoggerRequestDto joggerRequestDto) {
        return joggerService.editJogger(id, joggerRequestDto);
    }
}
