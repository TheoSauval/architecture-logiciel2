package com.tp.cardservice.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class AccountClient {
    private final RestTemplate restTemplate;

    public AccountClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public boolean exists(Long accountId) {
        try {
            restTemplate.getForEntity("http://account-service/accounts/" + accountId, Object.class);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}