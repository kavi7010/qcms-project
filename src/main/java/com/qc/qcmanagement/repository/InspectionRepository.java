package com.qc.qcmanagement.repository;

import com.qc.qcmanagement.model.Inspection;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InspectionRepository extends JpaRepository<Inspection, Long> {
}
