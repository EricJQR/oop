/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.rolldices;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author acer
 */
public class RollDices {
    
    
    //Funcion
    
    public static int rollDices(){
        Random random=new Random();
        return random.nextInt(6)+1;
        
    }

    public static void main(String[] args) {
        Scanner data=new Scanner(System.in);
        
        int lives=5, dice1,dice2;
        int launch=0, total_pares=0, total_impares=0, total_iguales=0, iguales_consecutivas=0;
        String player_name, key;
        
        System.out.println("---Welcome to roll dices---");
        System.out.println("Your player name: ");
        player_name=data.nextLine();
        System.out.println("\nPress any key to start the game");
        key=data.nextLine();
       
        
        System.out.println("Player name: " + player_name);
        System.out.println("Player lives: " + lives);
        
        while(lives >0){
            launch ++;
            dice1=rollDices();
            dice2=rollDices();
            int sum=dice1 + dice2;
            System.out.println("\n L" + launch);
            System.out.println("Dice 1: " + dice1);
            System.out.println("Dice 2: " + dice2);
            System.out.println("Lives: " + lives);
            
            if (sum%2==0){
                total_pares++;
            }else {
                total_impares++;
                lives--;
                System.out.println("Your lost one life");           
            }
            
            if (dice1==6 && dice2==6){
                lives++;
                System.out.println("You have an extra live!");
            }
            
            if (dice1==dice2){
                total_iguales++;
                iguales_consecutivas++;
            }else {
                iguales_consecutivas=0;
            }
            if (iguales_consecutivas==3){
                System.out.println("You win the game");
                break;
            }
            
        }
        if (lives==0){
            System.out.println("Game over");
        }
        System.out.println("---REPORT---");
        System.out.println("Player: " + player_name);
        System.out.println("Total launches: " + launch);
        System.out.println("Total even sums: " + total_pares);
        System.out.println("Total odd sums: " + total_impares);
        System.out.println("Total equal: " + total_iguales);
        

    }
}
