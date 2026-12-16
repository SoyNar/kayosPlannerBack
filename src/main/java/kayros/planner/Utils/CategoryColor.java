    package kayros.planner.Utils;

    import com.fasterxml.jackson.annotation.JsonCreator;
    import com.fasterxml.jackson.annotation.JsonValue;

    public enum CategoryColor {

        PURPLE("purple"),
        BLUE("blue"),
        LIME("lime"),
        CORAL("coral"),
        GRAY("gray");


        private final String key;

        CategoryColor(String key){
            this.key  = key;
        }

        @JsonValue
        public String getKey(){
            return  key;
        }

        @JsonCreator
        public static CategoryColor fromValue(String value){
            for (CategoryColor color: values()){
                if(color.key.equalsIgnoreCase(value) || color.name().equalsIgnoreCase(value)){
                    return  color;
                }
            }

            throw new IllegalArgumentException("color no valido" + value);
        }
    }
