package kayros.planner.Mappers;

import kayros.planner.DTOS.Request.RegisterRequestDTO;
import kayros.planner.DTOS.Response.UserResponse;
import kayros.planner.Models.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id",ignore = true)
    @Mapping(target = "password",ignore = true)
    @Mapping(target = "role",ignore = true)
    User toEntity(RegisterRequestDTO requestDTO);

    UserResponse toDTO(User user);

}
