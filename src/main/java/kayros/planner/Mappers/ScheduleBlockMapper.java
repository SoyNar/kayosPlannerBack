package kayros.planner.Mappers;

import kayros.planner.DTOS.Request.ScheduleBlockRequestDTO;
import kayros.planner.DTOS.Response.ScheduleBlockResponseDTO;
import kayros.planner.Models.ScheduleBlock;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ScheduleBlockMapper {

    @Mapping(target = "space",ignore = true)
    @Mapping(target = "category", ignore = true)
    ScheduleBlock toEntity(ScheduleBlockRequestDTO dto);

    ScheduleBlockResponseDTO toDTO(ScheduleBlock block);

    List<ScheduleBlockResponseDTO> toDTOList(List<ScheduleBlock> blocks);
}
