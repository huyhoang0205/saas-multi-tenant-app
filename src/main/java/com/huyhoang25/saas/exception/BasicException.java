package com.huyhoang25.saas.exception;

import lombok.Getter;

@Getter
public class BasicException extends RuntimeException {

    private final String message;

    public BasicException(final String message) {
        super(message);
        this.message = message;
    }
}
