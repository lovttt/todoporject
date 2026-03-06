package com.example.todo.dto;

public class EncryptedRequest {
    private String data;

    public EncryptedRequest() {
    }

    public EncryptedRequest(String data) {
        this.data = data;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }
}
