package com.mycompany.urkozpont; // 1. FONTOS: Ez mondja meg, hol van a fájl

import java.io.*;
import java.util.ArrayList;

public class Urkozpont {

    static ArrayList<Urhajos> urhajosok = new ArrayList<>();
    static ArrayList<Raketa> raketak = new ArrayList<>();
    static ArrayList<Muhold> muholdak = new ArrayList<>();

    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            boolean isMukodik = true;

            while (isMukodik) {
                System.out.println("\n--- URKOZPONT ---");
                System.out.println("1 - Raketa menü");
                System.out.println("2 - Urhajosok menü");
                System.out.println("3 - Muhold menü");
                System.out.println("0 - Kilepes");
                System.out.print("Választás: ");

                String valasztas = br.readLine();

                if (valasztas.equals("1")) {
                    System.out.println("\n--- RAKETA MENU ---");
                    System.out.println("1 - Uj raketa letrehozasa");
                    System.out.println("2 - Raketa lista");
                    System.out.println("3 - Raketa kilövése");

                    System.out.print("Választás: ");

                    String raketaMenuValasztas = br.readLine();

                    if (raketaMenuValasztas.equals("1")) {
                        System.out.println("Add meg a rakéta nevét:");
                        String nev = br.readLine();
                        
                        System.out.println("Add meg a max teherbírást (szám):");
                        String maxSulyStr = br.readLine();
                        double maxrakomany = Double.parseDouble(maxSulyStr);

                        Raketa ujRaketa = new Raketa(nev, maxrakomany);
                        ujRaketa.createRaketa();
                        raketak.add(ujRaketa);
                        
                        System.out.println("SIKER: A(z) " + nev + " rakéta létrejött.");
                    } 
                    else if (raketaMenuValasztas.equals("2")) {
                        System.out.println("\n--- RAKÉTÁK LISTÁJA ---");
                        if (raketak.isEmpty()) {
                            System.out.println("Nincs még felvéve rakéta.");
                        } else {
                            for (int i = 0; i < raketak.size(); i++) {
                               
                                System.out.println((i + 1) + ". " + raketak.get(i).getRaketaName()); 
                            }
                            System.out.println("1 es gomb - Raketa muholdhoz rendelese");
                            String raketaListavalasztas = br.readLine();
                            if (raketaListavalasztas.equals("1")) {
                            System.out.println("\n--- RAKOMÁNY HOZZÁRENDELÉSE ---");
    
 
                            System.out.println("Válassz rakétát (add meg a számát):");
                            for (int i = 0; i < raketak.size(); i++) {          
                                System.out.println((i + 1) + ". " + raketak.get(i).getRaketaName());
                            }
                            int raketaIndex = Integer.parseInt(br.readLine()) - 1; 

      
                            if (muholdak.isEmpty()) {
                                 System.out.println("Nincs elérhető rakomány (műhold)!");
                            } else {
                                System.out.println("Válassz műholdat:");
                                for (int i = 0; i < muholdak.size(); i++) {

                                    System.out.println((i + 1) + ". " + muholdak.get(i).getNev());
                                }
                                int muholdIndex = Integer.parseInt(br.readLine()) - 1;

                                Raketa kivalasztottRaketa = raketak.get(raketaIndex);
                                Muhold kivalasztottMuhold = muholdak.get(muholdIndex);


                                kivalasztottRaketa.rakomanyFelhelyezes(kivalasztottMuhold);
                            }

                    }
                        }
                    }
                    else if (raketaMenuValasztas.equals("3")) {
                         System.out.println("Add meg a kilovendo raketa sorszamat");
                        int kilovesraketaIndex = Integer.parseInt(br.readLine()) - 1; 
                        Raketa kivalasztottRaketa= raketak.get(kilovesraketaIndex);
                        kivalasztottRaketa.kiloRaketa(kivalasztottRaketa);
                        
                    }
                }
                if (valasztas.equals("2")) {
                     System.out.println("Urhajos menu");
                      System.out.println("1 - Uj Urhajos letrehozasa");
                    System.out.println("2 - Urhajos lista");
                     String urhajoValasztas = br.readLine();
                      System.out.println("1 - Uj urhajos letrehozasa");
                    System.out.println("2 - urhajos lista");
                      if (urhajoValasztas.equals("1")) {
                        System.out.println("Add meg az urhajos  nevét:");
                        String nev = br.readLine();
                         System.out.println("Add meg az urhajos  foglalkozasat:");
                        String foglalkozas = br.readLine();
                        
                        
                        Urhajos ujUrhajos = new Urhajos(nev, foglalkozas); 
                        ujUrhajos.createUrhajos();
                        urhajosok.add(ujUrhajos);


                }
                      if (urhajoValasztas.equals("2")) {
                        System.out.println("Urhajosok listaja:");
                          for (int i = 0; i < urhajosok.size(); i++) {
                              System.out.println((i+1)+ "." + urhajosok.get(i).getUrhajos());
                          }

                    }
                      
                      
                
              
            }
                      if (valasztas.equals("3")) {
                     System.out.println("muhold menu");
                      System.out.println("1 - Uj muhold letrehozasa");
                    System.out.println("2 - muhold lista");
                     String urhajoValasztas = br.readLine();
                      System.out.println("1 - Uj muhold letrehozasa");
                    System.out.println("2 - muhold lista");
                      if (urhajoValasztas.equals("1")) {
                        System.out.println("Add meg a muhold  nevét:");
                        String nev = br.readLine();
                          System.out.println("Add meg a tomegbet :");
                        String muholdtomeg = br.readLine();
                        double tomeg = Double.parseDouble(muholdtomeg);
                        
                        
                        Muhold ujMuhold = new Muhold(nev, tomeg); 
                        ujMuhold.createMuhold();
                        muholdak.add(ujMuhold);


                }
                      if (urhajoValasztas.equals("2")) {
                        System.out.println("muholdak listaja:");
                          for (int i = 0; i < muholdak.size(); i++) {
                              System.out.println((i+1)+ "." + muholdak.get(i).getNev() + "-" + muholdak.get(i).getTomeg());
                          }

                    }
                      
                      
                
              
            }
        } 
    }catch (IOException e) {
            System.out.println("Bemeneti hiba: " + e.getMessage());
        }
}
}