package com.qc.qcmanagement.repository;

import com.qc.qcmanagement.model.InspectionRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface InspectionRecordRepository extends JpaRepository<InspectionRecord, Long> {
    List<InspectionRecord> findByTimestampBetween(LocalDateTime start, LocalDateTime end);
}
