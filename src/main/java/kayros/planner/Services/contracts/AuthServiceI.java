package kayros.planner.Services.contracts;

import kayros.planner.DTOS.Request.LoginRequestDTO;
import kayros.planner.DTOS.Request.RegisterRequestDTO;
import kayros.planner.DTOS.Response.AuthUserResponseDTO;

public interface AuthServiceI {
  public AuthUserResponseDTO login(LoginRequestDTO requestDTO);

  AuthUserResponseDTO register(RegisterRequestDTO requestDTO);
}
