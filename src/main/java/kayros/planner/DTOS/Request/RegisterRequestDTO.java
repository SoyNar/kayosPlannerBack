package kayros.planner.DTOS.Request;

public record RegisterRequestDTO(
        String name,
        String lastname,
        String password,
        String email
) {
}
