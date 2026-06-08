package com.example.configchallenge.service;

import com.example.configchallenge.config.StoreProperties;
import org.springframework.stereotype.Service;

@Service
public class StoreInfoService {

    private final StoreProperties storeProperties;

    public StoreInfoService(StoreProperties storeProperties) {
        this.storeProperties = storeProperties;
    }

    public void printStoreInfo() {
        System.out.printf("Store Name      : %s%n", storeProperties.getName());
        System.out.printf("Store City      : %s%n", storeProperties.getCity());
        System.out.printf("Currency        : %s%n", storeProperties.getCurrency());
        System.out.printf("Max Daily Order : %d%n", storeProperties.getMaxDailyOrder());
        System.out.printf("Active          : %b%n", storeProperties.getActive());
    }
}