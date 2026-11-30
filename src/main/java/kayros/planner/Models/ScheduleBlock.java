package kayros.planner.Models;

import jakarta.persistence.*;
import kayros.planner.Utils.CategoryColor;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Table(name = "schedule_block")
@Entity
@NoArgsConstructor
public class ScheduleBlock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private  Long id;

    @Column(nullable = false)
    private  String title;

    @Column(nullable = false)
    private Integer startHour;

    @Column(nullable = false)
    private  Integer endHour;


    private LocalDate blockDate;

    private  String note;

    private  Integer weekday;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "space_id")
    private Space space;

    // El color del bloque sale de su categoría
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id")
    private Category category;

}
