package kayros.planner.Services.contracts;

import kayros.planner.DTOS.Response.TaskResponseDTO;

import java.util.List;

public interface TaskServiceI {

    List<TaskResponseDTO> all();
}
