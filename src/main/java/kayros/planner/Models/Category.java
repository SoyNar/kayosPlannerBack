package kayros.planner.Models;

import jakarta.persistence.*;
import kayros.planner.Utils.CategoryColor;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "categories",uniqueConstraints = @UniqueConstraint(columnNames = {"user_id","name"}))
@Getter
@Setter
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private  Long id;

    //trabajo unviersidad
    @Column(nullable = false,unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CategoryColor category = CategoryColor.PURPLE;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    private  User user;
}
