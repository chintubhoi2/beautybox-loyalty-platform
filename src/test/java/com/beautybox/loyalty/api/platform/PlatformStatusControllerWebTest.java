package com.beautybox.loyalty.api.platform;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;


@WebMvcTest(PlatformStatusController.class)
public class PlatformStatusControllerWebTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnPlatformStatusOverHttp() throws Exception {
        mockMvc.perform(get("/api/v1/platform/status"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.service").value("loyalty-platform"))
                .andExpect(jsonPath("$.status").value("OK"));
    }
}
