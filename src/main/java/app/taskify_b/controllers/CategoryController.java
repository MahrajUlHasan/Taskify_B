package app.taskify_b.controllers;

import app.taskify_b.domain.entities.Category;
import app.taskify_b.dtos.CategoryDto;
import app.taskify_b.mappers.CategoryMapper;
import app.taskify_b.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;

    @GetMapping
    public ResponseEntity<List<CategoryDto>> getAllCategories() {
        List<CategoryDto> categories = categoryService.getAllCategories().stream().map(categoryMapper::toDto).toList() ;

        return ResponseEntity.ok(categories);

    }
}
