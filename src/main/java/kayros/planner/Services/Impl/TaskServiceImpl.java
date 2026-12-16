package kayros.planner.Services.Impl;

import kayros.planner.DTOS.Request.ChangeStatusRequestDTO;
import kayros.planner.DTOS.Request.TaskRequestDTO;
import kayros.planner.DTOS.Response.ChangeStatusResponseDTO;
import kayros.planner.DTOS.Response.TaskResponseDTO;
import kayros.planner.Exceptions.Customs.EntityNotFoundException;
import kayros.planner.Mappers.TaskMapper;
import kayros.planner.Models.Task;
import kayros.planner.RelationalResolvers.TaskRelationResolver;
import kayros.planner.Repositories.TaskRepository;
import kayros.planner.Services.contracts.TaskServiceI;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskServiceI {

   private  final TaskRepository taskRepo;

   private final TaskMapper  mapper;
   private final TaskRelationResolver  relationResolver;

   public  TaskServiceImpl(TaskRepository  taskRepo, TaskMapper mapper, TaskRelationResolver relationResolver)
   {
       this.taskRepo = taskRepo;
       this.mapper = mapper;
       this.relationResolver = relationResolver;


   }


    @Transactional
    @Override
    public TaskResponseDTO create(TaskRequestDTO requestDTO,Long userID) {
        Task task = mapper.toEntity(requestDTO);
        relationResolver.toAssignTo(task,requestDTO.spaceId(),requestDTO.categoryId(),userID);
        return mapper.toDTO(taskRepo.save(task));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponseDTO> findMineBySpace(Long userId,Long spaceId) {
        return mapper.toDtoList(taskRepo.findAllBySpaceIdAndSpaceUserId(spaceId, userId));
    }

    @Override
    public TaskResponseDTO changeStatus(Long id,ChangeStatusRequestDTO requestDTO) {

       Task task = this.taskRepo.findById(id).orElseThrow(()-> new EntityNotFoundException("Tarea no encontrada"));
       task.setStatus(requestDTO.status());
       Task saved = this.taskRepo.save(task);
        return mapper.toDTO(saved);
    }
}
