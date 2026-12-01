package com.pmnato.fortus.shared.exception.validation.user;

import com.pmnato.fortus.shared.exception.validation.ValidationException;

public class InvalidEmailException extends ValidationException {
    public InvalidEmailException() {
        super("Invalid email address.");
    }
}
