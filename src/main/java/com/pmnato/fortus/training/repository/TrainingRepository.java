package com.pmnato.fortus.training.repository;

import com.pmnato.fortus.training.entity.Training;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrainingRepository extends JpaRepository<Training, Long> {
}
