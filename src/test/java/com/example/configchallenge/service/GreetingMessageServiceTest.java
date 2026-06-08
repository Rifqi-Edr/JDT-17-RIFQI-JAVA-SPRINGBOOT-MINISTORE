package com.example.configchallenge.service;

import com.example.configchallenge.config.StoreProperties;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.MessageSource;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GreetingMessageServiceTest {

    @Mock
    private MessageSource messageSource;

    @Mock
    private StoreProperties storeProperties;

    @InjectMocks
    private GreetingMessageService greetingMessageService;

    @Test
    void testGetGreeting_English() {
        when(storeProperties.getName()).thenReturn("Test Store");
        when(storeProperties.getCity()).thenReturn("Test City");

        when(messageSource.getMessage(
                eq("store.greeting"),
                any(Object[].class),
                eq(Locale.ENGLISH))
        ).thenReturn("Welcome to Test Store located in Test City");

        String result = greetingMessageService.getGreeting(Locale.ENGLISH);

        assertEquals("Welcome to Test Store located in Test City", result);
    }

    @Test
    void testGetStatus_WhenActive() {
        when(storeProperties.getActive()).thenReturn(true);
        when(messageSource.getMessage("store.status.active", null, Locale.ENGLISH))
                .thenReturn("Store is currently active");

        String result = greetingMessageService.getStatus(Locale.ENGLISH);

        assertEquals("Store is currently active", result);
    }

    @Test
    void testGetStatus_WhenInactive() {
        when(storeProperties.getActive()).thenReturn(false);
        when(messageSource.getMessage("store.status.inactive", null, Locale.ENGLISH))
                .thenReturn("Store is currently inactive");

        String result = greetingMessageService.getStatus(Locale.ENGLISH);

        assertEquals("Store is currently inactive", result);
    }
}