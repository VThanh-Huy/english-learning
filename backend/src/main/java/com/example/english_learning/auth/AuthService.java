package com.example.english_learning.auth;

import com.example.english_learning.user.User;
import com.example.english_learning.user.UserRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.server.ResponseStatusException;

import java.nio.charset.StandardCharsets;

@Service
@Validated
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse register(@NotNull @Valid RegisterRequest request) {

        // BCrypt giới hạn đầu vào theo byte, không chỉ theo số ký tự.
        if (request.password().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Mật khẩu không được vượt quá 72 byte UTF-8"
            );
        }

        if (userRepository.existsByEmail(request.email())) {
            throw emailAlreadyExists();
        }

        String passwordHash = passwordEncoder.encode(request.password());

        User user = new User(
                request.email(),
                passwordHash,
                request.displayName()
        );

        try {
            User savedUser = userRepository.saveAndFlush(user);
            return UserResponse.from(savedUser);

        } catch (DataIntegrityViolationException exception) {

            // Hai yêu cầu đồng thời vẫn có thể vượt qua existsByEmail.
            // Database là nơi quyết định cuối cùng về tính duy nhất.
            if (isEmailUniqueViolation(exception)) {
                throw emailAlreadyExists();
            }

            // Không biến các lỗi dữ liệu khác thành lỗi trùng email.
            throw exception;
        }
    }

    private ResponseStatusException emailAlreadyExists() {
        return new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Email đã được sử dụng"
        );
    }

    private boolean isEmailUniqueViolation(Throwable exception) {
        Throwable cause = exception;

        while (cause != null) {
            if (cause instanceof
                    org.hibernate.exception.ConstraintViolationException violation) {

                return "uq_users_email".equals(violation.getConstraintName());
            }

            cause = cause.getCause();
        }

        return false;
    }
}