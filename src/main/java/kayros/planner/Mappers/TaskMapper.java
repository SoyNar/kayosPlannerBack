package kayros.planner.Mappers;

import kayros.planner.DTOS.Request.TaskRequestDTO;
import kayros.planner.DTOS.Response.TaskResponseDTO;
import kayros.planner.Models.Task;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    TaskResponseDTO toDTO(Task task);

    @Mapping(target = "id",ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "space", ignore = true)
    Task toEntity(TaskRequestDTO dto);

    List<TaskResponseDTO> toDtoList(List<Task> tasks);
}
