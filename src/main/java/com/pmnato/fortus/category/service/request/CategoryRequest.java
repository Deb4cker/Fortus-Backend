package com.pmnato.fortus.category.service.request;

import com.pmnato.fortus.shared.service.request.Request;

public record CategoryRequest (
        String name,
        String imageUrl
) implements Request {}
