package kayros.planner.Controllers;

import jakarta.validation.Valid;
import kayros.planner.DTOS.Request.SpaceRequestDTO;
import kayros.planner.DTOS.Response.AuthUser;
import kayros.planner.DTOS.Response.SpaceResponseDTO;
import kayros.planner.Services.contracts.SpaceServiceI;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/space")
public class SpaceController {

    private  final SpaceServiceI spaceServiceI;

    public  SpaceController(SpaceServiceI spaceServiceI){
        this.spaceServiceI = spaceServiceI;
    }


    @PostMapping
    public ResponseEntity<SpaceResponseDTO> create (@Valid  @RequestBody SpaceRequestDTO requestDTO, @AuthenticationPrincipal AuthUser authUser){
       SpaceResponseDTO responseDTO = this.spaceServiceI.create(requestDTO, authUser.id());
       return  ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);

    }

    @GetMapping
    public ResponseEntity<List<SpaceResponseDTO>> allByUser(@AuthenticationPrincipal AuthUser user){
        List<SpaceResponseDTO> spacesDTO = this.spaceServiceI.allByUser(user.id());
        return  ResponseEntity.status(HttpStatus.OK).body(spacesDTO);
    }

}
