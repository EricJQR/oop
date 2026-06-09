/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cars_project;

import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDateTime;

/**
 *
 * @author acer
 */
public class Cars_project {
    
    
    public static void mainMenu(){
        System.out.println(":::MAIN MENU:::\n"
                + "[1]. Users \n"
                + "[2]. Cities \n"
                + "[3]. Brands \n"
                + "[4]. Vehicles \n"
                + "[5]. Exit \n"
                + ":::Press an option: ");
    }
    
    public static void usersMainMenu(){
        System.out.println(":::USERS MENU:::\n"
                + "[1]. Create/register user \n"
                + "[2]. List users \n"
                + "[3]. Search user \n"
                + "[4]. Update user \n"
                + "[5]. Deleate user \n"
                + "[6]. Back to main menu \n" 
                + ":::Press an option: ");
    }
    
    public static void citiesMainMenu(){
        System.out.println(":::CITY MENU:::\n"
                + "[1]. Create/register city \n"
                + "[2]. List cities \n"
                + "[3]. Search city \n"
                + "[4]. Update city \n"
                + "[5]. Deleate city \n"
                + "[6]. Back to main menu \n" 
                + ":::Press an option: ");
    }
    
    public static void brandsMainMenu(){
        System.out.println(":::BRANDS MENU:::\n"
                + "[1]. Create/register brand \n"
                + "[2]. List brands \n"
                + "[3]. Search brand \n"
                + "[4]. Update brand \n"
                + "[5]. Deleate brand \n"
                + "[6]. Back to main menu \n" 
                + ":::Press an option: ");
    }
    
    public static void vehiclesMainMenu(){
        System.out.println(":::VEHICLE MENU:::\n"
                + "[1]. Create/register vehicle \n"
                + "[2]. List vehicles \n"
                + "[3]. Search vehicle \n"
                + "[4]. Update vehicle \n"
                + "[5]. Deleate vehicle \n"
                + "[6]. Back to main menu \n" 
                + ":::Press an option: ");
    }

    public static void main(String[] args) {
        Scanner data=new Scanner(System.in);
        ArrayList<Vehicles>vehicles=new ArrayList<>();
        int nextId=1;
        int opt;
        boolean menu_status=true,
                users_menu_status=true;
    
        int i=1;
        while (menu_status){
            mainMenu();
            opt=data.nextInt();
            data.nextLine();
            
            switch (opt){
                case 1:
                    while (users_menu_status){
                        usersMainMenu();
                        opt=data.nextInt();
                        data.nextLine();
                        switch (opt){
                            case 1:
                                System.out.println(":::CREATE USER");
                                break;
                            case 2:
                                break;
                            case 3:
                                break;
                            case 4:
                                break;
                            case 5:
                                break;
                            case 6:
                                users_menu_status=false;
                                break;
                            default:
                                System.out.println("Invalid option. Try again!!!");
                                break;
                                
                        }
                    
                    }
                    break;
                    
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    boolean vehicles_menu_status=true;
                    
                    while (vehicles_menu_status){
                        vehiclesMainMenu();
                        opt=data.nextInt();
                        data.nextLine();
                        switch(opt){
                            case 1:
                                System.out.println(":::REGISTER VEHICLE:::");
                                System.out.println("VIN:");
                                String vin=data.nextLine();
                                
                                System.out.println("Plate number: ");
                                String plate_number=data.nextLine();
                                
                                boolean exists=false;
                                
                                for (int j=0; j<vehicles.size(); j++){
                                    if(vehicles.get(j).getVin().equals(vin)
                                            || vehicles.get(j).getPlateNumber().equals(plate_number)){
                                        exists=true;
                                        break;
                                    }
                                }
                                
                                if (exists){
                                    System.out.println("Vin or plate already exists");
                                }else{
                                    System.out.println("Model: ");
                                    String model=data.nextLine();
                                    
                                    System.out.println("Year: ");
                                    int year=data.nextInt();
                                    data.nextLine();
                                    
                                    System.out.println("Color: ");
                                    String color=data.nextLine();
                                    
                                    System.out.println("Mileage: ");
                                    int mileage=data.nextInt();
                                    data.nextLine();
                                    
                                    System.out.println("Status: ");
                                    String status=data.nextLine();
                                    
                                    LocalDateTime now=LocalDateTime.now();
                                    Vehicles vehicle= new Vehicles(
                                            nextId,
                                            vin,
                                            plate_number,
                                            model,
                                            year,
                                            color,
                                            mileage,
                                            status,
                                            now,
                                            now
                                    );
                                    vehicles.add(vehicle);
                                    System.out.println("Vehicle registered");
                                    System.out.println("Assigned ID: " + nextId);
                                    nextId++;
                                
                                break;    
                                }
                            case 2:
                                
                                for (int j=0; j<vehicles.size(); j++){
                                    Vehicles v=vehicles.get(j);
                                    System.out.println(
                                            v.getId()+"|"
                                           +v.getPlateNumber()+ "|"
                                           +v.getModel()+ "|"
                                           +v.getColor() + "|"
                                           +v.getCreatedAt()+"|"
                                           +v.getUpdateAt()
                                );    
                            }        
                            break;
                            
                            case 3:
                                System.out.println("Vehicle ID: ");
                                int searchId=data.nextInt();
                                
                                for(int j=0; j<vehicles.size(); j++){
                                    Vehicles v=vehicles.get(j);
                                    if (v.getId()==searchId){
                                        
                                        System.out.println(
                                            v.getId()+"|"
                                           +v.getPlateNumber()+ "|"
                                           +v.getModel()
                                        );
                                           
                                    }
                                }
                                
                                break;
                            
                            case 4:
                                System.out.println("Vehicle ID: ");
                                int updateId=data.nextInt();
                                data.nextLine();
                                
                                for (int j=0; j<vehicles.size(); j++){
                                    Vehicles v=vehicles.get(j);
                                    if (v.getId()==updateId){
                                        System.out.println("New model: ");
                                        v.setModel(data.nextLine());
                                        
                                        System.out.println("New color: ");
                                        v.setColor(data.nextLine());
                                        
                                        v.setUpdateAt(LocalDateTime.now());
                                        System.out.println("Vehicle updated");
                                    }
                                }
                                break;
                            
                            case 5: 
                                System.out.println("Vehicle ID: ");
                                int deleteId=data.nextInt();
                                
                                for (int j=0; j<vehicles.size(); j++){
                                    if (vehicles.get(j).getId()==deleteId){
                                        vehicles.remove(j);
                                        System.out.println("Vehicle deleted");
                                        break;
                                    }
                                }
                            
                            case 6:
                                vehicles_menu_status=false;
                                break;
                            
                            default: 
                                System.out.println("Invalid option, try again");
                        }
                    }
                            break;
                case 5:
                    System.out.println("Bye, bye");
                    menu_status=false;
                    break;
                default:
                    System.out.println("Invalid option. Try again!!!");
            }
        }
    }
}
