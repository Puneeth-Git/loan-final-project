package com.fintech.loan.consumer.service.impl;

import com.fintech.loan.consumer.dto.LoanResponseDto;
import com.fintech.loan.consumer.service.LoanConsumerService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import java.util.Arrays;
import java.util.List;

@Service
public class LoanConsumerServiceImpl implements LoanConsumerService {

    private final RestTemplate restTemplate;

    @Value("${provider.loan.base-url}")
    private String providerBaseUrl;

    public LoanConsumerServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public List<LoanResponseDto> getAllLoans(String token) {

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<LoanResponseDto[]> response =
                restTemplate.exchange(
                        providerBaseUrl + "/api/loans",
                        HttpMethod.GET,
                        entity,
                        LoanResponseDto[].class
                );

        return Arrays.asList(response.getBody());
    }

    @Override
    public LoanResponseDto getLoanById(Long id, String token) {

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<LoanResponseDto> response =
                restTemplate.exchange(
                        providerBaseUrl + "/api/loans/" + id,
                        HttpMethod.GET,
                        entity,
                        LoanResponseDto.class
                );

        return response.getBody();
    }
}
