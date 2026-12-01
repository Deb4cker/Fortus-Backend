package com.pmnato.fortus.user.service.response;

import com.pmnato.fortus.shared.service.response.Response;

public record RegisterResponse(
        Long id,
        String name,
        String email
) implements Response { }
