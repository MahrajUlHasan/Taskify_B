package app.taskify_b.repositories;

import app.taskify_b.domain.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {
    @Query("Select t from Task t left join fetch t.tags")
    List<Task> findallWithTaskCount() ;
}
