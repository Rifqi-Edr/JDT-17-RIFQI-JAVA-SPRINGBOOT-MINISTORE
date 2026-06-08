package com.example.configchallenge.runner;

import com.example.configchallenge.service.GreetingMessageService;
import com.example.configchallenge.service.ResourceReaderService;
import com.example.configchallenge.service.StoreInfoService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
public class AppRunner {

    private final StoreInfoService storeInfoService;
    private final ResourceReaderService resourceReaderService;
    private final GreetingMessageService greetingMessageService;

    public AppRunner(
            StoreInfoService storeInfoService,
            ResourceReaderService resourceReaderService,
            GreetingMessageService greetingMessageService
    ) {
        this.storeInfoService = storeInfoService;
        this.resourceReaderService = resourceReaderService;
        this.greetingMessageService = greetingMessageService;
    }

    public void run() {
        System.out.println(resourceReaderService.readBanner());
        System.out.println();

        storeInfoService.printStoreInfo();
        System.out.println();

        System.out.println("[EN] " + greetingMessageService.getGreeting(Locale.ENGLISH));
        System.out.println(greetingMessageService.getStatus(Locale.ENGLISH));
        System.out.println();

        Locale localeId = new Locale("id", "ID");
        System.out.println("[ID] " + greetingMessageService.getGreeting(localeId));
        System.out.println(greetingMessageService.getStatus(localeId));
    }
}