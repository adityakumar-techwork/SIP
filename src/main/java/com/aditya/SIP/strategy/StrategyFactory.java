package com.aditya.SIP.strategy;

import com.aditya.SIP.model.Frequency;

import java.util.HashMap;
import java.util.Map;

public class StrategyFactory {
    private static final Map<Frequency, FrequencyStrategy> strategies = new HashMap<>();

    static {
        strategies.put(Frequency.WEEKLY, new WeeklyStrategy());
        strategies.put(Frequency.MONTHLY, new MonthlyStrategy());
        strategies.put(Frequency.QUARTERLY, new QuarterlyStrategy());
    }

    public static FrequencyStrategy getStrategy(Frequency frequency) {
        return strategies.get(frequency);
    }
}
