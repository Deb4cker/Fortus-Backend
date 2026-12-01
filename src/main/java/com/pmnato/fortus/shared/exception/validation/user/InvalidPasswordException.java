package com.pmnato.fortus.shared.exception.validation.user;

import com.pmnato.fortus.shared.exception.validation.ValidationException;

public class InvalidPasswordException extends ValidationException {
    public InvalidPasswordException() {
        super("Invalid Password.");
    }
}
