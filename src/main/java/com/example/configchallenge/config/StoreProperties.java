package com.example.configchallenge.config;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@Component
@Validated
@ConfigurationProperties(prefix = "store")
public class StoreProperties {

    @NotBlank
    private String name;

    @NotBlank
    private String city;

    @NotBlank
    private String currency;

    @NotNull
    @Min(1)
    private Integer maxDailyOrder;

    @NotNull
    private Boolean active;

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public Integer getMaxDailyOrder() { return maxDailyOrder; }
    public void setMaxDailyOrder(Integer maxDailyOrder) { this.maxDailyOrder = maxDailyOrder; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}