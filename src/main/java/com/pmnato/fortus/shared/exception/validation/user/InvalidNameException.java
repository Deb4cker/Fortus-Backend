package com.pmnato.fortus.shared.exception.validation.user;

import com.pmnato.fortus.shared.exception.validation.ValidationException;

public class InvalidNameException extends ValidationException {
    public InvalidNameException() {
        super("Invalid name.");
    }
}
