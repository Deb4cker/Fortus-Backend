package com.pmnato.fortus.training.repository;

import com.pmnato.fortus.training.entity.TrainingExercise;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrainingExerciseRepository extends JpaRepository<TrainingExercise, Long> {
}
