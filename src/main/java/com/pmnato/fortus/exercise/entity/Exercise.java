package com.pmnato.fortus.exercise.entity;

import com.pmnato.fortus.category.entity.Category;
import com.pmnato.fortus.training.entity.TrainingExercise;

import com.pmnato.fortus.shared.enums.Difficulty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

import static com.pmnato.fortus.shared.commons.constants.EntityName.EXERCISE;
import static com.pmnato.fortus.shared.commons.constants.JoinColumns.CATEGORY_ID;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Exercise
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;
    private Difficulty difficultyLevel;
    private int repetitions;
    private String suggestedTime;
    private String imageUrl;
    private String videoUrl;

    @OneToMany(mappedBy = EXERCISE, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TrainingExercise> trainingExercises;

    @OneToMany(mappedBy = EXERCISE, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExerciseEquipment> exerciseEquipments;

    @ManyToOne
    @JoinColumn(name = CATEGORY_ID)
    private Category category;

}
