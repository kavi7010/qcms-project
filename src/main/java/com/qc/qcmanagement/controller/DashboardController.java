package com.qc.qcmanagement.controller;

import com.qc.qcmanagement.model.InspectionRecord;
import com.qc.qcmanagement.repository.InspectionRecordRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DashboardController {

    private final InspectionRecordRepository inspectionRecordRepository;

    public DashboardController(InspectionRecordRepository inspectionRecordRepository) {
        this.inspectionRecordRepository = inspectionRecordRepository;
    }
    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        List<InspectionRecord> records = inspectionRecordRepository.findAll();
        model.addAttribute("records", records);
        return "dashboard"; // Thymeleaf will render dashboard.html
    }

}
