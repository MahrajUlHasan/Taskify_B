package app.taskify_b.repositories;

import app.taskify_b.domain.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CategoryRepository extends JpaRepository<Category, UUID> {

    @Query("Select c from Category c left join fetch c.tasks")
    public List<Category> findallWithTaskCount();

    public boolean existsByNameIgnoreCase(String name);
}



