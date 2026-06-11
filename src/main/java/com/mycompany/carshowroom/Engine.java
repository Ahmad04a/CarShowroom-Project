
package com.mycompany.carshowroom;
public class Engine {
    private String type;
    private int horsePower;

    public Engine() {
        this.type = "diesel";
        this.horsePower = 1000;
    }

    public Engine(String type, int horsePower) {
        setType(type);
        setHorsePower(horsePower);
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        if (isValidType(type))
            this.type = type;
        else
            this.type = "diesel";  
    }
    public int getHorsePower() {
        return horsePower;
    }

    public void setHorsePower(int horsePower) {
        if (horsePower > 0 && horsePower <= 2000)
            this.horsePower = horsePower;
        else
            this.horsePower = 1000;
    }
    
    
    private boolean isValidType(String type) {
        return type != null && !type.isEmpty() && (
                type.equalsIgnoreCase("Diesel") ||
                type.equalsIgnoreCase("Hybrid") ||
                type.equalsIgnoreCase("Petrol") ||
                type.equalsIgnoreCase("Electric")
        );
    }

    @Override
    public String toString() {
        return "Type: " + type 
                +"\nHorsePower=" + horsePower;
    }
    
    
    
    
}
