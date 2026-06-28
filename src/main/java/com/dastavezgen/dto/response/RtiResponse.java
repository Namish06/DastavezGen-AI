package com.dastavezgen.dto.response;

public class RtiResponse {

    private String document;

    public RtiResponse() {
    }

    public RtiResponse(String document) {
        this.document = document;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }
}