package kayros.planner.DTOS.Request;

import jakarta.validation.constraints.NotNull;
import kayros.planner.Utils.TaskStatus;

public record ChangeStatusRequestDTO(
                                     TaskStatus status) {
}
