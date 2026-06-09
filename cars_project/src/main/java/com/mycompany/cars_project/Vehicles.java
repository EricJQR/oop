/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cars_project;

import java.time.LocalDateTime;

/**
 *
 * @author acer
 */
public class Vehicles {
    private int id;
    private String vin;
    private String plate_number;
    private String model;
    private int year;
    private String color;
    private int mileage;
    private String status;
    private LocalDateTime create_at;
    private LocalDateTime update_at;
    
    public Vehicles(int id, String vin, String plate_number,
            String model, int year, String color, int mileage,
            String status, LocalDateTime create_at, LocalDateTime update_at){
        
        this.id=id;
        this.vin=vin;
        this.plate_number=plate_number;
        this.model=model;
        this.year=year;
        this.color=color;
        this.mileage=mileage;
        this.status=status;
        this.create_at=create_at;
        this.update_at=update_at;
    }
    public int getId(){
        return id;
    }
    
    public String getVin(){
        return vin;
    }
    
    public void setVin(String vin){
        this.vin=vin;
    }
    
    public String getPlateNumber (){
        return plate_number;
    }
    
    public void setPlateNumber (String plate_number){
        this.plate_number=plate_number;
    }
    
    public String getModel(){
        return model;
    }
    
    public void setModel (String model){
        this.model=model;
    }
    
    public int getYear(){
        return year;
    }
    
    public void setYear(int year){
        this.year=year;
    }
    
    public String getColor(){
        return color;
    }
    
    public void setColor(String color){
        this.color=color;
    }
    
    public int getMileage(){
        return mileage;
    }
    
    public void setMileage(int mileage){
        this.mileage=mileage;
    }
    
    public String getStatus(){
        return status;
    }
    
    public void setStatus(String status){
        this.status=status;
    }
    
    public LocalDateTime getCreatedAt(){
        return create_at;
    }
    
    public LocalDateTime getUpdateAt(){
        return update_at;
    }
    
    public void setUpdateAt(LocalDateTime updateAt){
        this.update_at=updateAt;
    }
    
}