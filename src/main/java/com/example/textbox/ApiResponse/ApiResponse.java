package com.example.textbox.ApiResponse;

public class ApiResponse {

    private boolean success;
    private String message;
    private String studentName;

    public ApiResponse(boolean success, String message, String studentName) {
        this.success = success;
        this.message = message;
        this.studentName = studentName;
    }

    // Getters
    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public String getStudentName() {
        return studentName;
    }
}
