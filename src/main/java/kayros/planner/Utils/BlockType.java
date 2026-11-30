package kayros.planner.Utils;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import org.springframework.cglib.core.Block;

public enum BlockType {

    WORK("trabajo"),
    CLASS("clases"),
    STUDY("Estudio"),
    PERSONAL("personal");

    private final String label;


    BlockType (String label){
        this.label = label;
    }

    @JsonValue
    public String getValue(){
        return  label;
    }

    @JsonCreator
    public static BlockType fromValue(String value){
        for (BlockType type : values()){
            if(type.label.equalsIgnoreCase(value) || type.name().equalsIgnoreCase(value)){
                return  type;
            }
        }
        throw new IllegalArgumentException("Tipo de bloque no valido" + value);
    }
}
