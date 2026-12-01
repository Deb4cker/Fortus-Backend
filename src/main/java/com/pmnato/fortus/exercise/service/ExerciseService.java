package com.pmnato.fortus.exercise.service;

import com.pmnato.fortus.shared.commons._interface.IService;
import com.pmnato.fortus.exercise.dto.ExerciseDto;
import com.pmnato.fortus.category.entity.Category;
import com.pmnato.fortus.exercise.entity.Exercise;
import com.pmnato.fortus.equipment.entity.Equipment;
import com.pmnato.fortus.exercise.entity.ExerciseEquipment;
import com.pmnato.fortus.equipment.exception.not_found.EquipmentNotFoundException;
import com.pmnato.fortus.shared.exception.validation.ValidationException;
import com.pmnato.fortus.category.repository.CategoryRepository;
import com.pmnato.fortus.equipment.repository.EquipmentRepository;
import com.pmnato.fortus.exercise.repository.ExerciseRepository;
import com.pmnato.fortus.exercise.service.request.ExerciseRequest;
import com.pmnato.fortus.exercise.service.validator.ExerciseValidator;

import lombok.NonNull;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pmnato.fortus.category.exception.not_found.CategoryNotFoundException;
import com.pmnato.fortus.exercise.exception.not_found.ExerciseNotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ExerciseService implements IService<ExerciseDto, ExerciseRequest> {
    private final ExerciseRepository repository;
    private final CategoryRepository categoryRepository;
    private final EquipmentRepository equipmentRepository;

    public List<ExerciseDto> findAll() {
        return repository.findAll().stream()
                .map(this::mapToDto)
                .toList();
    }

    public ExerciseDto findById(@NonNull Long id) {
        Exercise exercise = repository.findById(id).orElseThrow(ExerciseNotFoundException::new);
        return mapToDto(exercise);
    }

    @Transactional
    public Long save(ExerciseRequest request) {
        ExerciseValidator validator = new ExerciseValidator(request);
        if (!validator.isValidCreation()) {
            throw new ValidationException(validator.getErrors());
        }

        Long categoryId = Objects.requireNonNull(request.categoryId());
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(CategoryNotFoundException::new);
        List<Equipment> equipments = findEquipments(request.equipmentIds());

        Exercise exercise = new Exercise(
                null,
                request.name(),
                request.difficultyLevel(),
                request.repetitions(),
                request.suggestedTime(),
                request.imageUrl(),
                request.VideoUrl(),
                new ArrayList<>(),
                new ArrayList<>(),
                category
        );
        addEquipmentAssociations(exercise, equipments);

        return repository.save(exercise).getId();
    }

    @Transactional
    public ExerciseDto update(@NonNull Long id, ExerciseRequest request){
        ExerciseValidator validator = new ExerciseValidator(request);
        if (!validator.isValid()) {
            throw new ValidationException(validator.getErrors());
        }

        Long categoryId = Objects.requireNonNull(request.categoryId());
        Exercise exercise = repository.findById(id).orElseThrow(ExerciseNotFoundException::new);
        Category category = categoryRepository.findById(categoryId).orElseThrow(CategoryNotFoundException::new);
        setData(exercise, request);
        exercise.setCategory(category);
        if (request.equipmentIds() != null) {
            List<Equipment> equipments = findEquipments(request.equipmentIds());
            exercise.getExerciseEquipments().clear();
            addEquipmentAssociations(exercise, equipments);
        }
        repository.save(exercise);
        
        return mapToDto(exercise);
    }

    @Transactional
    public void delete(@NonNull Long id) {
        Exercise exercise = repository.findById(id).orElseThrow(ExerciseNotFoundException::new);
        Objects.requireNonNull(exercise);
        repository.delete(exercise);
    }

    private ExerciseDto mapToDto(Exercise exercise) {
        return new ExerciseDto(
                exercise.getId(),
                exercise.getName(),
                exercise.getRepetitions(),
                exercise.getDifficultyLevel(),
                exercise.getSuggestedTime(),
                exercise.getImageUrl(),
                exercise.getVideoUrl()
        );
    }

    private void setData (Exercise exercise, ExerciseRequest request){
        exercise.setDifficultyLevel(request.difficultyLevel());
        exercise.setName(request.name());
        exercise.setRepetitions(request.repetitions());
        exercise.setImageUrl(request.imageUrl());
        exercise.setVideoUrl(request.VideoUrl());
        exercise.setSuggestedTime(request.suggestedTime());
    }

    private List<Equipment> findEquipments(List<Long> equipmentIds) {
        if (equipmentIds == null || equipmentIds.isEmpty()) {
            return List.of();
        }

        List<Long> distinctIds = equipmentIds.stream()
            .distinct()
            .toList();

        Objects.requireNonNull(distinctIds);

        Map<Long, Equipment> equipmentsById = equipmentRepository.findAllById(distinctIds).stream()
            .collect(Collectors.toMap(
                equipment -> java.util.Objects.requireNonNull(equipment).getId(),
                equipment -> equipment,
                (first, ignored) -> first));

        if (equipmentsById.size() != distinctIds.size()) {
            throw new EquipmentNotFoundException();
        }

        return distinctIds.stream().map(equipmentsById::get).toList();
    }

    private void addEquipmentAssociations(Exercise exercise, List<Equipment> equipments) {
        for (Equipment equipment : equipments) {
            exercise.getExerciseEquipments().add(new ExerciseEquipment(null, exercise, equipment));
        }
    }
}
