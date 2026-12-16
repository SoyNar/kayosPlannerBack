package kayros.planner.DTOS.Response;

import kayros.planner.Utils.CategoryColor;

public record CategoryResponseDTO(
        Long id,
        String name,
        CategoryColor color
) {
}
