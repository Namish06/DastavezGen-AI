package com.dastavezgen.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class ComplaintRequest {

    @NotBlank(message = "Consumer name is required")
    private String consumerName;

    @NotBlank(message = "Address is required")
    private String address;

    @Email(message = "Invalid email")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Phone number is required")
    private String phoneNumber;

    @NotBlank(message = "Company name is required")
    private String companyName;

    @NotBlank(message = "Product or service is required")
    private String productOrService;

    @NotBlank(message = "Complaint details are required")
    private String complaintDetails;

    @NotBlank(message = "Relief sought is required")
    private String reliefSought;

    public ComplaintRequest() {
    }

    public @NotBlank(message = "Consumer name is required") String getConsumerName() {
        return consumerName;
    }

    public void setConsumerName(@NotBlank(message = "Consumer name is required") String consumerName) {
        this.consumerName = consumerName;
    }

    public @NotBlank(message = "Address is required") String getAddress() {
        return address;
    }

    public void setAddress(@NotBlank(message = "Address is required") String address) {
        this.address = address;
    }

    public @Email(message = "Invalid email") @NotBlank(message = "Email is required") String getEmail() {
        return email;
    }

    public void setEmail(@Email(message = "Invalid email") @NotBlank(message = "Email is required") String email) {
        this.email = email;
    }

    public @NotBlank(message = "Phone number is required") String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(@NotBlank(message = "Phone number is required") String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public @NotBlank(message = "Product or service is required") String getProductOrService() {
        return productOrService;
    }

    public void setProductOrService(@NotBlank(message = "Product or service is required") String productOrService) {
        this.productOrService = productOrService;
    }

    public @NotBlank(message = "Company name is required") String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(@NotBlank(message = "Company name is required") String companyName) {
        this.companyName = companyName;
    }

    public @NotBlank(message = "Complaint details are required") String getComplaintDetails() {
        return complaintDetails;
    }

    public void setComplaintDetails(@NotBlank(message = "Complaint details are required") String complaintDetails) {
        this.complaintDetails = complaintDetails;
    }

    public @NotBlank(message = "Relief sought is required") String getReliefSought() {
        return reliefSought;
    }

    public void setReliefSought(@NotBlank(message = "Relief sought is required") String reliefSought) {
        this.reliefSought = reliefSought;
    }
}