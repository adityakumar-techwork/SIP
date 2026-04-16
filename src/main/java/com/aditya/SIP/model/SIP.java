package com.aditya.SIP.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

public class SIP {
    private final String id;
    private final String userId;
    private final MutualFund fund;
    private BigDecimal amount;
    private final Frequency frequency;
    private SIPStatus status;
    private LocalDate nextInvestmentDate;
    private BigDecimal stepUpPercentage;


    public SIP(String id, String userId, MutualFund fund, BigDecimal amount, Frequency frequency, LocalDate startDate) {
        this.id = id;
        this.userId = userId;
        this.fund = fund;
        this.amount = amount;
        this.frequency = frequency;
        this.status = SIPStatus.ACTIVE;
        this.nextInvestmentDate = startDate;
        this.stepUpPercentage = BigDecimal.valueOf(0);
    }

    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public MutualFund getFund() {
        return fund;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public SIPStatus getStatus() {
        return status;
    }

    public void setStatus(SIPStatus status) {
        this.status = status;
    }

    public LocalDate getNextInvestmentDate() {
        return nextInvestmentDate;
    }

    public void setNextInvestmentDate(LocalDate date) {
        this.nextInvestmentDate = date;
    }

    public Frequency getFrequency() {
        return frequency;
    }

    public BigDecimal getStepUpPercentage() {
        return stepUpPercentage;
    }

    public void setStepUpPercentage(BigDecimal stepUp) {
        this.stepUpPercentage = stepUp;
    }

    public void amountStepUp() {
        BigDecimal percentage = this.getStepUpPercentage();
        if(percentage!=null) {
            BigDecimal multiplier = BigDecimal.ONE.add(percentage.divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP));
            this.setAmount(this.getAmount().multiply(multiplier).setScale(2, RoundingMode.HALF_UP));
        }
    }
}
