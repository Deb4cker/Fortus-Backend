package com.pmnato.fortus.shared.exception.not_found;

import static com.pmnato.fortus.shared.commons.constants.EntityName.CAPITALIZED_USER;

public class UserNotFoundException extends NotFoundException{
    public UserNotFoundException() {
        super(CAPITALIZED_USER);
    }
}
