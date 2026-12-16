package kayros.planner.Config;

import kayros.planner.Models.Category;
import kayros.planner.Models.Space;
import kayros.planner.Models.Task;
import kayros.planner.Models.User;
import kayros.planner.Repositories.CategoryRepository;
import kayros.planner.Repositories.SpaceRepository;
import kayros.planner.Repositories.TaskRepository;
import kayros.planner.Repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

public class DataInitializer {

    @Bean
    CommandLineRunner seedData(UserRepository userRepo,
                               SpaceRepository spaceRepo,
                               TaskRepository taskRepo,
                               CategoryRepository categoryRepo,
                               PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepo.count() > 0) {
                return;
            }

            User user = new User();
            user.setName("Demo");
            user.setEmail("demo@kayros.com");
            user.setPassword(passwordEncoder.encode("demo1234"));
            user = userRepo.save(user);

            Space space = new Space();
            space.setName("Personal");
            space.setUser(user);
            space = spaceRepo.save(space);

            Category category = new Category();
            category.setName("Estudio");
            category = categoryRepo.save(category);

            List<String> nombres = List.of(
                    "Leer capítulo 3",
                    "Entregar taller",
                    "Repasar Spring"
            );

            for (String nombre : nombres) {
                Task task = new Task();
                task.setName(nombre);
                task.setSpace(space);
                task.setCategory(category);
                task.setUser(user);
                taskRepo.save(task);
            }
        };
    }
}
