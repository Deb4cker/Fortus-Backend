package com.pmnato.fortus.shared.exception.auth_exception;

import com.pmnato.fortus.shared.exception.ApplicationException;

public class AuthException extends ApplicationException {
    public AuthException(String message) {
        super(message);
    }
}
