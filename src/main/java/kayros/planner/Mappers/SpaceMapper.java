package kayros.planner.Mappers;

import kayros.planner.DTOS.Request.SpaceRequestDTO;
import kayros.planner.DTOS.Response.SpaceResponseDTO;
import kayros.planner.Models.Space;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SpaceMapper {

    @Mapping(target = "userId",source = "user.id")
    SpaceResponseDTO toDTO(Space space);

    @Mapping(target = "id",ignore = true)
    @Mapping(target = "user",ignore = true)
    @Mapping(target = "tasks",ignore = true)
    @Mapping(target = "scheduleBlocks",ignore = true)
    Space toEntity(SpaceRequestDTO responseDTO);

    List<SpaceResponseDTO> toDTOList(List<Space> spaces);


}
