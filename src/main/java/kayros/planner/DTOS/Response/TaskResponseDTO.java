package kayros.planner.DTOS.Response;

import kayros.planner.Utils.TaskPriority;
import kayros.planner.Utils.TaskStatus;

public record TaskResponseDTO(Long id,
                              String title,
                              TaskStatus status,
                              TaskPriority priority
) {
}
