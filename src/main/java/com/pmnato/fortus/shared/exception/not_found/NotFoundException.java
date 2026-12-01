package com.pmnato.fortus.shared.exception.not_found;

import com.pmnato.fortus.shared.exception.ApplicationException;

public class NotFoundException extends ApplicationException {
    public NotFoundException(String entityName) {
        super(entityName + " not found");
    }
}
