
package com.mycompany.carshowroom;

public class ElectricCar extends Car{
    private double batteryCapacity;
    private int range;
    private double chargingSpeed;
    private int batteryLifetime;

    public ElectricCar() {
        super();//car()
        this.batteryCapacity = 50;
        this.range = 100;
        this.chargingSpeed = 100;
        this.batteryLifetime = 1000;
    }
    
    

    public ElectricCar(String model, String make, double price, String type, int horsePower,String color,double batteryCapacity, int range, double chargingSpeed, int batteryLifetime) {
        super(model, make, price, type, horsePower,color);
        setBatteryCapacity(batteryCapacity);
        setRange(range);
        setChargingSpeed(chargingSpeed);
        setBatteryLifetime(batteryLifetime);
        
    }

    public ElectricCar(String model, String make, double price, Engine engine, String color,double batteryCapacity, int range, double chargingSpeed, int batteryLifetime){
        super(model, make, price, engine, color);
        setBatteryCapacity(batteryCapacity);
        setRange(range);
        setChargingSpeed(chargingSpeed);
        setBatteryLifetime(batteryLifetime);

    }


    public double getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(double batteryCapacity) {
        if(batteryCapacity > 20 && batteryCapacity <= 200){
            this.batteryCapacity = batteryCapacity;}
        else
        {
            System.out.println("Battery capacity must be between 20 and 200 kWh");
            this.batteryCapacity = 50;
        }
            
    }

    public int getRange() {
        return range;
    }

    public void setRange(int range) {
        if (range > 100 && range <= 800) {
            this.range = range;}
        else
            this.range = 100;
    
    }

    public double getChargingSpeed() {
        return chargingSpeed;
    }

    public void setChargingSpeed(double chargingSpeed) {
        if (chargingSpeed > 0 && chargingSpeed <= 350)
            this.chargingSpeed = chargingSpeed;
        else
            this.chargingSpeed = 100;
            
    }

    public int getBatteryLifetime() {
        return batteryLifetime;
    }

    public void setBatteryLifetime(int chargingCycles) {
        if (chargingCycles > 0 && chargingCycles <= 5000) {
            this.batteryLifetime = chargingCycles;}
        else
            this.batteryLifetime = 1000;
    }
    
    public static void printTapleHeder()
    {
        System.out.printf("%-20s%-15s%-15s%-25s%-25s%-10s%-25s%-15s%-20s%-15s%n","Model","Make","Price","Engine type","Engine Horse Power","Color","Battery Capacity","Range","Charging Speed","Battery Life Time");
    }
    
    @Override
    public void printCarAsRow()
    {
        System.out.printf("%-20s%-15s%-15.2f%-25s%-25d%-10s%-25.2f%-15d%-20.2f%-15d%n",getModel(),getMake(),getPrice(),getEngine().getType(),getEngine().getHorsePower(),getColor(),batteryCapacity,range,chargingSpeed,batteryLifetime);
    }

    @Override
    public String toString() {
        return  super.toString()+
                "\nBatteryCapacity : " + batteryCapacity 
                +"\nRange: " + range 
                +"\nCharging Speed: " + chargingSpeed 
                +"\nBattery Life time=" + batteryLifetime;
    }
    
    
    
}
