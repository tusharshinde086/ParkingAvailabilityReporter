package com.parkingreporter.model;

import java.sql.Timestamp;

public class Report {

    private int id;
    private String placeName;
    private String status;
    private Timestamp timeReported;
    private String reporterName;

    public Report() {}

    public Report(String placeName, String status, String reporterName) {
        this.placeName = placeName;
        this.status = status;
        this.reporterName = reporterName;
    }

    public Report(int id, String placeName, String status, String reporterName) {
        this.id = id;
        this.placeName = placeName;
        this.status = status;
        this.reporterName = reporterName;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getPlaceName() { return placeName; }
    public void setPlaceName(String placeName) { this.placeName = placeName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Timestamp getTimeReported() { return timeReported; }
    public void setTimeReported(Timestamp timeReported) { this.timeReported = timeReported; }

    public String getReporterName() { return reporterName; }
    public void setReporterName(String reporterName) { this.reporterName = reporterName; }
}
