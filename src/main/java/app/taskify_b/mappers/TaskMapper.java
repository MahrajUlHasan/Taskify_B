package app.taskify_b.mappers;

import app.taskify_b.domain.entities.Task;
import app.taskify_b.dtos.TaskDto;
import app.taskify_b.repositories.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;


@Mapper(componentModel = "spring"  , unmappedTargetPolicy = ReportingPolicy.IGNORE)
@RequiredArgsConstructor
public class TaskMapper {
    private TaskRepository taskRepository;

    TaskDto toDto(Task task)
    {
        return null;
    }


}