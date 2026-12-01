package com.pmnato.fortus.category.exception.not_found;

import com.pmnato.fortus.shared.exception.not_found.NotFoundException;

import static com.pmnato.fortus.shared.commons.constants.EntityName.CAPITALIZED_CATEGORY;

public class CategoryNotFoundException extends NotFoundException {
    public CategoryNotFoundException() {
        super(CAPITALIZED_CATEGORY);
    }
}
