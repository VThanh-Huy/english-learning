package com.example.english_learning.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.Locale;

public record RegisterRequest(

        @NotBlank(message = "Email không được để trống")
        @Email(message = "Email không hợp lệ")
        @Size(max = 255, message = "Email không được vượt quá 255 ký tự")
        String email,

        @NotBlank(message = "Mật khẩu không được để trống")
        @Size(
                min = 12,
                max = 72,
                message = "Mật khẩu phải có từ 12 đến 72 ký tự"
        )
        String password,

        @NotBlank(message = "Tên hiển thị không được để trống")
        @Size(
                max = 100,
                message = "Tên hiển thị không được vượt quá 100 ký tự"
        )
        String displayName

) {

    public RegisterRequest {
        if (email != null) {
            email = email.trim().toLowerCase(Locale.ROOT);
        }

        if (displayName != null) {
            displayName = displayName.trim();
        }
    }
}