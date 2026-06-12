package com.event;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TracePropagationTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void testTraceIdReceived() throws Exception {
        mockMvc.perform(get("/accounts/acct-123/balance")
                .header("X-Trace-Id", "trace-123"))
               .andExpect(status().isOk());
        // In real setup, assert logs contain "trace-123"
    }
}
