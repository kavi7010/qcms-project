package com.qc.qcmanagement.service;

import com.qc.qcmanagement.model.InspectionRecord;
import com.qc.qcmanagement.repository.InspectionRecordRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InspectionService {
    private final InspectionRecordRepository repository;

    public InspectionService(InspectionRecordRepository repository) {
        this.repository = repository;
    }

    public InspectionRecord saveRecord(InspectionRecord record) {
        record.setTimestamp(LocalDateTime.now());
        return repository.save(record);
    }

    public List<InspectionRecord> getRecordsThisWeek() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime weekStart = now.minusDays(7);
        return repository.findByTimestampBetween(weekStart, now);
    }

    public List<InspectionRecord> getRecordsToday() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startOfDay = now.toLocalDate().atStartOfDay();
        return repository.findByTimestampBetween(startOfDay, now);
    }
}
