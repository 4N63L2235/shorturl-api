package com.portafolio.shorturl.controller;

import com.portafolio.shorturl.dto.CreateLinkRequest;
import com.portafolio.shorturl.dto.LinkResponse;
import com.portafolio.shorturl.service.LinkService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(LinkController.class)
class LinkControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private LinkService service;

    @Test
    void shouldCreateLink() throws Exception {
        LinkResponse response = new LinkResponse(
                1L,
                "https://google.com",
                "abc123",
                0L,
                "http://localhost:8080/abc123"
        );

        when(service.create(any(CreateLinkRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/links")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "originalUrl": "https://google.com"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.originalUrl").value("https://google.com"))
                .andExpect(jsonPath("$.code").value("abc123"))
                .andExpect(jsonPath("$.visits").value(0))
                .andExpect(jsonPath("$.shortUrl").value("http://localhost:8080/abc123"));
    }

    @Test
    void shouldGetAllLinks() throws Exception {
        LinkResponse response = new LinkResponse(
                1L,
                "https://google.com",
                "abc123",
                5L,
                "http://localhost:8080/abc123"
        );

        when(service.all()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/links"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].code").value("abc123"))
                .andExpect(jsonPath("$[0].visits").value(5));
    }

    @Test
    void shouldGetLinkByCode() throws Exception {
        LinkResponse response = new LinkResponse(
                1L,
                "https://google.com",
                "abc123",
                3L,
                "http://localhost:8080/abc123"
        );

        when(service.get("abc123")).thenReturn(response);

        mockMvc.perform(get("/api/links/abc123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.originalUrl").value("https://google.com"))
                .andExpect(jsonPath("$.code").value("abc123"));
    }

    @Test
    void shouldRedirectWhenVisitingLink() throws Exception {
        when(service.visit("abc123"))
                .thenReturn("https://google.com");

        mockMvc.perform(get("/api/links/abc123/visit"))
                .andExpect(status().isFound())
                .andExpect(header().string("Location", "https://google.com"));
    }
}
