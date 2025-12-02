package com.mycompany.urkozpont;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Mate
 */
public abstract class Rakomany {
    protected String nev;
    protected double tomeg;
    
    
    public Rakomany(String nev, double tomeg) {
        this.nev = nev;
        this.tomeg = tomeg;

    }

    public String getNev() {
        return nev;
    }
    
    public double getTomeg() {
        return tomeg;
    }

    
}
