package com.pmnato.fortus.exercise.exception.not_found;

import com.pmnato.fortus.shared.exception.not_found.NotFoundException;

import static com.pmnato.fortus.shared.commons.constants.EntityName.CAPITALIZED_EXERCISE;

public class ExerciseNotFoundException extends NotFoundException {
    public ExerciseNotFoundException() {
        super(CAPITALIZED_EXERCISE);
    }
}