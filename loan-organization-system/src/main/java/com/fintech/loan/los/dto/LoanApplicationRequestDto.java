package com.fintech.loan.los.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class LoanApplicationRequestDto {

    @NotBlank(message = "Applicant name is required")
    private String applicantName;

    @NotNull(message = "Loan amount is required")
    @DecimalMin(value = "1000.0", message = "Loan amount must be at least 1000")
    private Double loanAmount;

    @NotNull(message = "Tenure is required")
    private Integer tenureInMonths;

    // Default constructor
    public LoanApplicationRequestDto() {
    }

    // Getters and Setters
    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    public Double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(Double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public Integer getTenureInMonths() {
        return tenureInMonths;
    }

    public void setTenureInMonths(Integer tenureInMonths) {
        this.tenureInMonths = tenureInMonths;
    }

    // Added toString for logging
    @Override
    public String toString() {
        return "LoanApplicationRequestDto{" +
                "applicantName='" + applicantName + '\'' +
                ", loanAmount=" + loanAmount +
                ", tenureInMonths=" + tenureInMonths +
                '}';
    }
}
