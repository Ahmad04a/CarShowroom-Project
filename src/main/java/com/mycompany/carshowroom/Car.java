package com.mycompany.carshowroom;

import java.util.Arrays;
import java.util.List;

public class Car {
    private String model;
    private String make;
    private double price;
    private Engine engine;
    private String color;
    
    private static final List<String> VALID_COLORS = Arrays.asList("black", "white", "green", "red", "yellow", "blue", "silver");
    
    

    public Car() {
        this.model = "No Model!";
        this.make = "Unknown";
        this.price = 2000;
        this.engine = new Engine();
        this.color = "Unknown";
    }

    public Car(String model, String make, double price, Engine engine,String color) {
        setModel(model);
        setMake(make);
        setPrice(price);
        setEngine(engine);
        setColor(color);
    }
    
    public Car(String model, String make, double price, String type, int horsePower,String color) {
        setModel(model);
        setMake(make);
        setPrice(price);
        setEngine(type, horsePower);
        setColor(color);
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if (model != null)
            this.model = model;
        else
            this.model = "No Model!";
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        if (make != null)
            this.make = make;
        else
            this.make = "Unknown";
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price > 0)
            this.price = price;
        else
            this.price = 2000;
    }

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }
    
    public void setEngine(String type,int horsePower) {
        this.engine = new Engine(type, horsePower);
    }
    
    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        if (color.toLowerCase() != null  && VALID_COLORS.contains(color.toLowerCase())) {
            this.color = color;
        } else {
            System.out.println("Invalid color! Defaulting to Unknown.");
            this.color = "Unknown";
        }
    }
    
    
    
    public static void printTapleHeder()
    {
        System.out.printf("%-20s%-15s%-15s%-25s%-25s%-10s%n","Model","Make","Price","Engine type","Engine Horse Power","Color");
    }
    
    public void printCarAsRow()
    {
        System.out.printf("%-20s%-15s%-15.2f%-25s%-25d%-10s%n",model,make,price,engine.getType(),engine.getHorsePower(),color);
    }

    @Override
    public String toString() {
        return "Model: " + model 
                +"\nMake: " + make 
                +"\nPrice: " + price 
                +"\nEngine: " + engine.toString()
                +"\nColor: " + color;
    }
}