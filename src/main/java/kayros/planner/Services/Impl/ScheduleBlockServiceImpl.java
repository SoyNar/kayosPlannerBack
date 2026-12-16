package kayros.planner.Services.Impl;

import kayros.planner.DTOS.Request.ScheduleBlockRequestDTO;
import kayros.planner.DTOS.Response.ScheduleBlockResponseDTO;
import kayros.planner.Exceptions.Customs.EntityNotFoundException;
import kayros.planner.Exceptions.Customs.ValidationException;
import kayros.planner.Mappers.ScheduleBlockMapper;
import kayros.planner.Models.ScheduleBlock;
import kayros.planner.RelationalResolvers.ScheduleBlockRelationResolver;
import kayros.planner.Repositories.ScheduleBlockRepository;
import kayros.planner.Services.contracts.ScheduleBlockServiceI;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ScheduleBlockServiceImpl implements ScheduleBlockServiceI {

    private  final ScheduleBlockRepository blockRepo;
   private  final ScheduleBlockMapper mapper;
   private  final ScheduleBlockRelationResolver relationResolver;

   public ScheduleBlockServiceImpl(ScheduleBlockRepository blockRepo, ScheduleBlockMapper mapper,ScheduleBlockRelationResolver relationResolver){
       this.blockRepo = blockRepo;
       this.mapper = mapper;
       this.relationResolver = relationResolver;

   }

   @Transactional
    @Override
    public ScheduleBlockResponseDTO create(ScheduleBlockRequestDTO request, Long userId) {
       validate((request));
        ScheduleBlock block = mapper.toEntity(request);
        relationResolver.attach(block,request,userId);

        return mapper.toDTO(blockRepo.save(block));
    }

    @Transactional(readOnly = true)
    @Override
    public List<ScheduleBlockResponseDTO> findMineBySpace(Long spaceId, Long userId) {
       return  mapper.toDTOList(blockRepo.findAllBySpaceIdAndSpaceUserId(spaceId,userId));
    }

    @Override
    public ScheduleBlockResponseDTO update(ScheduleBlockRequestDTO request, Long blockId, Long userId)
    {
        validate(request);
        ScheduleBlock block = this.blockRepo.findByIdAndSpaceUserId(blockId,userId).orElseThrow(() -> new EntityNotFoundException("No se encontró"));
        block.setTitle(request.title());
        block.setStartTime(request.startTime());
        block.setEndTime(request.endTime());
        block.setWeekday(request.weekday());
        block.setBlockDate(request.blockDate());
        block.setNote(request.note());
        relationResolver.attach(block,request,userId);
        return mapper.toDTO(block);
    }

    private void  validate(ScheduleBlockRequestDTO req){
       if (!req.endTime().isAfter(req.startTime()))
           throw new ValidationException("La hora de fin debe ser mayor a la hora de inicio");
       if((req.weekday() == null ) == (req.blockDate() == null))
           throw new ValidationException("Indica dia de semana o una fecha, pero no ambos");

    }
}
