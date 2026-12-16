package kayros.planner.DTOS.Response;

import kayros.planner.Utils.TaskPriority;
import kayros.planner.Utils.TaskStatus;

public record TaskResponseDTO(Long id,
                              String name,
                              String description,
                              String dueDate,
                              TaskStatus status,
                              TaskPriority priority
) {
}
