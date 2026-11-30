package kayros.planner.Security;

import kayros.planner.DTOS.Response.AuthUser;
import kayros.planner.Models.User;

import java.util.Optional;

public interface JwtServiceI {
    String generateToken(User user);
    Optional<AuthUser> validate(String token);
}
