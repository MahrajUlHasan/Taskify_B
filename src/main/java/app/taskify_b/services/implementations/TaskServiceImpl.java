package app.taskify_b.services.implementations;


import app.taskify_b.domain.entities.Task;
import app.taskify_b.repositories.TaskRepository;
import app.taskify_b.services.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    final private TaskRepository taskRepository;

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findallWithTaskCount();
    }
}

