package kayros.planner.Repositories;

import kayros.planner.Models.ScheduleBlock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScheduleBlockRepository extends JpaRepository<ScheduleBlock,Long> {

    List<ScheduleBlock> findAllBySpaceIdAndSpaceUserId(Long spaceId, Long userId);
}
