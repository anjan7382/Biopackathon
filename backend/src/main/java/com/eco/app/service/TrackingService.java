package com.eco.app.service;

import com.eco.app.model.Scan;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class TrackingService {

    private List<Scan> scans = new ArrayList<>();

    public void saveScan(String id, String city) {
        scans.add(new Scan(id, city));
    }

    public Map<String, Object> getStats(String id, String city, String filter) {

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime timeLimit;

        switch (filter) {
            case "1h": timeLimit = now.minusHours(1); break;
            case "24h": timeLimit = now.minusHours(24); break;
            case "7d": timeLimit = now.minusDays(7); break;
            default: timeLimit = now.minusHours(1);
        }

        List<Scan> filtered = scans.stream()
                .filter(s -> s.getId().equals(id) && s.getCity().equalsIgnoreCase(city))
                .toList();

        long count = filtered.stream()
                .filter(s -> s.getTime().isAfter(timeLimit))
                .count();

        Map<String, Object> res = new HashMap<>();
        res.put("total", filtered.size());
        res.put("filtered", count);

        return res;
    }
}
