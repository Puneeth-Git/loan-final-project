package com.fintech.loan.consumer.service;

import com.fintech.loan.consumer.dto.LoanResponseDto;
import java.util.List;

public interface LoanConsumerService {

    List<LoanResponseDto> getAllLoans(String token);

    LoanResponseDto getLoanById(Long id, String token);
}
