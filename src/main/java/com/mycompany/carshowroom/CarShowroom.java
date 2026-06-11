
package com.mycompany.carshowroom;

import java.util.Scanner;
public class CarShowroom {
    static Scanner input = new Scanner (System.in);

    public static void main(String[] args) {
        Store st = new Store();
        String choice;
        String choose;
        do
        {
            drawMenu();
            choice = input.next().toUpperCase();
            switch(choice)
            {
                case "C1":
                    st.setName();
                    break;
                case "C2":
                    st.setLocation();
                    break;
                case "C3":
                    st.setNumber();
                    break;
                case "A":
                    System.out.println("What do you want to do: ");
                    System.out.println("A1- Add a Normal Car: ");
                    System.out.println("A2- Add an Electric Car: ");
                    System.out.println("E- To exit the menu: ");
                    System.out.println("Enter Your choice: ");
                    choose = input.next().toUpperCase();
                    switch(choose)
                    {
                        case "A1": 
                            st.addCar();
                            break;
                        case "A2":
                            st.addElectricCar();
                            break;
                        default:
                            System.out.println("-----------------------------------");
                            System.out.println("|           Exiting !!            |");
                            System.out.println("-----------------------------------");
                            break;
                    }
                    break;
                case "D":
                    System.out.println("What do you want to do: ");
                    System.out.println("D1- Delete a Normal Car: ");
                    System.out.println("D2- Delete an Electric Car: ");
                    System.out.println("Enter Your choice: ");
                    choose = input.next().toUpperCase();
                    switch(choose)
                    {
                        case "D1":
                            st.deleteCar();
                            break;
                        case "D2":
                            st.deleteElecCar();
                            break;
                        default:
                            System.out.println("Invalid Choice!!");
                            break;
                    }
                    break;
                case "U":
                    System.out.println("What do you want to do: ");
                    System.out.println("U1- Delete a Normal Car: ");
                    System.out.println("U2- Delete an Electric Car: ");
                    System.out.println("Enter Your choice: ");
                    choose = input.next().toUpperCase();
                    switch(choose)
                    {
                        case "U1":
                            st.updateCar();
                            break;
                        case "U2":
                            st.updateElecCar();
                            break;
                        default:
                            System.out.println("Invalid Choice!!");
                            break;
                    }
                    break;
                case "S":
                    System.out.println("What do you want to do: ");
                    System.out.println("S1- Search a Normal Car: ");
                    System.out.println("S2- Search an Electric Car: ");
                    System.out.println("Enter Your choice: ");
                    choose = input.next().toUpperCase();
                    switch(choose)
                    {
                        case "S1":
                            searchMenu();
                            choose = input.next().toUpperCase();
                            switch(choose)
                            {
                            case "1":
                                st.searchCarByModel();
                                break;
                            case "2":
                                st.searchCarByMake();
                                break;
                            case "3":
                                st.searchCarByColor();
                                break;
                            case "4":
                                priceMenu();
                                choose = input.next().toUpperCase();
                                switch(choose)
                                {
                                    case "P1":
                                        st.searchCarByPrice0_5000();
                                        break;
                                    case "P2":
                                        st.searchCarByPrice5000_10000();
                                        break;
                                    case "P3":
                                        st.searchCarByPrice10000_20000();
                                        break;      
                                    default:
                                        System.out.println("Invalid Choice!!");
                                        break;
                                }    
                            default:
                                System.out.println("Invalid Choice!!");
                                break;
                            }
                            break;
                            
                        case "S2":
                            searchMenu();
                            choose = input.next().toUpperCase();
                            switch(choose)
                            {
                            case "1":
                                st.searchElecCarByModel();
                                break;
                            case "2":
                                st.searchElecCarByMake();
                                break;
                            case "3":
                                st.searchElecCarByColor();
                                break;
                            case "4":
                                priceMenu();
                                choose = input.next().toUpperCase();
                                switch(choose)
                                {
                                    case "P1":
                                        st.searchُElecCarByPrice0_5000();
                                        break;
                                    case "P2":
                                        st.searchُElecCarByPrice5000_10000();
                                        break;
                                    case "P3":
                                        st.searchُElecCarByPrice10000_20000();
                                        break;      
                                    default:
                                        System.out.println("Invalid Choice!!");
                                        break;
                                }
                                
                            default:
                                System.out.println("Invalid Choice!!");
                                break;
                            }
                        default:
                            System.out.println("Invalid Choice!!"); 
                            break;
                    }
                    break;
                case "P":
                    System.out.println("What do you want to do: ");
                    System.out.println("P1- print Store Info And Normal Cars: ");
                    System.out.println("P2- print Store Info And Electric Cars: ");
                    System.out.println("Enter Your choice: ");
                    choose = input.next().toUpperCase();
                    switch(choose)
                    {
                        case "P1":
                            st.printStoreInfo_And_Cars();
                            break;
                        case "P2":
                            st.printStoreInfo_And_ElecCars();
                            break;
                        default:
                            System.out.println("Invalid Choice!!");
                            break;
                    }
                    break;
                case "E":
                    System.out.println("------------------------------------");
                    System.out.println("|         Exit the System!         |");
                    System.out.println("------------------------------------");
                    break;
                default:
                    System.out.println("------------------------------------");
                    System.out.println("|          Invalid Choice          |");
                    System.out.println("------------------------------------");
                    break;  
            } 
        }while(!choice.equalsIgnoreCase("E"));
       
                
        
    }
    public static void drawMenu()
    {
        System.out.println("What do you want to do: ");
        System.out.println("C1- Change store Name");
        System.out.println("C2- Change store Location");
        System.out.println("C3- Change store Number");
        System.out.println("A- Add a new Car");
        System.out.println("D- Delete a Car");
        System.out.println("U- Update a Car");
        System.out.println("S- Search a Car");
        System.out.println("P- Print Store Informatoin and Cars");
        System.out.println("E- Exit the system: ");
        System.out.println("Enter your Choice: ");  
    }
    
    public static void searchMenu()
    {
        System.out.println("What do you want to do: ");
        System.out.println("1-Search by the Model:");
        System.out.println("2-Search by the Make:");
        System.out.println("3-Search by the Color:");
        System.out.println("4-Search by the Price:");
        System.out.println("Enter your Choice: ");  
    }
    
    public static void priceMenu()
    {
        System.out.println("What do you want to do: ");
        System.out.println("P1- Cars price 0-5000");
        System.out.println("P2- Cars price 5000-10000");
        System.out.println("P3- Cars price 10000-20000");
        System.out.println("Enter your Choice: ");  
    } 
}
