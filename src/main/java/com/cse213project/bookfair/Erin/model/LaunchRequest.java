package com.cse213project.bookfair.Erin.model;

import java.io.Serializable;

public class LaunchRequest implements Serializable {
    private String requestId;
    private String publisherName;
    private String bookName;
    private String preferredDate;
    private String status;

    public LaunchRequest(String requestId, String publisherName, String bookName, String preferredDate, String status) {
        this.requestId = requestId;
        this.publisherName = publisherName;
        this.bookName = bookName;
        this.preferredDate = preferredDate;
        this.status = status;
    }

    public String getRequestId() { return requestId; }
    public String getPublisherName() { return publisherName; }
    public String getBookName() { return bookName; }
    public String getPreferredDate() { return preferredDate; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }
}