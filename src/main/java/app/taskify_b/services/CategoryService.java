package app.taskify_b.services;

import app.taskify_b.domain.entities.Category;
import app.taskify_b.dtos.CategoryDto;

import java.util.List;

public interface CategoryService {
    List<Category> getAllCategories();
}
