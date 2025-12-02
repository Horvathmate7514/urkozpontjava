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
public class Urkapszula extends Rakomany {
        private String urkapszulaNev;
        private int maxUrhajos = 4;
        private double sajatTomeg;
        private double rakomanyTomeg;

        public ArrayList<Rakomany> rakomanyok = new ArrayList<>();


        
        public Urkapszula(String nev, double tomeg, String urkapszulaNev, double sajatTomeg, double rakomanyTomeg){
            super(nev, tomeg);
            this.urkapszulaNev = urkapszulaNev;
            this.sajatTomeg = sajatTomeg;
            this.rakomanyTomeg = rakomanyTomeg;
        }
        
        public String getUrkapszulanev(){
            return urkapszulaNev;
        }
        
          public int getmaxUrhajos(){
            return maxUrhajos;
        }
         
        
        
}
