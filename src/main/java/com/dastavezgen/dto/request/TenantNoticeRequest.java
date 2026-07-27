package com.dastavezgen.dto.request;

import jakarta.validation.constraints.NotBlank;

public class TenantNoticeRequest {

    @NotBlank(message = "Tenant name is required")
    private String tenantName;

    @NotBlank(message = "Tenant address is required")
    private String tenantAddress;

    @NotBlank(message = "Landlord name is required")
    private String landlordName;

    @NotBlank(message = "Landlord address is required")
    private String landlordAddress;

    @NotBlank(message = "Rental property address is required")
    private String rentalPropertyAddress;

    @NotBlank(message = "Tenancy start date is required")
    private String tenancyStartDate;

    @NotBlank(message = "Tenancy end date is required")
    private String tenancyEndDate;

    @NotBlank(message = "Security deposit amount is required")
    private String securityDepositAmount;

    @NotBlank(message = "Notice details are required")
    private String noticeDetails;

    public TenantNoticeRequest() {
    }

    public String getTenantName() {
        return tenantName;
    }

    public void setTenantName(String tenantName) {
        this.tenantName = tenantName;
    }

    public String getTenantAddress() {
        return tenantAddress;
    }

    public void setTenantAddress(String tenantAddress) {
        this.tenantAddress = tenantAddress;
    }

    public String getLandlordName() {
        return landlordName;
    }

    public void setLandlordName(String landlordName) {
        this.landlordName = landlordName;
    }

    public String getLandlordAddress() {
        return landlordAddress;
    }

    public void setLandlordAddress(String landlordAddress) {
        this.landlordAddress = landlordAddress;
    }

    public String getRentalPropertyAddress() {
        return rentalPropertyAddress;
    }

    public void setRentalPropertyAddress(String rentalPropertyAddress) {
        this.rentalPropertyAddress = rentalPropertyAddress;
    }

    public String getTenancyStartDate() {
        return tenancyStartDate;
    }

    public void setTenancyStartDate(String tenancyStartDate) {
        this.tenancyStartDate = tenancyStartDate;
    }

    public String getTenancyEndDate() {
        return tenancyEndDate;
    }

    public void setTenancyEndDate(String tenancyEndDate) {
        this.tenancyEndDate = tenancyEndDate;
    }

    public String getSecurityDepositAmount() {
        return securityDepositAmount;
    }

    public void setSecurityDepositAmount(String securityDepositAmount) {
        this.securityDepositAmount = securityDepositAmount;
    }

    public String getNoticeDetails() {
        return noticeDetails;
    }

    public void setNoticeDetails(String noticeDetails) {
        this.noticeDetails = noticeDetails;
    }
}