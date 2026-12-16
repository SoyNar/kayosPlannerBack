package kayros.planner.Services.contracts;

import kayros.planner.DTOS.Request.CategoryRequestDTO;
import kayros.planner.DTOS.Response.CategoryResponseDTO;

import java.util.List;

public interface CategoryServiceI {

    List<CategoryResponseDTO> allByUserId(Long userId);
    CategoryResponseDTO create(Long userId,CategoryRequestDTO requestDTO);
}
