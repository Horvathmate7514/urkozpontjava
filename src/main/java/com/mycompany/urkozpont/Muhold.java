package com.mycompany.urkozpont;

import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Mate
 */
public class Muhold extends Rakomany{

    
    public Muhold(String nev, double tomeg){
        super(nev, tomeg);
        
    }
    
    
       public void createMuhold(){
      System.out.println("Muhold letrehozva------:  " + nev + tomeg);

    }
    
  
    
}
