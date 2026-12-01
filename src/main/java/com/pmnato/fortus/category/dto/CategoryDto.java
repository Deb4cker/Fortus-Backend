package com.pmnato.fortus.category.dto;

import com.pmnato.fortus.shared.dto.Dto;

public record CategoryDto(
        Long id,
        String name,
        String imageUrl
) implements Dto {}
