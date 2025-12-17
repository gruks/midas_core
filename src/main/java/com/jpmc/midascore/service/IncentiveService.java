package com.jpmc.midascore.service;

import com.jpmc.midascore.foundation.Incentive;
import com.jpmc.midascore.foundation.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class IncentiveService {
    private static final Logger logger = LoggerFactory.getLogger(IncentiveService.class);
    
    private final RestTemplate restTemplate;
    private final String incentiveApiUrl;

    public IncentiveService(RestTemplate restTemplate, @Value("${incentive.api.url:http://localhost:8080/incentive}") String incentiveApiUrl) {
        this.restTemplate = restTemplate;
        this.incentiveApiUrl = incentiveApiUrl;
    }

    public float getIncentive(Transaction transaction) {
        try {
            logger.info("Calling incentive API for transaction: sender={}, recipient={}, amount={}", 
                       transaction.getSenderId(), transaction.getRecipientId(), transaction.getAmount());
            
            Incentive incentive = restTemplate.postForObject(incentiveApiUrl, transaction, Incentive.class);
            
            if (incentive != null) {
                logger.info("Received incentive amount: {}", incentive.getAmount());
                return incentive.getAmount();
            } else {
                logger.warn("Received null incentive response, defaulting to 0");
                return 0.0f;
            }
        } catch (Exception e) {
            logger.error("Error calling incentive API: {}", e.getMessage(), e);
            return 0.0f;
        }
    }
}