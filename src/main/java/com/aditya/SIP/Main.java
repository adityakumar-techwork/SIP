package com.aditya.SIP;

import com.aditya.SIP.model.Frequency;
import com.aditya.SIP.model.MutualFund;
import com.aditya.SIP.model.SIP;
import com.aditya.SIP.repository.FundRepository;
import com.aditya.SIP.repository.SIPRepository;
import com.aditya.SIP.service.ExecutionEngine;
import com.aditya.SIP.service.SIPService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Main {

    /**
     * ASSUMPTIONS:
     * 1. BigDecimal is used for all amounts and related calculations to avoid floating-point errors.
     * 2. Kept idempotency key simple (SIP + 8 char UUID), we can work more on it to avoid duplication when scaled
     * 3. I have assumed "Step-Up" occurs on every installment (for all: weekly, monthly, quarterly).
     * 4. The payment module is always returning "true".
     * 5. Data is stored in ConcurrentHashMaps. I assume that state changes (Pause/Resume) are rare during the execution window.
     * 6. For the Lump Sum bonus, I assume the user pays any fixed amount
     */

    public static void main(String[] args) {

        //Dependency Injection
        SIPRepository sipRepository = new SIPRepository();
        FundRepository fundRepository = new FundRepository();
        SIPService sipService = new SIPService(sipRepository);
        ExecutionEngine executionEngine = new ExecutionEngine(sipRepository);

        //Dummy Market Data
        MutualFund abcFund = new MutualFund("ABC", "ABC Mutual Fund", new BigDecimal("100.00"));
        fundRepository.save(abcFund);


        //SIP Creation
        System.out.println("------------------   SIP Set-up   -----------------");
        LocalDate date = LocalDate.of(2026, 4, 15);
        SIP sip = sipService.createSIP("Aditya123", abcFund, new BigDecimal("500.00"), Frequency.MONTHLY, date);

        // Bonus : Added 10% step-up
        sip.setStepUpPercentage(new BigDecimal("10.00"));
        System.out.println("Created Monthly SIP of abdFund for Aditya123 of amount 500 with 10% Step-up.");

        //Code for executing 1st Month SIP
        System.out.println("------------  SIP 1st Month Execution  --------------");
        executionEngine.processPendingSIPs(date);

        //Code for executing  next month's SIP, with fund price change
        System.out.println("----  SIP 2nd Month Execution (with price change) -----");
        LocalDate nextDate = date.plusMonths(1);
        abcFund.setCurrentPrice(new BigDecimal("120.00"));
        executionEngine.processPendingSIPs(nextDate);

        //Code for Portfolio View
        System.out.println("--------------  User's Portfolio View  ----------------");
        List<SIP> sips = sipService.getUserPortfolio("Aditya123");
        for (SIP sipItem : sips) {
            System.out.println("Fund: " + sipItem.getFund().getName());
            System.out.println("Status: " + sipItem.getStatus());
            System.out.println("Next Installment Amount: " + sipItem.getAmount());
            System.out.println("Next Scheduled date: " + sipItem.getNextInvestmentDate());
            System.out.println("-------------------------------------------");
        }

        //Code for LumpSum Investment
        System.out.println("-----------------  LumpSum Investment  ------------------");
        sipService.executeLumpSum("Aditya123", abcFund, new BigDecimal("3000"));
    }
}
