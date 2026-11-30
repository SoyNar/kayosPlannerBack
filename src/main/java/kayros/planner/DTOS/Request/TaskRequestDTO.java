package kayros.planner.DTOS.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import kayros.planner.Utils.TaskPriority;
import kayros.planner.Utils.TaskStatus;

import java.time.LocalDate;

public record TaskRequestDTO( @NotBlank String name,
                              String description,
                              TaskStatus status,
                              TaskPriority priority,
                              LocalDate dueDate,
                              Long categoryId,
                              @NotNull Long spaceId,
                              Long userId)
{
}
