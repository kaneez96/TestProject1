package fan;

public enum FanSpeed {
    LOW, MEDIUM, HIGH;

    public FanSpeed increase(){
        return  switch(this){
            case LOW-> MEDIUM;
            case MEDIUM-> HIGH;
            default -> HIGH;

        };
    }
    public FanSpeed decrease(){
        return switch(this){
            case HIGH->MEDIUM;
            case MEDIUM->LOW;
            default -> LOW;

        };
    }


}
