package com.pmnato.fortus.shared.exception.validation.user;

import com.pmnato.fortus.shared.exception.validation.ValidationException;

public class EmailAlreadyInUseException extends ValidationException {
    public EmailAlreadyInUseException() {
        super("The provided email is already in use.");
    }
}
