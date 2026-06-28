package com.dastavezgen.dto.request;

import jakarta.validation.constraints.NotBlank;

public class RtiRequest {

    @NotBlank(message = "Applicant name is required")
    private String applicantName;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "Public authority is required")
    private String publicAuthority;

    @NotBlank(message = "Subject is required")
    private String subject;

    @NotBlank(message = "Information required is mandatory")
    private String informationRequired;

    public RtiRequest() {
    }

    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPublicAuthority() {
        return publicAuthority;
    }

    public void setPublicAuthority(String publicAuthority) {
        this.publicAuthority = publicAuthority;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getInformationRequired() {
        return informationRequired;
    }

    public void setInformationRequired(String informationRequired) {
        this.informationRequired = informationRequired;
    }
}