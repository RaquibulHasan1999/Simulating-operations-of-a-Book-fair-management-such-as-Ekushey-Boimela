package com.cse213project.bookfair.Erin.model;

import java.io.Serializable;

public class StallDamageReport implements Serializable {
    private String reportId;
    private String stallNo;
    private String issue;
    private String severity;
    private String status;

    public StallDamageReport(String reportId, String stallNo, String issue, String severity, String status) {
        this.reportId = reportId;
        this.stallNo = stallNo;
        this.issue = issue;
        this.severity = severity;
        this.status = status;
    }

    public String getReportId() { return reportId; }
    public String getStallNo() { return stallNo; }
    public String getIssue() { return issue; }
    public String getSeverity() { return severity; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }
}