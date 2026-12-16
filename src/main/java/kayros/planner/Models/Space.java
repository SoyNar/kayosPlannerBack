package kayros.planner.Models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "spaces")
public class Space {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private  String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private  User user;

    @OneToMany(mappedBy = "space", cascade = CascadeType.ALL)
    private  List<Task> tasks = new ArrayList<>();

    @OneToMany(mappedBy =  "space",cascade = CascadeType.ALL)
    private List<ScheduleBlock> scheduleBlocks = new ArrayList<>();

    public  void addTask(Task task){
        tasks.add(task);
        task.setSpace(this);
    }

    public void  removeTask(Task task){
        tasks.remove(task);
        task.setSpace(null);
    }

    public  void  removeScheduleBlock(ScheduleBlock scheduleBlock)
    {
        scheduleBlocks.remove(scheduleBlock);
        scheduleBlock.setSpace(null);

    }

    public void addScheduleBlock(ScheduleBlock block) {
        scheduleBlocks.add(block);
        block.setSpace(this);
    }
}
