package kayros.planner.Controllers;

import kayros.planner.DTOS.Request.CategoryRequestDTO;
import kayros.planner.DTOS.Response.AuthUser;
import kayros.planner.DTOS.Response.CategoryResponseDTO;
import kayros.planner.Services.Impl.CategoryServiceImpl;
import kayros.planner.Services.contracts.CategoryServiceI;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private  final CategoryServiceI categoryService;

    public CategoryController(CategoryServiceI categoryService){
        this.categoryService = categoryService;
    }

    @GetMapping
    public ResponseEntity<List<CategoryResponseDTO>> getAllBYUserId(@AuthenticationPrincipal AuthUser user){
        List<CategoryResponseDTO> responseDTOS = this.categoryService.allByUserId(user.id());
        return  ResponseEntity.status(HttpStatus.OK).body(responseDTOS);
    }

    @PostMapping
    public ResponseEntity<CategoryResponseDTO> create( @AuthenticationPrincipal AuthUser user, @RequestBody CategoryRequestDTO requestDTO){
        CategoryResponseDTO responseDTO = this.categoryService.create(user.id(),requestDTO);
        return  ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
}
