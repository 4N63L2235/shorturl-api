
package com.portafolio.shorturl.service;

import com.portafolio.shorturl.dto.CreateLinkRequest;
import com.portafolio.shorturl.dto.LinkResponse;
import com.portafolio.shorturl.entity.Link;
import com.portafolio.shorturl.exception.ResourceNotFoundException;
import com.portafolio.shorturl.repository.LinkRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LinkServiceTest {

    @Mock
    private LinkRepository repository;

    @InjectMocks
    private LinkService service;

    @Test
    void shouldCreateShortLink() {
        when(repository.findByCode(anyString()))
                .thenReturn(Optional.empty());

        when(repository.save(any(Link.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        CreateLinkRequest request =
                new CreateLinkRequest("https://google.com");

        LinkResponse response = service.create(request);

        assertNotNull(response);
        assertEquals("https://google.com", response.originalUrl());
        assertNotNull(response.code());
        assertEquals(7, response.code().length());
        assertTrue(response.shortUrl().contains(response.code()));

        verify(repository).save(any(Link.class));
    }

    @Test
    void shouldGetLinkByCode() {
        Link link = new Link("https://google.com", "abc1234");

        when(repository.findByCode("abc1234"))
                .thenReturn(Optional.of(link));

        LinkResponse response = service.get("abc1234");

        assertEquals("https://google.com", response.originalUrl());
        assertEquals("abc1234", response.code());

        verify(repository).findByCode("abc1234");
    }

    @Test
    void shouldRegisterVisit() {
        Link link = new Link("https://google.com", "abc1234");

        when(repository.findByCode("abc1234"))
                .thenReturn(Optional.of(link));

        String originalUrl = service.visit("abc1234");

        assertEquals("https://google.com", originalUrl);
        assertEquals(1, link.getVisits());

        verify(repository).save(link);
    }

    @Test
    void shouldThrowExceptionWhenLinkDoesNotExist() {
        when(repository.findByCode("inexistente"))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> service.get("inexistente")
        );
    }
}
