package com.example.configchallenge.service;

import com.example.configchallenge.config.StoreProperties;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StoreInfoServiceTest {

    @Mock
    private StoreProperties storeProperties;

    @InjectMocks
    private StoreInfoService storeInfoService;

    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
    private final PrintStream standardOut = System.out;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    @AfterEach
    void tearDown() {
        System.setOut(standardOut);
    }

    @Test
    void testPrintStoreInfo() {
        when(storeProperties.getName()).thenReturn("Mock Store");
        when(storeProperties.getCity()).thenReturn("Mock City");
        when(storeProperties.getCurrency()).thenReturn("USD");
        when(storeProperties.getMaxDailyOrder()).thenReturn(50);
        when(storeProperties.getActive()).thenReturn(true);

        storeInfoService.printStoreInfo();
        String output = outputStreamCaptor.toString();

        assertTrue(output.contains("Store Name      : Mock Store"));
        assertTrue(output.contains("Store City      : Mock City"));
        assertTrue(output.contains("Currency        : USD"));
        assertTrue(output.contains("Max Daily Order : 50"));
        assertTrue(output.contains("Active          : true"));
    }
}