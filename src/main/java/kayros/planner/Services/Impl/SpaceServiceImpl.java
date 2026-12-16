package kayros.planner.Services.Impl;

import kayros.planner.DTOS.Request.SpaceRequestDTO;
import kayros.planner.DTOS.Response.SpaceResponseDTO;
import kayros.planner.Exceptions.Customs.EntityNotFoundException;
import kayros.planner.Mappers.SpaceMapper;
import kayros.planner.Models.Space;
import kayros.planner.Repositories.SpaceRepository;
import kayros.planner.Repositories.UserRepository;
import kayros.planner.Services.contracts.SpaceServiceI;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SpaceServiceImpl implements SpaceServiceI {

    private  final SpaceMapper mapper;
    private  final UserRepository userRepo;
    private  final SpaceRepository spaceRepo;

    public SpaceServiceImpl(SpaceMapper mapper, UserRepository userRepo, SpaceRepository spaceRepo){
        this.mapper = mapper;
        this.spaceRepo = spaceRepo;
        this.userRepo = userRepo;
    }

    @Override
    public SpaceResponseDTO create(SpaceRequestDTO requestDTO, Long userId)
    {
        Space space = mapper.toEntity(requestDTO);

        space.setUser(userRepo.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado")));

        return mapper.toDTO(spaceRepo.save(space));
    }

    @Override
    @Transactional(readOnly = true)
    public List<SpaceResponseDTO> allByUser(Long userId) {
        List<Space> spaces = spaceRepo.findByUserIdOrderByIdAsc(userId);
        return  mapper.toDTOList(spaces);
    }
}
