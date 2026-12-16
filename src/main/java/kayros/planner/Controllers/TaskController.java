package kayros.planner.Controllers;

import kayros.planner.DTOS.Request.ChangeStatusRequestDTO;
import kayros.planner.DTOS.Request.TaskRequestDTO;
import kayros.planner.DTOS.Response.AuthUser;
import kayros.planner.DTOS.Response.TaskResponseDTO;
import kayros.planner.Models.User;
import kayros.planner.Services.contracts.TaskServiceI;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {

    private final TaskServiceI taskServiceI;

    public  TaskController(TaskServiceI taskServiceI){
        this.taskServiceI = taskServiceI;
    }

    @PutMapping("/status/{id}")
    public ResponseEntity<TaskResponseDTO> changeStatus(  @PathVariable Long id,@RequestBody ChangeStatusRequestDTO requestDTO){
        TaskResponseDTO responseDTO = this.taskServiceI.changeStatus(id,requestDTO);
        return  ResponseEntity.status(HttpStatus.OK).body(responseDTO);
    }

    @PostMapping
    public ResponseEntity<TaskResponseDTO> create(@RequestBody TaskRequestDTO taskRequest ,@AuthenticationPrincipal AuthUser user, Long space)
    {
        TaskResponseDTO responseDTO  = this.taskServiceI.create(taskRequest,user.id());
        return  ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);

    }

    @GetMapping()
    public ResponseEntity<List<TaskResponseDTO>> list(@AuthenticationPrincipal AuthUser user, @RequestParam Long spaceId) {
        return ResponseEntity.ok(taskServiceI.findMineBySpace(user.id(),spaceId));
    }
}
