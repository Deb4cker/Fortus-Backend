package com.pmnato.fortus.training.entity;

import com.pmnato.fortus.user.entity.User;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.pmnato.fortus.shared.enums.DayOfWeek;

import static com.pmnato.fortus.shared.commons.constants.EntityName.TRAINING;
import static com.pmnato.fortus.shared.commons.constants.JoinColumns.*;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Training
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String description;
    private LocalDate date;
    private boolean status;
    private long durationTimeMillis;
    private DayOfWeek dayOfWeek;

    @ManyToOne
    @JoinColumn(name = USER_ID, nullable = false)
    @JsonBackReference
    private User user;

    @OneToMany(mappedBy = TRAINING, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TrainingExercise> trainingExercises;

    public Training(Long id, String description, LocalDate date, boolean status, long l, DayOfWeek dayOfWeek) {
    }
}
