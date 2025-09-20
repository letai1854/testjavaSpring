package com.example.demo.exception;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Getter
public enum ErrorCode {
    USER_EXITED ( 1001, "User Exited",HttpStatus.BAD_REQUEST ),
    UNCATEGORIZED (9999, "uncategorized error",HttpStatus.INTERNAL_SERVER_ERROR),
    USERNAME_INVALID(1003, "Username must be at least 3 characters",HttpStatus.BAD_REQUEST),
    PASSWORD_INVALID(1004, "Password must be at least 8 characters",HttpStatus.BAD_REQUEST),
    USER_NOT_EXITED ( 1005, "User not Exited",HttpStatus.NOT_FOUND ),
    UNAUTHENTICATED ( 1006, "User not Exited",HttpStatus.UNAUTHORIZED ),
    UNAUTHORIZED ( 1007, "you do not have permission",HttpStatus.FORBIDDEN ),

    ;

    private  int code;
    private  String message;
    private HttpStatusCode  statusCode;
    ErrorCode(int code, String message, HttpStatusCode statusCode) {
        this.code = code;
        this.message = message;
        this.statusCode = statusCode;
    }
}
