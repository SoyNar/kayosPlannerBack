package kayros.planner.DTOS.Response;

import kayros.planner.Utils.TaskStatus;

public record ChangeStatusResponseDTO(Long id, TaskStatus status, String name) {
}
