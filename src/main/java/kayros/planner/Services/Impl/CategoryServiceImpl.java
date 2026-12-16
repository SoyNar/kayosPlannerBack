package kayros.planner.Services.Impl;

import kayros.planner.DTOS.Request.CategoryRequestDTO;
import kayros.planner.DTOS.Response.CategoryResponseDTO;
import kayros.planner.Exceptions.Customs.ConflictCategoryNameException;
import kayros.planner.Exceptions.Customs.EntityNotFoundException;
import kayros.planner.Mappers.CategoryMapper;
import kayros.planner.Models.Category;
import kayros.planner.Models.User;
import kayros.planner.Repositories.CategoryRepository;
import kayros.planner.Repositories.UserRepository;
import kayros.planner.Services.contracts.CategoryServiceI;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryServiceI {

    private  final CategoryRepository categoryRepo;
    private  final CategoryMapper mapper;
    private  final UserRepository userRepo;


    public  CategoryServiceImpl(CategoryRepository categoryRepo,
                                CategoryMapper mapper, UserRepository userRepo){
        this.categoryRepo = categoryRepo;
        this.mapper = mapper;
        this.userRepo = userRepo;
    }



    @Override
    public List<CategoryResponseDTO> allByUserId(Long userId) {

        User user = this.userRepo.findById(userId).orElseThrow(() -> new EntityNotFoundException("USuario no encontrado"));
        List<Category> categories = this.categoryRepo.findByUserId(user.getId());
        return  mapper.toDTOList(categories);

    }

    @Override
    public CategoryResponseDTO create(Long userId,CategoryRequestDTO requestDTO)
    {
        if (categoryRepo.existsByUserIdAndNameIgnoreCase(userId, requestDTO.name())) {
            throw new ConflictCategoryNameException("Ya existe una categoría con ese nombre");
        }

        User user = this.userRepo.findById(userId).orElseThrow(()-> new EntityNotFoundException("Usuairo no valido"));

          Category  category = new Category();
          category.setName(requestDTO.name());
          category.setColor(requestDTO.color());
          category.setUser(user);
          this.categoryRepo.save(category);
        return mapper.toDTO(category);
    }
}
