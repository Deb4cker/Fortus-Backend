package com.pmnato.fortus.category.repository;

import com.pmnato.fortus.category.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
