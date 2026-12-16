package kayros.planner.Services.contracts;

import kayros.planner.DTOS.Request.SpaceRequestDTO;
import kayros.planner.DTOS.Response.SpaceResponseDTO;

import java.util.List;

public interface SpaceServiceI {

    SpaceResponseDTO create(SpaceRequestDTO requestDTO,Long UserId);
    List<SpaceResponseDTO> allByUser(Long userId);


}
