package kayros.planner.Utils;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum TaskPriority {

    LOW("Prioridad Baja"),
    NORMAL("Prioridad normal"),
    HIGTH("Prioridad alta");

    private final  String label;

     TaskPriority(String label){
        this.label = label;
    }

    @JsonCreator
    public  static  TaskPriority fromValue(String value){
         for (TaskPriority priority : values()){
             if(priority.label.equalsIgnoreCase(value) || priority.name().equalsIgnoreCase(value)){
                 return priority;

             }

         }

         throw new IllegalArgumentException("Prioridad no valida" + value);
    }
}
