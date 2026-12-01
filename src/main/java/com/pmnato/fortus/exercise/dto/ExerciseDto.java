package com.pmnato.fortus.exercise.dto;

import com.pmnato.fortus.shared.dto.Dto;

import com.pmnato.fortus.shared.enums.Difficulty;

public record ExerciseDto(
        Long id,
        String name,
        int repetitions,
        Difficulty difficultyLevel,
        String suggestedTime,
        String imageUrl,
        String VideoUrl
) implements Dto {}