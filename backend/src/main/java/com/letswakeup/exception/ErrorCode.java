package com.letswakeup.exception;

import org.springframework.http.HttpStatus;

public enum ErrorCode {
    ITEM_NOT_FOUND(HttpStatus.NOT_FOUND),
    DUPLICATE_ITEM_NAME(HttpStatus.CONFLICT),
    MINIMUM_ACTIVE_ITEMS_REQUIRED(HttpStatus.BAD_REQUEST),
    MAX_ITEMS_LIMIT_REACHED(HttpStatus.BAD_REQUEST),
    DEFAULT_USER_NOT_FOUND(HttpStatus.INTERNAL_SERVER_ERROR),
    VALIDATION_ERROR(HttpStatus.BAD_REQUEST),
    INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR);

    private final HttpStatus httpStatus;

    ErrorCode(HttpStatus httpStatus) {
        this.httpStatus = httpStatus;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}
