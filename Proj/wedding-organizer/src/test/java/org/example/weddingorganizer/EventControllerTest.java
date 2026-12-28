package org.example.weddingorganizer;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class EventControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testGetEventByIdReturnsSeededEvent() throws Exception {
        mockMvc.perform(get("/api/events/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Nunta Ana & Andrei"));
    }

    @Test
    void testGetSummaryForSeededEvent() throws Exception {
        mockMvc.perform(get("/api/events/1/summary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalBudget").value(44500.0))
                .andExpect(jsonPath("$.paidBudget").value(19500.0))
                .andExpect(jsonPath("$.totalGuests").value(30));
    }

    @Test
    void testGetNonExistentEventReturns404() throws Exception {
        mockMvc.perform(get("/api/events/9999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testCreateRootEventAndVerify() throws Exception {
        String json = "{\"type\": \"zone\", \"name\": \"Botez Test Automat\"}";

        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Botez Test Automat"));
    }
}