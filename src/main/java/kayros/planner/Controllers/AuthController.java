package kayros.planner.Controllers;

import jakarta.validation.Valid;
import kayros.planner.DTOS.Request.LoginRequestDTO;
import kayros.planner.DTOS.Request.RegisterRequestDTO;
import kayros.planner.DTOS.Response.AuthUserResponseDTO;
import kayros.planner.Services.contracts.AuthServiceI;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private  final AuthServiceI authServiceI;

    public AuthController(AuthServiceI authServiceI){
        this.authServiceI = authServiceI;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthUserResponseDTO> register(@RequestBody RegisterRequestDTO requestDTO){
        AuthUserResponseDTO responseDTO = this.authServiceI.register(requestDTO);
        return  ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthUserResponseDTO> login(@Valid @RequestBody LoginRequestDTO dto) {
        return ResponseEntity.ok(authServiceI.login(dto));
    }
}

