package kayros.planner.DTOS.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SpaceRequestDTO(@NotBlank String name
                            ) {
}
