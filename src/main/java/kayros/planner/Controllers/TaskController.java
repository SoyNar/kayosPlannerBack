package kayros.planner.Controllers;

import kayros.planner.DTOS.Request.TaskRequestDTO;
import kayros.planner.DTOS.Response.TaskResponseDTO;
import kayros.planner.Services.contracts.TaskServiceI;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {

    private final TaskServiceI taskServiceI;

    public  TaskController(TaskServiceI taskServiceI){
        this.taskServiceI = taskServiceI;
    }

    @PostMapping
    public ResponseEntity<TaskResponseDTO> create(@RequestBody TaskRequestDTO taskRequest)
    {
        TaskResponseDTO responseDTO  = this.taskServiceI.create(taskRequest);
        return  ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);

    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> all(){
        List<TaskResponseDTO> response = this.taskServiceI.all();
        return  ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
