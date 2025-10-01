package com.example.loan_app.Exception;

import lombok.Data;

@Data
public class ApplicationError {
    private int code;
    private String message;
    private String details;

}
