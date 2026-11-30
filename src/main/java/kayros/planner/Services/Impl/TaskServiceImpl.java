package kayros.planner.Services.Impl;

import kayros.planner.DTOS.Response.TaskResponseDTO;
import kayros.planner.Mappers.TaskMapper;
import kayros.planner.Repositories.TaskRepository;
import kayros.planner.Services.contracts.TaskServiceI;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskServiceI {

   private  final TaskRepository taskRepo;

   private final TaskMapper  mapper;

   public  TaskServiceImpl(TaskRepository  taskRepo, TaskMapper mapper)
   {
       this.taskRepo = taskRepo;
       this.mapper = mapper;

   }

    @Override
    public List<TaskResponseDTO> all() {
        return mapper.toDtoList(taskRepo.findAllBy());
    }
}
