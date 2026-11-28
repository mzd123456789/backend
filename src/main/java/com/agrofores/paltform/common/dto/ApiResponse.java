package com.agrofores.paltform.common.dto;

import lombok.Data;

@Data
public class ApiResponse<T> {
    protected boolean success;
    protected String message;
    protected T data;
    protected Integer statusCode;

    public ApiResponse() {}

    public ApiResponse(boolean success, String message, T data, Integer statusCode) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.statusCode = statusCode;
    }
    public static <T> ApiResponse<T> success(T data, String message) {
        return new ApiResponse<>(true, message, data, 200);
    }

    public static <T> ApiResponse<T> error(String message, int statusCode) {
        return new ApiResponse<>(false, message, null, statusCode);
    }

}
