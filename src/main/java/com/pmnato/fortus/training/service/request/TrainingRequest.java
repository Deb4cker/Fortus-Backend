package com.pmnato.fortus.training.service.request;

import com.pmnato.fortus.shared.service.request.Request;

import com.pmnato.fortus.shared.enums.DayOfWeek;
import java.time.LocalDate;

public record TrainingRequest(
        String description,
        LocalDate date,
        boolean status,
        long durationTimeMillis,
        DayOfWeek dayOfWeek
)implements Request {}