package com.fintech.loan.los.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "loan_applications")
public class LoanApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String applicantName;

    @Column(nullable = false)
    private Double loanAmount;

    @Column(nullable = false)
    private Integer tenureInMonths;

    @Column(nullable = false)
    private String status; // NEW, APPROVED, REJECTED

    // Default constructor
    public LoanApplication() {
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Added toString() for logging
    @Override
    public String toString() {
        return "LoanApplication{" +
                "id=" + id +
                ", applicantName='" + applicantName + '\'' +
                ", loanAmount=" + loanAmount +
                ", tenureInMonths=" + tenureInMonths +
                ", status='" + status + '\'' +
                '}';
    }
}
