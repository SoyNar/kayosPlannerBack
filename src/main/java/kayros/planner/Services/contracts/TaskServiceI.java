package kayros.planner.Services.contracts;

import kayros.planner.DTOS.Request.ChangeStatusRequestDTO;
import kayros.planner.DTOS.Request.TaskRequestDTO;
import kayros.planner.DTOS.Response.ChangeStatusResponseDTO;
import kayros.planner.DTOS.Response.TaskResponseDTO;

import java.util.List;

public interface TaskServiceI {

    TaskResponseDTO create(TaskRequestDTO requestDTO, Long userId);
    List<TaskResponseDTO> findMineBySpace(Long userId, Long spaceId);
    TaskResponseDTO changeStatus (Long id,ChangeStatusRequestDTO requestDTO);
}
