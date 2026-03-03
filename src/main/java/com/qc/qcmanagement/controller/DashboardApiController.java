package com.qc.qcmanagement.controller;

import com.qc.qcmanagement.model.InspectionRecord;
import com.qc.qcmanagement.repository.InspectionRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.*;

@RestController
public class DashboardApiController {

    @Autowired
    private InspectionRecordRepository repository;

    @GetMapping("/api/dashboard")
    public Map<String, Object> getDashboardData() {
        Map<String, Object> data = new HashMap<>();

        LocalDateTime now = LocalDateTime.now();

        // --- Today count ---
        LocalDateTime startOfDay = now.toLocalDate().atStartOfDay();
        long todayCount = repository.findByTimestampBetween(startOfDay, now).size();

        // --- This week count ---
        LocalDateTime weekStart = now.minusDays(7);
        long weekCount = repository.findByTimestampBetween(weekStart, now).size();

        // --- Defect rate (OPEN vs total) ---
        long total = repository.count();
        long defects = repository.findAll().stream()
                .filter(r -> "OPEN".equalsIgnoreCase(r.getStatus()))
                .count();
        double defectRate = total == 0 ? 0 : (defects * 100.0) / total;

        // --- Top 3 defect types ---
        Map<String, Long> defectCounts = new HashMap<>();
        for (InspectionRecord r : repository.findAll()) {
            if (r.getDefectType() != null) {
                defectCounts.put(r.getDefectType(),
                        defectCounts.getOrDefault(r.getDefectType(), 0L) + 1);
            }
        }
        List<Map.Entry<String, Long>> sorted = new ArrayList<>(defectCounts.entrySet());
        sorted.sort((a, b) -> Long.compare(b.getValue(), a.getValue()));
        List<Object[]> topDefects = new ArrayList<>();
        sorted.stream().limit(3).forEach(e -> topDefects.add(new Object[]{e.getKey(), e.getValue()}));

        // --- Recent inspections (last 10, safe against null timestamps) ---
        List<InspectionRecord> recent = repository.findAll().stream()
                .filter(r -> r.getTimestamp() != null) // prevent NPE
                .sorted((a, b) -> b.getTimestamp().compareTo(a.getTimestamp()))
                .limit(10)
                .toList();

        // --- Put into response ---
        data.put("today", todayCount);
        data.put("week", weekCount);
        data.put("defectRate", defectRate);
        data.put("topDefects", topDefects);
        data.put("recent", recent);

        return data;
    }
}
