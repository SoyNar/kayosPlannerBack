package kayros.planner.DTOS.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import kayros.planner.Utils.CategoryColor;

public record CategoryRequestDTO(
       @NotBlank String name,
       @NotNull CategoryColor color) {
}
