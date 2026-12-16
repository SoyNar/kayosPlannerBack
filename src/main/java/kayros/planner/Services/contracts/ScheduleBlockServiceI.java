package kayros.planner.Services.contracts;

import kayros.planner.DTOS.Request.ScheduleBlockRequestDTO;
import kayros.planner.DTOS.Response.ScheduleBlockResponseDTO;

import java.util.List;

public interface ScheduleBlockServiceI {

    ScheduleBlockResponseDTO create(ScheduleBlockRequestDTO request, Long userId);
    List<ScheduleBlockResponseDTO> findMineBySpace(Long spaceId, Long userId);
    ScheduleBlockResponseDTO update(ScheduleBlockRequestDTO request, Long blockId,Long userId);

}
