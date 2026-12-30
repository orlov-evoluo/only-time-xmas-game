package com.game;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class FortuneControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void returnsAllFortunes() throws Exception {
        mockMvc.perform(get("/api/fortunes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(30)));
    }

    @Test
    void returnsFortuneById() throws Exception {
        mockMvc.perform(get("/api/fortunes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.text").value("Ваши суставы не будут ныть, так как вы станете много ходить."));
    }

    @Test
    void returnsEnglishFortuneById() throws Exception {
        mockMvc.perform(get("/api/fortunes/1").param("lang", "en"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.text").value("Your joints will feel just fine, because you'll walk for a long time."));
    }

    @Test
    void returnsAllEnglishFortunes() throws Exception {
        mockMvc.perform(get("/api/fortunes").param("lang", "en"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(30)))
                .andExpect(jsonPath("$[0].text").value("Your joints will feel just fine, because you'll walk for a long time."));
    }

    @Test
    void returnsNotFoundForUnknownId() throws Exception {
        mockMvc.perform(get("/api/fortunes/99"))
                .andExpect(status().isNotFound());
    }
}
