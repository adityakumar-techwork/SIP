package com.aditya.SIP.service;

import com.aditya.SIP.model.SIP;
import com.aditya.SIP.model.SIPStatus;
import com.aditya.SIP.repository.SIPRepository;
import com.aditya.SIP.strategy.FrequencyStrategy;
import com.aditya.SIP.strategy.StrategyFactory;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

public class ExecutionEngine {
    private final SIPRepository sipRepository;

    public ExecutionEngine(SIPRepository sipRepository) {
        this.sipRepository = sipRepository;
    }

    public void processPendingSIPs(LocalDate executionDate) {
        sipRepository.findAll().stream()
                .filter(sip -> sip.getStatus() == SIPStatus.ACTIVE)
                .filter(sip -> !sip.getNextInvestmentDate().isAfter(executionDate))
                .forEach(this::execute);
    }

    private void execute(SIP sip) {
        //get currentPrice before buying for any transaction.
        BigDecimal currentPrice = sip.getFund().getCurrentPrice();

        //check payment status before buying
        boolean paymentSuccess = getPaymentStatus(sip);

        //buy only if the payment is successful
        if (paymentSuccess) {
            //Calculate number of units as per the current price and SIP amount
            BigDecimal units = sip.getAmount().divide(currentPrice, 4, RoundingMode.HALF_UP);
            //Record Transaction once the SIP is bought
            recordTransaction(sip, units, currentPrice);

            //Once SIP fund is bought, nextInvestmentDate is updated as per the frequency
            FrequencyStrategy strategy = StrategyFactory.getStrategy(sip.getFrequency());
            sip.setNextInvestmentDate(strategy.calculateNextDate(sip.getNextInvestmentDate()));

            //If step-up is set, increase the amount as per the provided percentage
            sip.amountStepUp();
        }
    }

    private void recordTransaction(SIP sip, BigDecimal units, BigDecimal currentPrice) {
        // we don't have a storage/database so printing on screen
        System.out.println("Executed SIP: " + sip.getId() + ": Purchased " + units + " units at " + currentPrice);
    }

    private boolean getPaymentStatus(SIP sip) {
        //Payment Service is independently working and assuming payment is successful here
        //In case of failed payment we will return false, which will stop from SIP fund purchase
        return true;
    }
}
