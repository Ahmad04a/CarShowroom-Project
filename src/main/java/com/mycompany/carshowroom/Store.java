
package com.mycompany.carshowroom;

import java.util.ArrayList;
import java.util.Scanner;

public class Store {
    Scanner input = new Scanner (System.in);
    private String name;
    private String location; 
    private int number; 
    private ArrayList<Car> Cars;
    private ArrayList<Car> ElecCars;

    public Store() {
        this.name = "No name";
        this.location = "Unknown";
        this.number = 0;
        this.Cars = new ArrayList<>();
        this.ElecCars = new ArrayList<>();
    }

    public Store(String name, String location,int number, ArrayList<Car> Cars,ArrayList<ElectricCar> ElecCars) {
        setName(name);
        setLocation(location);
        setNumber(number);
        this.Cars = new ArrayList<>();
        this.ElecCars = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null)
            this.name = name;
        else
            this.name = "No name";   
    }
    
    
    
    public void setName() {
        String name;
        System.out.println("Enter the Name of the Store: ");
        name = input.nextLine();
        if (name != null)
            this.name = name;
        else
            this.name = "No name";   
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        String arr[] = location.split(" ");
        if (arr.length >= 2)
            this.location = location;
        else
            this.location = "Unknown";
    }
    
    public void setLocation() {
        String location;
        System.out.println("Enter the location of The Store: ");
        location = input.nextLine();
        String arr[] = location.split(" ");
        if (arr.length >= 2)
            this.location = location;
        else
            this.location = "Unknown";
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        if (String.valueOf(number).length() >= 9) 
        {
            this.number = number;
        }   
        else 
        {
            System.out.println("Invalid number! It must have at least 10 digits.");
            this.number = 0;
        }
    }
    
    public void setNumber() {
        System.out.println("Enter The Number of the Store: ");
        String userInput = input.next();
        try {
            int number = Integer.parseInt(userInput);

            if (userInput.length() >= 10) {
                this.number = number;
                System.out.println("Store number saved successfully!");
            } else {
                System.out.println("Invalid number! It must have at least 10 digits.");
                this.number = 0;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a numeric value.");
            this.number = 0;
        }
    }
    
    public void addCar(Car c)
    {
        Cars.add(c);
    }
    
    public void addCar(String model, String make, double price, Engine engine,String color)
    {
        Cars.add(new Car(model, make, price, engine, color));
    }
    
    public void addCar(String model, String make, double price, String type, int horsePower,String color)
    {
        Cars.add(new Car(model, make, price, type, horsePower, color));
    }
    
    public void addCar()
    {
        Car c = new Car();
        System.out.println("Enter The Model of The Car: ");
        c.setModel(input.next());
        System.out.println("Enter the manufacturer's name: ");
        c.setMake(input.next());
        System.out.println("Enter The Price of The Car: ");
        c.setPrice(input.nextDouble());
        System.out.println("Enter The Type of The Car (Diesel,Hybrid,Petrol) :  ");
        String t = input.next();
        System.out.println("Enter the Car's horsepower(0->2000): ");
        int h = input.nextInt();
        c.setEngine(t, h);
        System.out.println("Enter The   of The Car: ");
        c.setColor(input.next());
        Cars.add(c);
    }
    
    
    public void addElectricCar(ElectricCar c)
    {
        ElecCars.add(c);
    }
    
    public void addElectricCar(String model, String make, double price, Engine engine,String color,double batteryCapacity, int range, double chargingSpeed, int batteryLifetime)
    {
        ElecCars.add(new ElectricCar(model, make, price, engine, color, batteryCapacity, range, chargingSpeed, batteryLifetime));
    }
    
    public void addElectricCar(String model, String make, double price, String type, int horsePower,String color,double batteryCapacity, int range, double chargingSpeed, int batteryLifetime)
    {
        ElecCars.add(new ElectricCar(model, make, price, type, horsePower, color, batteryCapacity, range, chargingSpeed, batteryLifetime));
    }
    
    public void addElectricCar()
    {
        ElectricCar c = new ElectricCar();
        System.out.println("Enter The Model of The Car: ");
        c.setModel(input.next());
        System.out.println("Enter the manufacturer's name: ");
        c.setMake(input.next());
        System.out.println("Enter The Price of The Car: ");
        c.setPrice(input.nextDouble());
        System.out.println("Enter The Type of The Car (Electric) :  ");
        String t = input.next();
        System.out.println("Enter the Car's horsepower(0->2000): ");
        int h = input.nextInt();
        c.setEngine(t, h);
        System.out.println("Enter The Color of The Car: ");
        c.setColor(input.next());
        System.out.println("Enter The Battery Capacity of The Car(20-200): ");
        c.setBatteryCapacity(input.nextDouble());
        System.out.println("Enter The Range of The Car(100->800): ");
        c.setRange(input.nextInt());
        System.out.println("Enter The  Charging Speed of The Car (0->350): ");
        c.setChargingSpeed(input.nextDouble());
        System.out.println("Enter The  Battery Life time of The Car(0->5000) ");
        c.setBatteryLifetime(input.nextInt());
        ElecCars.add(c);
    }
    
    public void deleteCar(String model)
    {
        for (int i = 0; i < Cars.size(); i++) {
            if (Cars.get(i).getModel().equalsIgnoreCase(model))
            {
                Cars.remove(i);
            }
            
        }
        
    }
    
    public void deleteCar()
    {
        String model;
        System.out.println("Enter the model of the car you want to delete: ");
        model = input.next();
        for (int i = 0; i < Cars.size(); i++) {
            if (Cars.get(i).getModel().equalsIgnoreCase(model))
            {
                Cars.remove(i);
            }
            
        }
        
    }
    
    public void deleteElecCar(String model)
    {
        for (int i = 0; i < ElecCars.size(); i++) {
            if (ElecCars.get(i).getModel().equalsIgnoreCase(model))
            {
                ElecCars.remove(i);
            }
            
        }
        
    }
    
    public void deleteElecCar()
    {
        String model;
        System.out.println("Enter the model of the Electric Car you want to delete: ");
        model = input.next();
        for (int i = 0; i < ElecCars.size(); i++) {
            if (ElecCars.get(i).getModel().equalsIgnoreCase(model))
            {
                ElecCars.remove(i);
            }
            
        }
        
    }
    
    public void updateCar()
    {
        boolean done = false;
        System.out.println("Enter the Model of Car to Update: ");
        String m = input.next();
        for (int i = 0; i < Cars.size(); i++) {
            if(Cars.get(i).getModel().equalsIgnoreCase(m))
            {
                Car.printTapleHeder();
                Cars.get(i).printCarAsRow();
                Car c = new Car();
                System.out.println("Enter The Model of The Car: ");
                c.setModel(input.next());
                System.out.println("Enter the manufacturer's name: ");
                c.setMake(input.next());
                System.out.println("Enter The Price of The Car: ");
                c.setPrice(input.nextDouble());
                System.out.println("Enter The Type of The Car (Diesel,Hybrid,Petrol) :  ");
                String t = input.next();
                System.out.println("Enter the Car's horsepower(0->2000): ");
                int h = input.nextInt();
                c.setEngine(t, h);
                System.out.println("Enter The Color of The Car: ");
                c.setColor(input.next());
                Cars.set(i, c);
                
                done = true;
                System.out.println("----------------------------------------");
                System.out.println("|              Car is updated          |");
                System.out.println("----------------------------------------");
            }
            
            
        }
        if(done == false)
        {
            System.out.println("----------------------------------------");
            System.out.println("|           No Car is updated          |");
            System.out.println("----------------------------------------");
        }
    }
    
    public void updateElecCar()
    {
        boolean done = false;
        System.out.println("Enter the Model of Car to Update: ");
        
        String m = input.next();
        for (int i = 0; i < Cars.size(); i++) {
            if(ElecCars.get(i).getModel().equalsIgnoreCase(m))
            {
                ElectricCar.printTapleHeder();
                ElecCars.get(i).printCarAsRow();
                ElectricCar c = new ElectricCar();
                System.out.println("Enter The Model of The Car: ");
                c.setModel(input.next());
                System.out.println("Enter the manufacturer's name: ");
                c.setMake(input.next());
                System.out.println("Enter The Price of The Car: ");
                c.setPrice(input.nextDouble());
                System.out.println("Enter The Type of The Car (Diesel,Hybrid,Petrol) :  ");
                String t = input.next();
                System.out.println("Enter the Car's horsepower(0->2000): ");
                int h = input.nextInt();
                c.setEngine(t, h);
                System.out.println("Enter The Color of The Car: ");
                c.setColor(input.next());
                System.out.println("Enter The Battery Capacity of The Car(20-200): ");
                c.setBatteryCapacity(input.nextDouble());
                System.out.println("Enter The Range of The Car(100->800): ");
                c.setRange(input.nextInt());
                System.out.println("Enter The  Charging Speed of The Car (0->350): ");
                c.setChargingSpeed(input.nextDouble());
                System.out.println("Enter The  Battery Life time of The Car(0->5000) ");
                c.setBatteryLifetime(input.nextInt());
                ElecCars.set(i, c);
                
                done = true;
                System.out.println("----------------------------------------");
                System.out.println("|             Car is updated           |");
                System.out.println("----------------------------------------");
            }
            
            
        }
        if(done == false)
        {
            System.out.println("----------------------------------------");
            System.out.println("|           No Car is updated          |");
            System.out.println("----------------------------------------");
        }
    }
    
    
    public void searchCarByModel()
    {
        boolean found = false;
        System.out.println("Enter the Model of Car to Search: ");
        String m = input.next();
        for (int i = 0; i < Cars.size(); i++) {
            if(Cars.get(i).getModel().equalsIgnoreCase(m))
            {
                Car.printTapleHeder();
                Cars.get(i).printCarAsRow();
                found = true;
            }
            
            
        }
        if(found == false)
        {
            System.out.println("----------------------------------------");
            System.out.println("|            No Car is found           |");
            System.out.println("----------------------------------------");
        }
    }
    
    public void searchCarByMake()
    {
        boolean found = false;
        System.out.println("Enter the Make of Car to Search: ");
        String m = input.next();
        for (int i = 0; i < Cars.size(); i++) {
            if(Cars.get(i).getMake().equalsIgnoreCase(m))
            {
                Car.printTapleHeder();
                Cars.get(i).printCarAsRow();
                found = true;
            }
            
            
        }
        if(found == false)
        {
            System.out.println("----------------------------------------");
            System.out.println("|            No Car is found           |");
            System.out.println("----------------------------------------");
        }
    }
    
    public void searchCarByColor()
    {
        boolean found = false;
        System.out.println("Enter the Color of Car to Search: ");
        String c = input.next();
        for (int i = 0; i < Cars.size(); i++) {
            if(Cars.get(i).getColor().equalsIgnoreCase(c))
            {
                Car.printTapleHeder();
                Cars.get(i).printCarAsRow();
                found = true;
            }
            
            
        }
        if(found == false)
        {
            System.out.println("----------------------------------------");
            System.out.println("|            No Car is found           |");
            System.out.println("----------------------------------------");
        }
    }
    
    public void searchCarByPrice0_5000()
    {
        boolean found = false;
        for (int i = 0; i < Cars.size(); i++) {
            if(Cars.get(i).getPrice()> 0 && Cars.get(i).getPrice() <= 5000)
            {
                Car.printTapleHeder();
                Cars.get(i).printCarAsRow();
                found = true;
            }
            
            
        }
        if(found == false)
        {
            System.out.println("----------------------------------------");
            System.out.println("|            No Car is found           |");
            System.out.println("----------------------------------------");
        }
    }
    
    public void searchCarByPrice5000_10000()
    {
        boolean found = false;
        for (int i = 0; i < Cars.size(); i++) {
            if(Cars.get(i).getPrice()> 5000 && Cars.get(i).getPrice() <= 10000)
            {
                Car.printTapleHeder();
                Cars.get(i).printCarAsRow();
                found = true;
            }
            
            
        }
        if(found == false)
        {
            System.out.println("----------------------------------------");
            System.out.println("|            No Car is found           |");
            System.out.println("----------------------------------------");
        }
    }
    
    public void searchCarByPrice10000_20000()
    {
        boolean found = false;
        for (int i = 0; i < Cars.size(); i++) {
            if(Cars.get(i).getPrice()> 10000 && Cars.get(i).getPrice() <= 20000)
            {
                Car.printTapleHeder();
                Cars.get(i).printCarAsRow();
                found = true;
            }
            
            
        }
        if(found == false)
        {
            System.out.println("----------------------------------------");
            System.out.println("|            No Car is found           |");
            System.out.println("----------------------------------------");
        }
    }
    
    public void searchElecCarByModel()
    {
        boolean found = false;
        System.out.println("Enter the Model of Car to Search: ");
        String m = input.next();
        for (int i = 0; i < ElecCars.size(); i++) {
            if(ElecCars.get(i).getModel().equalsIgnoreCase(m))
            {
                ElectricCar.printTapleHeder();
                ElecCars.get(i).printCarAsRow();
                found = true;
            }
            
            
        }
        if(found == false)
        {
            System.out.println("----------------------------------------");
            System.out.println("|            No Car is found           |");
            System.out.println("----------------------------------------");
        }
    }
    
    public void searchElecCarByMake()
    {
        boolean found = false;
        System.out.println("Enter the Make of Car to Search: ");
        String m = input.next();
        for (int i = 0; i < ElecCars.size(); i++) {
            if(ElecCars.get(i).getMake().equalsIgnoreCase(m))
            {
                ElectricCar.printTapleHeder();
                ElecCars.get(i).printCarAsRow();
                found = true;
            }
            
            
        }
        if(found == false)
        {
            System.out.println("----------------------------------------");
            System.out.println("|            No Car is found           |");
            System.out.println("----------------------------------------");
        }
    }
    
    public void searchElecCarByColor()
    {
        boolean found = false;
        System.out.println("Enter the Color of Car to Search: ");
        String c = input.next();
        for (int i = 0; i < ElecCars.size(); i++) {
            if(ElecCars.get(i).getColor().equalsIgnoreCase(c))
            {
                ElectricCar.printTapleHeder();
                ElecCars.get(i).printCarAsRow();
                found = true;
            }
            
            
        }
        if(found == false)
        {
            System.out.println("----------------------------------------");
            System.out.println("|            No Car is found           |");
            System.out.println("----------------------------------------");
        }
    }
    
    public void searchُElecCarByPrice0_5000()
    {
        boolean found = false;
        for (int i = 0; i < ElecCars.size(); i++) {
            if(ElecCars.get(i).getPrice()> 0 && ElecCars.get(i).getPrice() <= 5000)
            {
                ElectricCar.printTapleHeder();
                ElecCars.get(i).printCarAsRow();
                found = true;
            }
            
            
        }
        if(found == false)
        {
            System.out.println("----------------------------------------");
            System.out.println("|            No Car is found           |");
            System.out.println("----------------------------------------");
        }
    }
    
    public void searchُElecCarByPrice5000_10000()
    {
        boolean found = false;
        for (int i = 0; i < ElecCars.size(); i++) {
            if(ElecCars.get(i).getPrice()> 5000 && ElecCars.get(i).getPrice() <= 10000)
            {
                ElectricCar.printTapleHeder();
                ElecCars.get(i).printCarAsRow();
                found = true;
            }
            
            
        }
        if(found == false)
        {
            System.out.println("----------------------------------------");
            System.out.println("|            No Car is found           |");
            System.out.println("----------------------------------------");
        }
    }
    
    public void searchُElecCarByPrice10000_20000()
    {
        boolean found = false;
        for (int i = 0; i < ElecCars.size(); i++) {
            if(ElecCars.get(i).getPrice()> 10000 && ElecCars.get(i).getPrice() <= 20000)
            {
                ElectricCar.printTapleHeder();
                ElecCars.get(i).printCarAsRow();
                found = true;
            }
            
            
        }
        if(found == false)
        {
            System.out.println("----------------------------------------");
            System.out.println("|            No Car is found           |");
            System.out.println("----------------------------------------");
        }
    }
    
    public void printStoreInfo_And_Cars()
    {
        System.out.println("------------------------------------------");
        System.out.println("Store Name: "+name);
        System.out.println("Store Number: "+number);
        System.out.println("Store Location : "+location);
        System.out.println("-------------------------------------------------------------------------------------------------------------------------");
        Car.printTapleHeder();
        for (int i = 0; i < Cars.size(); i++) {
            Cars.get(i).printCarAsRow();
        }
        System.out.println("-------------------------------------------------------------------------------------------------------------------------");
        System.out.println("Number of Store Cars: "+Cars.size());
        System.out.println("------------------------------------------");  
    }
    
    public void printStoreInfo_And_ElecCars()
    {
        System.out.println("------------------------------------------");
        System.out.println("Store Name: "+name);
        System.out.println("Store Number: "+number);
        System.out.println("Store Location : "+location);
        System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        ElectricCar.printTapleHeder();
        for (int i = 0; i < ElecCars.size(); i++) {
            ElecCars.get(i).printCarAsRow();
        }
        System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("Number of Store Cars: "+ElecCars.size());
        System.out.println("------------------------------------------");  
    }

    
    
    
   
}
