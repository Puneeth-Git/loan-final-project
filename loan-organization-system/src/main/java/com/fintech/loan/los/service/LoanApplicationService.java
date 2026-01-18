package com.fintech.loan.los.service;

import com.fintech.loan.los.dto.LoanApplicationRequestDto;
import com.fintech.loan.los.entity.LoanApplication;
import java.util.List;

public interface LoanApplicationService {

    LoanApplication applyLoan(LoanApplicationRequestDto dto);

    List<LoanApplication> getAllLoans();

    LoanApplication getLoanById(Long id);

    LoanApplication updateLoanStatus(Long id, String status);

    void deleteLoan(Long id);
}
