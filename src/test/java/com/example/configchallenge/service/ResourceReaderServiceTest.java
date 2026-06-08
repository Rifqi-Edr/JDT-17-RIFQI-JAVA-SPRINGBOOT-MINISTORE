package com.example.configchallenge.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ResourceReaderServiceTest {

    @Mock
    private ResourceLoader resourceLoader;

    @Mock
    private Resource resource;

    @InjectMocks
    private ResourceReaderService resourceReaderService;

    @Test
    void testReadBanner_Success() throws IOException {
        String expectedBanner = "TEST BANNER";
        InputStream inputStream = new ByteArrayInputStream(expectedBanner.getBytes(StandardCharsets.UTF_8));

        when(resourceLoader.getResource("classpath:banner-store.txt")).thenReturn(resource);
        when(resource.getInputStream()).thenReturn(inputStream);

        String result = resourceReaderService.readBanner();

        assertEquals(expectedBanner, result);
    }

    @Test
    void testReadBanner_ThrowsIOException() throws IOException {
        when(resourceLoader.getResource("classpath:banner-store.txt")).thenReturn(resource);
        when(resource.getInputStream()).thenThrow(new IOException("File not found"));

        String result = resourceReaderService.readBanner();

        assertEquals("Error: Could not load banner file.", result);
    }
}