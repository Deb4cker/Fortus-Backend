package com.pmnato.fortus.equipment.repository;

import com.pmnato.fortus.equipment.entity.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipmentRepository extends JpaRepository<Equipment, Long > {
}
