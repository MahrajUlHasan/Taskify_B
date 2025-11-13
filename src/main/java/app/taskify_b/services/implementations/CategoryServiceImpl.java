package app.taskify_b.services.implementations;

import app.taskify_b.domain.entities.Category;
import app.taskify_b.repositories.CategoryRepository;
import app.taskify_b.services.CategoryService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    final private CategoryRepository categoryRepository;

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findallWithTaskCount();
    }

    @Override
    @Transactional
    public Category createCategory(Category category) {
        if(categoryRepository.existsByNameIgnoreCase(category.getName())){
            throw new IllegalArgumentException("Category with name : " + category.getName() + " already exists");
        }
        else {
            return categoryRepository.save(category);
        }
    }

    @Override
    public void deleteCategory(UUID id) {

        Optional<Category> categoryToDelete = categoryRepository.findById(id);


        if(categoryToDelete.isPresent()){
            if(!categoryToDelete.get().getTasks().isEmpty()){
                throw new IllegalStateException("Category with id : " + id + " is not empty");
            }
            else {
                categoryRepository.deleteById(id);
            }
        }
    }
}
