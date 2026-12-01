package com.pmnato.fortus.user.service.request;

import com.pmnato.fortus.shared.service.request.Request;

public record UserRequest(
        String firstName,
        String midName,
        String lastName,
        String email,
        String password,
        String passwordConfirmation
) implements Request {}
