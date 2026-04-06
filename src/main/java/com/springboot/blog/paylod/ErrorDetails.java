package com.springboot.blog.paylod;

import java.util.Date;

public class ErrorDetails {
    private Date timetsamp;
    private String message;
    private String details;

    public ErrorDetails(Date timetsamp, String message, String details) {
        this.timetsamp = timetsamp;
        this.message = message;
        this.details = details;
    }

    public Date getTimetsamp() {
        return timetsamp;
    }

    public String getMessage() {
        return message;
    }

    public String getDetails() {
        return details;
    }
}
