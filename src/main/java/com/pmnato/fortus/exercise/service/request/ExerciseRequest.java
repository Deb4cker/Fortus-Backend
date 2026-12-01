package com.pmnato.fortus.exercise.service.request;

import com.pmnato.fortus.shared.service.request.Request;

import com.pmnato.fortus.shared.enums.Difficulty;

import java.util.List;

public record ExerciseRequest (
        String name,
        int repetitions,
        Difficulty difficultyLevel,
        String suggestedTime,
        String imageUrl,
        String VideoUrl,
        Long categoryId,
        List<Long> equipmentIds
) implements Request{}
