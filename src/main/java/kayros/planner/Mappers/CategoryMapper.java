package kayros.planner.Mappers;

import kayros.planner.DTOS.Response.CategoryResponseDTO;
import kayros.planner.Models.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryResponseDTO toDTO (Category category);

    List<CategoryResponseDTO> toDTOList(List<Category> categories);
}
