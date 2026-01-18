package com.fintech.loan.los.service.impl;

import com.fintech.loan.los.dto.LoanApplicationRequestDto;
import com.fintech.loan.los.entity.LoanApplication;
import com.fintech.loan.los.repository.LoanApplicationRepository;
import com.fintech.loan.los.service.LoanApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

@Service
@Transactional
public class LoanApplicationServiceImpl implements LoanApplicationService {

    private static final Logger logger = LogManager.getLogger(LoanApplicationServiceImpl.class);

    @Autowired
    private LoanApplicationRepository repository;

    @Override
    public LoanApplication applyLoan(LoanApplicationRequestDto dto) {
        try {
            logger.info("Applying new loan for applicant: {}", dto);
            
            LoanApplication loan = new LoanApplication();
            loan.setApplicantName(dto.getApplicantName());
            loan.setLoanAmount(dto.getLoanAmount());
            loan.setTenureInMonths(dto.getTenureInMonths());
            loan.setStatus("NEW");

            LoanApplication savedLoan = repository.save(loan);
            logger.info("Loan created successfully with ID: {}", savedLoan.getId());
            return savedLoan;

        } catch (Exception ex) {
            logger.error("Error applying loan for applicant: {}", dto.getApplicantName(), ex);
            throw new RuntimeException("Failed to apply loan. " + ex.getMessage());
        }
    }

    @Override
    public List<LoanApplication> getAllLoans() {
        try {
            logger.info("Fetching all loans from database");
            List<LoanApplication> loans = repository.findAll();
            logger.info("Fetched {} loans", loans.size());
            return loans;

        } catch (Exception ex) {
            logger.error("Error fetching all loans", ex);
            throw new RuntimeException("Failed to fetch loans. " + ex.getMessage());
        }
    }

    @Override
    public LoanApplication getLoanById(Long id) {
        try {
            logger.info("Fetching loan with ID: {}", id);
            return repository.findById(id)
                    .orElseThrow(() -> {
                        logger.error("Loan not found with ID: {}", id);
                        return new RuntimeException("Loan not found with ID: " + id);
                    });

        } catch (Exception ex) {
            logger.error("Error fetching loan with ID: {}", id, ex);
            throw new RuntimeException("Failed to fetch loan. " + ex.getMessage());
        }
    }

    @Override
    public LoanApplication updateLoanStatus(Long id, String status) {
        try {
            logger.info("Updating loan ID {} status to {}", id, status);
            LoanApplication loan = getLoanById(id);
            loan.setStatus(status);
            LoanApplication updatedLoan = repository.save(loan);
            logger.info("Loan ID {} status updated successfully", id);
            return updatedLoan;

        } catch (Exception ex) {
            logger.error("Error updating status for loan ID {}: {}", id, status, ex);
            throw new RuntimeException("Failed to update loan status. " + ex.getMessage());
        }
    }

    @Override
    public void deleteLoan(Long id) {
        try {
            logger.info("Deleting loan with ID: {}", id);
            if (!repository.existsById(id)) {
                logger.error("Cannot delete. Loan not found with ID: {}", id);
                throw new RuntimeException("Loan not found with ID: " + id);
            }
            repository.deleteById(id);
            logger.info("Loan ID {} deleted successfully", id);

        } catch (Exception ex) {
            logger.error("Error deleting loan with ID: {}", id, ex);
            throw new RuntimeException("Failed to delete loan. " + ex.getMessage());
        }
    }
}
