package com.pmnato.fortus.category.service;

import com.pmnato.fortus.shared.commons._interface.IService;
import com.pmnato.fortus.category.dto.CategoryDto;
import com.pmnato.fortus.category.entity.Category;
import com.pmnato.fortus.category.exception.not_found.CategoryNotFoundException;
import com.pmnato.fortus.shared.exception.validation.ValidationException;
import com.pmnato.fortus.category.repository.CategoryRepository;
import com.pmnato.fortus.category.service.request.CategoryRequest;
import com.pmnato.fortus.category.service.validator.CategoryValidator;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import lombok.NonNull;

@Data
@Service
@AllArgsConstructor
public class CategoryService implements IService<CategoryDto, CategoryRequest>
{
    private final CategoryRepository repository;

    public List<CategoryDto> findAll() {
        return repository.findAll().stream()
                .map(this::mapToDto)
                .toList();
    }

    public CategoryDto findById(@NonNull Long id) {
        Category Category = repository.findById(id).orElseThrow(CategoryNotFoundException::new);
        return mapToDto(Category);
    }

    public Long save(CategoryRequest request) {
        CategoryValidator validator = new CategoryValidator(request);
        if (!validator.isValidCreation()) {
            throw new ValidationException(validator.getErrors());
        }

        Category Category = new Category(
                null,
                request.name(),
                request.imageUrl(),
                new ArrayList<>()
        );

        Long id = repository.save(Category).getId();
        return id;
    }

    public CategoryDto update(@NonNull Long id, CategoryRequest request) {
        CategoryValidator validator = new CategoryValidator(request);
        if (!validator.isValid()) {
            throw new ValidationException(validator.getErrors());
        }

        Category category = repository.findById(id).orElseThrow(CategoryNotFoundException::new);
        setData(category, request);
        Objects.requireNonNull(category);
        repository.save(category);
        
        return mapToDto(category);
    }

    public void delete(@NonNull Long id) {
        try {
            repository.deleteById(id);
        } catch (EmptyResultDataAccessException e) {
            throw new CategoryNotFoundException();
        }
    }

    private CategoryDto mapToDto(Category Category) {
        return new CategoryDto(
                Category.getId(),
                Category.getName(),
                Category.getImageUrl()
        );
    }

    private void setData(Category Category, CategoryRequest request) {
        Category.setName(request.name());
        Category.setImageUrl(request.imageUrl());
    }
}
