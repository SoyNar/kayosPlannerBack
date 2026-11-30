package kayros.planner.Utils;

import kayros.planner.Models.Task;

public enum TaskStatus {

    PENDING("Pendiente"),
    IN_PROGRESS("En progreso"),
    DONE("Completada");


    private final String label;

    TaskStatus(String label){
        this.label = label;

    }

    public static TaskStatus fromValue(String value){
        for (TaskStatus status : values()){
            if(status.label.equalsIgnoreCase(value) || status.name().equalsIgnoreCase(value)){
                return  status;
            }
        }
         throw new IllegalArgumentException("Estado de tarea no valido " + value);
    }
}
