package kayros.planner.Repositories;

import kayros.planner.Models.Space;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface SpaceRepository extends JpaRepository<Space,Long> {

    List<Space> findByUserIdOrderByIdAsc(Long userId);
    Optional<Space> findByIdAndUserId(Long id, Long userId);
}
