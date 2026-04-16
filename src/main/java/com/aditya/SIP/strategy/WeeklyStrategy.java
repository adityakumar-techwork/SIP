package com.aditya.SIP.strategy;

import java.time.LocalDate;

public class WeeklyStrategy implements FrequencyStrategy {
    @Override
    public LocalDate calculateNextDate(LocalDate lastDate) {
        return lastDate.plusWeeks(1);
    }
}
