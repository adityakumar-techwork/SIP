package com.aditya.SIP.service;

import com.aditya.SIP.model.Frequency;
import com.aditya.SIP.model.MutualFund;
import com.aditya.SIP.model.SIP;
import com.aditya.SIP.model.SIPStatus;
import com.aditya.SIP.repository.SIPRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class SIPService {
    private final SIPRepository sipRepository;

    public SIPService(SIPRepository sipRepository) {
        this.sipRepository = sipRepository;
    }

    public SIP createSIP(String userId, MutualFund fund, BigDecimal amount, Frequency frequency, LocalDate startDate) {
        String id = "SIP-" + UUID.randomUUID().toString().substring(0, 8);
        SIP newSIP = new SIP(id, userId, fund, amount, frequency, startDate);
        sipRepository.save(newSIP);
        return newSIP;
    }

    public void pauseSIP(String sipId) {
        sipRepository.findById(sipId).ifPresent(sip -> sip.setStatus(SIPStatus.PAUSED));
    }

    public void resumeSIP(String sipId) {
        sipRepository.findById(sipId).ifPresent(sip -> sip.setStatus(SIPStatus.ACTIVE));
    }

    public List<SIP> getUserPortfolio(String userId) {
        return sipRepository.findByUserId(userId);
    }

    public void executeLumpSum(String userId, MutualFund fund, BigDecimal amount) {
        BigDecimal units = amount.divide(fund.getCurrentPrice(), 4, RoundingMode.HALF_UP);
        System.out.println("Executed LumpSum transaction of " + fund.getName() + " for user: " + userId + ". Purchased " + units + " units at " + fund.getCurrentPrice());
    }
}
