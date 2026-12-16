package kayros.planner.RelationalResolvers;

import kayros.planner.DTOS.Request.ScheduleBlockRequestDTO;
import kayros.planner.Exceptions.Customs.EntityNotFoundException;
import kayros.planner.Models.Category;
import kayros.planner.Models.ScheduleBlock;
import kayros.planner.Models.Space;
import kayros.planner.Repositories.CategoryRepository;
import kayros.planner.Repositories.SpaceRepository;
import org.springframework.stereotype.Component;

@Component
public class ScheduleBlockRelationResolver {


    private  final SpaceRepository spaceRepo;
    private  final CategoryRepository categoryRepo;

    public ScheduleBlockRelationResolver(SpaceRepository spaceRepo, CategoryRepository categoryRepo){
        this.spaceRepo = spaceRepo;
        this.categoryRepo = categoryRepo;

    }

    public Space resolveSpace(Long spaceId,Long userId){
        return  spaceRepo.findByIdAndUserId(spaceId,userId).orElseThrow(() -> new EntityNotFoundException("spacio no existe"));
    }

    public Category resolveCategory(Long categoryId){
        return  categoryRepo.findById(categoryId).orElseThrow(() -> new EntityNotFoundException("Categorua no encontrada"));

    }

    public void attach(ScheduleBlock block, ScheduleBlockRequestDTO req,Long userId){
        Space space = resolveSpace(req.spaceId(),userId);
        Category category = resolveCategory(req.categoryId());

        block.setCategory(category);
        space.addScheduleBlock(block);
    }
}
