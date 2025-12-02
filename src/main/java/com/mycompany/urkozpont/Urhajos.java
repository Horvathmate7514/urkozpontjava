package com.mycompany.urkozpont;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Mate
 */
public class Urhajos {
    private String urhajosNev;
    private String foglalkozas;
    
    
    public Urhajos(String urhajosNev, String foglalkozas){
        this.urhajosNev = urhajosNev;
        this.foglalkozas = foglalkozas;
    }
    
    
    public void createUrhajos(){
      System.out.println("Urhajos letrehozva:" + urhajosNev + foglalkozas);

    }
    
    public String getUrhajos(){
        return "Nev "+urhajosNev + " Foglalkozas " + foglalkozas;
    }
}
