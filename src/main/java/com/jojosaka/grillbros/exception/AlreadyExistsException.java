package com.jojosaka.grillbros.exception;

import com.jojosaka.grillbros.model.Category;

public class AlreadyExistsException extends RuntimeException {
    public AlreadyExistsException(String message) {
        super(message);
    }
}
