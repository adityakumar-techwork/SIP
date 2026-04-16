package com.aditya.SIP.repository;

import com.aditya.SIP.model.SIP;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class SIPRepository {
    private final Map<String, SIP> sips = new ConcurrentHashMap<>();

    public void save(SIP sip) {
        sips.put(sip.getId(), sip);
    }

    public Optional<SIP> findById(String id) {
        return Optional.ofNullable(sips.get(id));
    }

    public List<SIP> findAll() {
        return new ArrayList<>(sips.values());
    }

    public List<SIP> findByUserId(String userId) {
        return sips.values().stream()
                .filter(sip -> sip.getUserId().equals(userId))
                .collect(Collectors.toList());
    }
}
