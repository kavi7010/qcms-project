package com.qc.qcmanagement.controller;

import com.qc.qcmanagement.model.DefectPrediction;
import com.qc.qcmanagement.model.InspectionRecord;
import com.qc.qcmanagement.repository.InspectionRecordRepository;
import com.qc.qcmanagement.service.RoboflowDefectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.List;

@Controller
public class InspectionController {

    @Autowired
    private InspectionRecordRepository inspectionRecordRepository;

    @Autowired
    private RoboflowDefectService roboflowDefectService;

    // ✅ GET mapping for production upload page
    @GetMapping("/production")
    public String showUploadPage(Model model) {
        return "production"; // production.html in /templates
    }

    @PostMapping("/production/upload")
    public String uploadInspection(@RequestParam("batchNumber") String batchNumber,
                                   @RequestParam("productName") String productName,
                                   @RequestParam("imageFile") MultipartFile imageFile,
                                   Model model) throws IOException {

        // Save file
        String fileName = System.currentTimeMillis() + "_" + imageFile.getOriginalFilename();
        Path uploadPath = Paths.get("uploads/inspection/");
        Files.createDirectories(uploadPath);
        Path filePath = uploadPath.resolve(fileName);
        Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // Call Roboflow
        List<DefectPrediction> predictions = roboflowDefectService.detectDefects(imageFile.getBytes());

        String defectType = "None";
        double confidence = 0.0;
        int x = 0, y = 0, width = 0, height = 0;

        if (!predictions.isEmpty()) {
            DefectPrediction first = predictions.get(0);
            defectType = first.getDefectClass();
            confidence = first.getConfidence();
            x = first.getX();
            y = first.getY();
            width = first.getWidth();
            height = first.getHeight();
        }

        // Save record
        InspectionRecord record = new InspectionRecord();
        record.setBatchNumber(batchNumber);
        record.setProductName(productName);
        record.setDefectType(defectType);
        record.setConfidence(confidence);
        record.setImageFileName(fileName);
        record.setTimestamp(LocalDateTime.now());
        record.setStatus("OPEN");
        record.setBboxX(x);
        record.setBboxY(y);
        record.setBboxWidth(width);
        record.setBboxHeight(height);

        inspectionRecordRepository.save(record);

        // Scale bounding box
        BufferedImage bufferedImage = ImageIO.read(filePath.toFile());
        int actualWidth = bufferedImage.getWidth();
        int actualHeight = bufferedImage.getHeight();

        double scaleX = (double) actualWidth / 220.0;
        double scaleY = (double) actualHeight / 220.0;

        int scaledX = (int) (x * scaleX);
        int scaledY = (int) (y * scaleY);
        int scaledWidth = (int) (width * scaleX);
        int scaledHeight = (int) (height * scaleY);

        // Pass data to template
        model.addAttribute("batchNumber", batchNumber);
        model.addAttribute("productName", productName);
        model.addAttribute("fileName", fileName);
        model.addAttribute("defectType", defectType);
        model.addAttribute("confidence", confidence);
        model.addAttribute("scaledX", scaledX);
        model.addAttribute("scaledY", scaledY);
        model.addAttribute("scaledWidth", scaledWidth);
        model.addAttribute("scaledHeight", scaledHeight);
        model.addAttribute("recordId", record.getId());
        model.addAttribute("status", record.getStatus());

        return "inspection-result";
    }

    @PostMapping("/inspection/accept")
    public String acceptInspection(@RequestParam("recordId") Long recordId,
                                   RedirectAttributes redirectAttributes) {
        InspectionRecord record = inspectionRecordRepository.findById(recordId).orElse(null);
        if (record != null) {
            record.setStatus("RESOLVED");
            inspectionRecordRepository.save(record);
            redirectAttributes.addFlashAttribute("message", "Inspection accepted successfully.");
        }
        return "redirect:/production";
    }

    @PostMapping("/inspection/reject")
    public String rejectInspection(@RequestParam("recordId") Long recordId,
                                   RedirectAttributes redirectAttributes) {
        InspectionRecord record = inspectionRecordRepository.findById(recordId).orElse(null);
        if (record != null) {
            record.setStatus("REJECTED");
            inspectionRecordRepository.save(record);
            redirectAttributes.addFlashAttribute("message", "Inspection rejected.");
        }
        return "redirect:/production";
    }
}
