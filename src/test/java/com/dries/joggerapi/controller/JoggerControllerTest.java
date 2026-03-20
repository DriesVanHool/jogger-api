package com.dries.joggerapi.controller;

import com.dries.joggerapi.dto.JoggerResponseDto;
import com.dries.joggerapi.service.JoggerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class JoggerControllerTest {

    private MockMvc mockMvc;

    @Mock
    private JoggerService joggerService;

    @InjectMocks
    private JoggerController joggerController;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(joggerController).build();
    }

    @Test
    void getJoggerByIdReturnsJogger() throws Exception {
        JoggerResponseDto responseDto = new JoggerResponseDto();
        responseDto.setName("Samwise Fastgee");
        responseDto.setBibNumber(12);
        responseDto.setYearOfBirth(1990);
        responseDto.setClubName("No club");

        when(joggerService.findJogger(1L)).thenReturn(responseDto);

        mockMvc.perform(get("/api/joggers/{id}", 1L)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.name").value("Samwise Fastgee"))
                .andExpect(jsonPath("$.bibNumber").value(12))
                .andExpect(jsonPath("$.yearOfBirth").value(1990))
                .andExpect(jsonPath("$.clubName").value("No club"));
    }
}
