package app.taskify_b.mappers;

import app.taskify_b.domain.entities.Category;
import app.taskify_b.domain.entities.Task;
import app.taskify_b.dtos.CategoryDto;
import app.taskify_b.dtos.CreateCategoryRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring"  , unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CategoryMapper {

    @Mapping(target = "taskCount" ,source = "tasks" , qualifiedByName = "calculateTaskCount")
    CategoryDto toDto(Category category);


    Category toEntity(CreateCategoryRequest request);

    @Named("calculateTaskCount")
    default Long calculateTaskCount(List<Task> tasks)
    {
        if (tasks.isEmpty()) return 0L;
        return (long) tasks.size();
    }
}
