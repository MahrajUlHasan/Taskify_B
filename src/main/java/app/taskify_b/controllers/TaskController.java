package app.taskify_b.controllers;

import app.taskify_b.dtos.TaskDto;
import app.taskify_b.mappers.TaskMapper;
import app.taskify_b.services.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
@RequiredArgsConstructor
public class TaskController {

    private TaskService taskService;
    TaskMapper taskMapper;

    public ResponseEntity<List<TaskDto>> getAllTasks() {

        return null;
    }
}
