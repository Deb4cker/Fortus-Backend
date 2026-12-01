package com.pmnato.fortus.equipment.service.request;

import com.pmnato.fortus.shared.service.request.Request;

public record EquipmentRequest(
        String name,
        double weight,
        String imageUrl
)implements Request {}