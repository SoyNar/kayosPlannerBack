package kayros.planner.Services.Impl;

import kayros.planner.DTOS.Request.LoginRequestDTO;
import kayros.planner.DTOS.Request.RegisterRequestDTO;
import kayros.planner.DTOS.Response.AuthUserResponseDTO;
import kayros.planner.Exceptions.Customs.AlreadyEmailExistException;
import kayros.planner.Exceptions.Customs.EntityNotFoundException;
import kayros.planner.Mappers.UserMapper;
import kayros.planner.Models.User;
import kayros.planner.Repositories.UserRepository;
import kayros.planner.Security.JwtServiceI;
import kayros.planner.Services.contracts.AuthServiceI;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthServiceI {

    private final UserRepository userRepo;
    private  final JwtServiceI jwtServiceI;
    private  final UserMapper mapper;
    private  final PasswordEncoder passwordEncoder;
    private  final AuthenticationManager authenticationManager;

    public  AuthServiceImpl(UserRepository userRepo, JwtServiceI jwtServiceI, UserMapper mapper,
                            PasswordEncoder passwordEncoder,AuthenticationManager authenticationManager){
        this.jwtServiceI = jwtServiceI;
        this.userRepo = userRepo;
        this.mapper = mapper;
        this.passwordEncoder =passwordEncoder;
        this.authenticationManager = authenticationManager;
    }


    @Override
    public AuthUserResponseDTO login(LoginRequestDTO requestDTO) {
        String email = requestDTO.email().trim().toLowerCase();

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, requestDTO.password()));

        User user = userRepo.findUserByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado"));

        String token = jwtServiceI.generateToken(user);

        return new AuthUserResponseDTO(token, mapper.toDTO(user));
    }

    @Override
    public AuthUserResponseDTO register(RegisterRequestDTO requestDTO)
    {
        String email = requestDTO.email().trim().toLowerCase();
        if(userRepo.existsByEmail(email)){
            throw new AlreadyEmailExistException("El email ya esta registrado");
        }
        User user = mapper.toEntity(requestDTO);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(requestDTO.password()));
        User saved = userRepo.save(user);
        String token = jwtServiceI.generateToken(saved);

        return new AuthUserResponseDTO(token,mapper.toDTO(saved));
    }
}
