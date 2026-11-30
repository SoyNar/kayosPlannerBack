package kayros.planner.RelationalResolvers;

import kayros.planner.Exceptions.Customs.EntityNotFoundException;
import kayros.planner.Models.Task;
import kayros.planner.Repositories.CategoryRepository;
import kayros.planner.Repositories.SpaceRepository;
import kayros.planner.Repositories.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class TaskRelationResolver {


    private  final SpaceRepository spaceRepo;
    private  final CategoryRepository categoryRepo;
    private  final UserRepository userRepo;


    public TaskRelationResolver(SpaceRepository spaceRepo, CategoryRepository categoryRepo, UserRepository userRepo){
        this.spaceRepo = spaceRepo;
        this.categoryRepo = categoryRepo;
        this.userRepo = userRepo;
    }

    public  void toAssignTo(Task task, Long spaceId, Long categoryId,Long userId){
        task.setSpace(spaceRepo.findById(spaceId).orElseThrow(()->  new EntityNotFoundException("Espacio no existe")));

        if(categoryId != null){
            task.setCategory(categoryRepo.findById(categoryId).orElseThrow(()-> new EntityNotFoundException("Categoria no encontrada")));
        }
        if(userId != null){
            task.setUser(userRepo.findById(userId).orElseThrow(()-> new EntityNotFoundException("Usuario no encontrado")));

        }
    }
}
