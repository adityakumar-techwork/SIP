package com.aditya.SIP.strategy;

import java.time.LocalDate;

public class MonthlyStrategy implements FrequencyStrategy {
    @Override
    public LocalDate calculateNextDate(LocalDate lastDate) {
        return lastDate.plusMonths(1);
    }
}
