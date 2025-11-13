package app.taskify_b.services;

import app.taskify_b.domain.entities.Category;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

public interface CategoryService {
    List<Category> getAllCategories();
    Category createCategory(Category category);

    void deleteCategory(UUID id);
}
