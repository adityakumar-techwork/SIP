package com.aditya.SIP.strategy;

import java.time.LocalDate;

public interface FrequencyStrategy {
    LocalDate calculateNextDate (LocalDate lastDate);
}
