package com.pmnato.fortus.training.dto;

import com.pmnato.fortus.shared.dto.Dto;

import com.pmnato.fortus.shared.enums.DayOfWeek;

import java.time.LocalDate;

public record TrainingDto(
        Long id,
        String description,
        LocalDate date,
        boolean status,
        long durationTimeMillis,
        DayOfWeek dayOfWeek
)implements Dto {}
