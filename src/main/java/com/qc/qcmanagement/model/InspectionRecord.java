//package com.qc.qcmanagement.model;
//
//import jakarta.persistence.*;
//import java.time.LocalDateTime;
//
//@Entity
//public class InspectionRecord {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String batchNumber;
//    private String productName;
//    private String defectType;
//    private double confidence;
//    private String imageFileName;
//    private String status; // RESOLVED or OPEN
//
//    // New field for timestamp
//    private LocalDateTime timestamp;
//
//    // --- Getters and Setters ---
//
//    public Long getId() {
//        return id;
//    }
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getBatchNumber() {
//        return batchNumber;
//    }
//    public void setBatchNumber(String batchNumber) {
//        this.batchNumber = batchNumber;
//    }
//
//    public String getProductName() {
//        return productName;
//    }
//    public void setProductName(String productName) {
//        this.productName = productName;
//    }
//
//    public String getDefectType() {
//        return defectType;
//    }
//    public void setDefectType(String defectType) {
//        this.defectType = defectType;
//    }
//
//    public double getConfidence() {
//        return confidence;
//    }
//    public void setConfidence(double confidence) {
//        this.confidence = confidence;
//    }
//
//    public String getImageFileName() {
//        return imageFileName;
//    }
//    public void setImageFileName(String imageFileName) {
//        this.imageFileName = imageFileName;
//    }
//
//    public String getStatus() {
//        return status;
//    }
//    public void setStatus(String status) {
//        this.status = status;
//    }
//
//    public LocalDateTime getTimestamp() {
//        return timestamp;
//    }
//    public void setTimestamp(LocalDateTime timestamp) {
//        this.timestamp = timestamp;
//    }
//}

package com.qc.qcmanagement.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class InspectionRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String batchNumber;
    private String productName;
    private String defectType;
    private double confidence;
    private String imageFileName;
    private String status;
    private LocalDateTime timestamp;

    // Bounding box fields
    private Integer bboxX;
    private Integer bboxY;
    private Integer bboxWidth;
    private Integer bboxHeight;

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBatchNumber() { return batchNumber; }
    public void setBatchNumber(String batchNumber) { this.batchNumber = batchNumber; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getDefectType() { return defectType; }
    public void setDefectType(String defectType) { this.defectType = defectType; }

    public double getConfidence() { return confidence; }
    public void setConfidence(double confidence) { this.confidence = confidence; }

    public String getImageFileName() { return imageFileName; }
    public void setImageFileName(String imageFileName) { this.imageFileName = imageFileName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public Integer getBboxX() { return bboxX; }
    public void setBboxX(Integer bboxX) { this.bboxX = bboxX; }

    public Integer getBboxY() { return bboxY; }
    public void setBboxY(Integer bboxY) { this.bboxY = bboxY; }

    public Integer getBboxWidth() { return bboxWidth; }
    public void setBboxWidth(Integer bboxWidth) { this.bboxWidth = bboxWidth; }

    public Integer getBboxHeight() { return bboxHeight; }
    public void setBboxHeight(Integer bboxHeight) { this.bboxHeight = bboxHeight; }
}
