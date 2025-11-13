package app.taskify_b.controllers;

import app.taskify_b.domain.entities.Category;
import app.taskify_b.dtos.CategoryDto;
import app.taskify_b.dtos.CreateCategoryRequest;
import app.taskify_b.mappers.CategoryMapper;
import app.taskify_b.services.CategoryService;
import com.nimbusds.oauth2.sdk.http.HTTPResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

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

    @PostMapping
    public ResponseEntity<CategoryDto> createCategory(@Valid @RequestBody CreateCategoryRequest request) {
        Category cat = categoryMapper.toEntity(request);
        Category category = categoryService.createCategory(cat);
        return new ResponseEntity<>(categoryMapper.toDto(category) , HttpStatus.CREATED);
    }

    @DeleteMapping(path ="/{id}")
    public ResponseEntity<Void> deleteCategory(@Valid @PathVariable UUID id) {
        categoryService.deleteCategory(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
