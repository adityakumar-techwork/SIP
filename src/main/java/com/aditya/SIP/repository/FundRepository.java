package com.aditya.SIP.repository;

import com.aditya.SIP.model.MutualFund;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class FundRepository {
    private final Map<String, MutualFund> funds = new ConcurrentHashMap<>();

    public void save(MutualFund fund) {
        funds.put(fund.getId(), fund);
    }

    public Optional<MutualFund> findById(String id) {
        return Optional.ofNullable(funds.get(id));
    }

    public List<MutualFund> findAll() {
        return new ArrayList<>(funds.values());
    }
}
