package com.demo.sbs.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ApiResponse<T> {
    private String status;
    private String msg;
    private String err;
    private T data;

    public static <T> ApiResponse<T> success(String msg, T data) {
        return new ApiResponse<>("success", msg, null, data);
    }

    public static <T> ApiResponse<T> failure(String err) {
        return new ApiResponse<>("failure", null, err, null);
    }
}
