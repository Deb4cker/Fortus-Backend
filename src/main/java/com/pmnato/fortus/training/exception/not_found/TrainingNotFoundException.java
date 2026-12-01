package com.pmnato.fortus.training.exception.not_found;

import com.pmnato.fortus.shared.exception.not_found.NotFoundException;

import static com.pmnato.fortus.shared.commons.constants.EntityName.CAPITALIZED_TRAINING;

public class TrainingNotFoundException extends NotFoundException {
    public TrainingNotFoundException(){
        super(CAPITALIZED_TRAINING);
    }
}
