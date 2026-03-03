package com.qc.qcmanagement.model;

public class DefectPrediction {
    private String defectClass;
    private double confidence;
    private int x;
    private int y;
    private int width;
    private int height;

    // --- Getters and Setters ---
    public String getDefectClass() {
        return defectClass;
    }

    public void setDefectClass(String defectClass) {
        this.defectClass = defectClass;
    }

    public double getConfidence() {
        return confidence;
    }

    public void setConfidence(double confidence) {
        this.confidence = confidence;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }
}
