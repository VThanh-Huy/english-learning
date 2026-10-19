package com.example.english_learning.common;

import java.util.Map;

public record ApiError(
        int status,
        String message,
        Map<String, String> fieldErrors
) {
}