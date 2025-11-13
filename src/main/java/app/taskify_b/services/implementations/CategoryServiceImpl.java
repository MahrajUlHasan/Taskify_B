package app.taskify_b.services.implementations;

import app.taskify_b.domain.entities.Category;
import app.taskify_b.repositories.CategoryRepository;
import app.taskify_b.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.hibernate.annotations.SecondaryRow;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    final private CategoryRepository categoryRepository;

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findallWithTaskCount();
    }
}
