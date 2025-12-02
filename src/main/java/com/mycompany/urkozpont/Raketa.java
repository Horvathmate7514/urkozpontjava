package com.mycompany.urkozpont;

import java.util.ArrayList;

public class Raketa {
    private String nev;
    private double maxRakomanySuly;
    private ArrayList<Rakomany> rakomanyok = new ArrayList<>();
    
    
    public Raketa(String nev, double maxRakomanySuly) {
        this.nev = nev;
        this.maxRakomanySuly = maxRakomanySuly;
    }

    public void createRaketa() {
        System.out.println("Raketa letrehozva: " + nev);
    }

    public String getRaketaName() {
        return nev;
    }

    public double getOsszSuly() {
        double osszeg = 0;
        for (Rakomany r : rakomanyok) {
            osszeg += r.getTomeg();
        }
        return osszeg;
    }

    
    public void rakomanyFelhelyezes(Rakomany ujRakomany) {
        double jelenlegiSuly = getOsszSuly();

        //
        if (jelenlegiSuly + ujRakomany.getTomeg() > maxRakomanySuly) {
            System.out.println("HIBA: Túl nehéz! A rakéta teherbírása: " + maxRakomanySuly + 
                               ", Jelenlegi: " + jelenlegiSuly + 
                               ", Új elem: " + ujRakomany.getTomeg());
        } else {
            rakomanyok.add(ujRakomany);
            System.out.println("Siker! Rakomány felhelyezve. Új összsúly: " + (jelenlegiSuly + ujRakomany.getTomeg()));
        }
    }

   
    public void kiloRaketa(Raketa r) {
        if (getOsszSuly() > maxRakomanySuly) {
            
            System.out.println("Nem lehet kilőni, csökkentsék le a súlyt!");
        } else {
            System.out.println("Visszaszámlálás... 3... 2... 1...");
            System.out.println("A(z) " + this.nev + " rakéta sikeresen kilőve!");
        }
    }
}