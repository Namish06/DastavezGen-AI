package com.dastavezgen.dto.response;

public class TenantNoticeResponse {

    private String notice;

    public TenantNoticeResponse() {
    }

    public TenantNoticeResponse(String notice) {
        this.notice = notice;
    }

    public String getNotice() {
        return notice;
    }

    public void setNotice(String notice) {
        this.notice = notice;
    }
}