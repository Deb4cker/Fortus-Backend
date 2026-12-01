package com.pmnato.fortus.equipment.dto;

import com.pmnato.fortus.shared.dto.Dto;

public record EquipmentDto(
        long id,
        String name,
        double weight,
        String imageUrl
)implements Dto{}
