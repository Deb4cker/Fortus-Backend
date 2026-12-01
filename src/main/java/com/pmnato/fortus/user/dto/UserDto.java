package com.pmnato.fortus.user.dto;

import com.pmnato.fortus.shared.dto.Dto;

public record UserDto(
        Long id,
        String firstName,
        String midName,
        String lastName,
        String email
) implements Dto{}
