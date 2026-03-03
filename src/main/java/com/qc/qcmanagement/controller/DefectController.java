package com.qc.qcmanagement.controller;

import com.qc.qcmanagement.model.InspectionRecord;
import com.qc.qcmanagement.repository.InspectionRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
@Controller
public class DefectController {

    @Autowired
    private InspectionRecordRepository inspectionRecordRepository;

    // --- List defects with optional filters ---
    @GetMapping("/api/defects")
    @ResponseBody
    public List<InspectionRecord> getDefects(
            @RequestParam(required = false) String batchNumber,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {

        // Simplified: filter manually (better to use JPA queries)
        List<InspectionRecord> all = inspectionRecordRepository.findAll();

        return all.stream()
                .filter(r -> batchNumber == null || r.getBatchNumber().equalsIgnoreCase(batchNumber))
                .filter(r -> {
                    if (startDate == null || endDate == null) return true;
                    LocalDateTime start = LocalDate.parse(startDate).atStartOfDay();
                    LocalDateTime end = LocalDate.parse(endDate).atTime(23,59,59);
                    return !r.getTimestamp().isBefore(start) && !r.getTimestamp().isAfter(end);
                })
                .toList();
    }

    // --- Update status (Open → Resolved) ---
    @PostMapping("/api/defects/update-status")
    @ResponseBody
    public String updateStatus(@RequestParam Long id, @RequestParam String status) {
        InspectionRecord record = inspectionRecordRepository.findById(id).orElse(null);
        if (record != null) {
            record.setStatus(status);
            inspectionRecordRepository.save(record);
            return "Status updated";
        }
        return "Record not found";
    }
}
