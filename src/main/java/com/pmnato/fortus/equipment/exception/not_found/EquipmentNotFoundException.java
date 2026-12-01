package com.pmnato.fortus.equipment.exception.not_found;

import com.pmnato.fortus.shared.exception.not_found.NotFoundException;

import static com.pmnato.fortus.shared.commons.constants.EntityName.CAPITALIZED_EQUIPMENT;

public class EquipmentNotFoundException extends NotFoundException  {
    public EquipmentNotFoundException(){
        super(CAPITALIZED_EQUIPMENT);
    }
}
