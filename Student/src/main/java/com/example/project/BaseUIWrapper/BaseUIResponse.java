package com.example.project.BaseUIWrapper;

import java.io.Serializable;

public class BaseUIResponse<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    private T responsePayload;
    private String message;

    public BaseUIResponse() {}

    public BaseUIResponse(T data, String message) {
        this.responsePayload = data;
        this.message = message;
    }

    // Getters & Setters
    public T getResponsePayload() {
        return responsePayload;
    }

    public void setResponsePayload(T responsePayload) {
        this.responsePayload = responsePayload;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
