package org.example.game;

import java.util.Scanner;

public class SpielLogik {
    public VierGewinnt vierGewinnt;

    //Merke über den Konstruktor erstellt man Objekte -> new ...
    public SpielLogik(){
        vierGewinnt = new VierGewinnt(true);
    }

    public void spielen() {
        while(!vierGewinnt.isEinerGewinner()) {
            vierGewinnt.displaySpielfeld();
            vierGewinnt.setzeSpielsteinAnPosition(getInputFromSpieler());
            if(!vierGewinnt.isEinerGewinner()){
                vierGewinnt.wechselSpieler();
            }
        }
        vierGewinnt.displaySpielfeld();
        System.out.println("Spiel vorbei!");
    }

    private int getInputFromSpieler()  {
        try{
            Scanner scanner = new Scanner(System.in);  // Create a Scanner object
            System.out.println("Mach deinen Zug: ");
            int zugInput = Integer.parseInt(scanner.nextLine());
            return zugInput;
        }
        catch(NumberFormatException error){
            System.out.println("Falsche Eingabe. Bitte neu eingeben:");
            vierGewinnt.setzeSpielsteinAnPosition(getInputFromSpieler());
        }
        return -1;
    }
}
