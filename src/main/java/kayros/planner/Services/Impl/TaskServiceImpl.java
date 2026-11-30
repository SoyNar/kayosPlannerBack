package kayros.planner.Services.Impl;

import kayros.planner.DTOS.Request.TaskRequestDTO;
import kayros.planner.DTOS.Response.TaskResponseDTO;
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

    @Override
    public List<TaskResponseDTO> all() {
        return mapper.toDtoList(taskRepo.findAllBy());
    }

    @Transactional
    @Override
    public TaskResponseDTO create(TaskRequestDTO requestDTO) {
        Task task = mapper.toEntity(requestDTO);
        relationResolver.toAssignTo(task,requestDTO.spaceId(),requestDTO.categoryId(),requestDTO.userId());
        return mapper.toDTO(taskRepo.save(task));
    }
}
