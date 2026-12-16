package kayros.planner.Controllers;

import jakarta.validation.Valid;
import kayros.planner.DTOS.Request.ScheduleBlockRequestDTO;
import kayros.planner.DTOS.Response.AuthUser;
import kayros.planner.DTOS.Response.ScheduleBlockResponseDTO;
import kayros.planner.Services.contracts.ScheduleBlockServiceI;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/schedule-block")
public class ScheduleBlockController {

    private  final ScheduleBlockServiceI scheduleBlockService;


    public ScheduleBlockController(ScheduleBlockServiceI blockService){
        this.scheduleBlockService = blockService;
    }


    @PostMapping
    public ResponseEntity<ScheduleBlockResponseDTO> create(@Valid @RequestBody ScheduleBlockRequestDTO req,
                                                           @AuthenticationPrincipal AuthUser user){
        ScheduleBlockResponseDTO responseDto = this.scheduleBlockService.create(req,user.id());
        return  ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }


    @GetMapping("/{spaceId}")
    public ResponseEntity<List<ScheduleBlockResponseDTO>> findMySpace(@PathVariable Long spaceId,
                                                                      @AuthenticationPrincipal AuthUser user)
    {
        List<ScheduleBlockResponseDTO> list = this.scheduleBlockService.findMineBySpace(spaceId,user.id());
        return  ResponseEntity.status(HttpStatus.OK).body(list);

    }

    @Transactional
    @PutMapping("/{id}")
    public  ResponseEntity<ScheduleBlockResponseDTO> update(@PathVariable Long id,
                                                           @Valid @RequestBody ScheduleBlockRequestDTO req,
                                                                @AuthenticationPrincipal AuthUser user){
        ScheduleBlockResponseDTO resp = this.scheduleBlockService.update(req,id,user.id());
        return  ResponseEntity.status(HttpStatus.OK).body(resp);
    }
}
