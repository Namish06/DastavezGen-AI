package com.dastavezgen.dto.response;

public class ComplaintResponse {

    private String complaint;

    public ComplaintResponse() {
    }

    public ComplaintResponse(String complaint) {
        this.complaint = complaint;
    }

    public String getComplaint() {
        return complaint;
    }

    public void setComplaint(String complaint) {
        this.complaint = complaint;
    }
}