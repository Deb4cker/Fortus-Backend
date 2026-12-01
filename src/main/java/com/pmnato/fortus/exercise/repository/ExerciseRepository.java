package com.pmnato.fortus.exercise.repository;

import com.pmnato.fortus.exercise.entity.Exercise;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExerciseRepository extends JpaRepository<Exercise, Long> {
}