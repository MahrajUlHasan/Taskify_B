package app.taskify_b.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateCategoryRequest {
    @NotBlank(message = "Name is required")
    @Size(min = 3 , max = 20 , message = "Name must be between 3 and 20 characters")
    @Pattern(regexp = "^[a-zA-Z0-9-]*$", message = "Name can only contain letters and numbers and \"-\"")
    private String name;

}
