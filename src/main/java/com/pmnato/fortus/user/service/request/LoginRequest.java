package com.pmnato.fortus.user.service.request;

import com.pmnato.fortus.shared.service.request.Request;

public record LoginRequest(
        String email,
        String password
) implements Request{}
