package app.taskify_b.services;

import app.taskify_b.domain.entities.Task;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface TaskService {

    List<Task> getAllTasks();


}
