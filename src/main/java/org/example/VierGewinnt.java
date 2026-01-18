package org.example;

public class VierGewinnt {
    private String[][] spielfeld;
    private int SPALTE_MAX;
    private int ZEILE_MAX;
    private final String steinLeer = "_";
    private final String steinSpieler1 = "X";
    private final String steinSpieler2 = "O";
    private boolean spieler1aktiv;

    public VierGewinnt(boolean spieler1aktiv) {
        this.spieler1aktiv = spieler1aktiv;

        initializeSpielfeld();
    }

    private void initializeSpielfeld() {
        SPALTE_MAX = 7;
        ZEILE_MAX = 6;
        spielfeld = new String[SPALTE_MAX][ZEILE_MAX];
        for(int i = 0; i< SPALTE_MAX; i++){
            for(int j = 0; j< ZEILE_MAX; j++){
                spielfeld[i][j] = steinLeer;
            }
        }
    }


    public boolean setzeSpielsteinAnPosition(int spalte){
        if(!validiereInput(spalte)){
            return false;
        }
        spielfeld[spalte][ermitteleNaechsteLeereZeile(spalte)] = ermitteleSpielstein();

        return true;
    }

    private int ermitteleNaechsteLeereZeile(int spalte) {
        for(int zeile = 0; zeile < 6; zeile++ ){
            if(spielfeld[spalte][zeile].equals(steinLeer)){
                return zeile;
            }
        }
        return 5;
    }

    private String ermitteleSpielstein() {
        if(spieler1aktiv){
            return steinSpieler1;
        }
        else return steinSpieler2;
    }

    public boolean validiereInput(int position){
        //überprüfen, ob input valide
        //überprüfen, ob spalte voll
        if(position > 6 ) {
            return false;
        } if(position < 0) {
            return false;
        } if(spielfeld[position][5].equals(steinSpieler1)  || spielfeld[position][5].equals(steinSpieler2) ){
            return false;
        }
        return true;
    }

    public void wechselSpieler(){
        spieler1aktiv = !spieler1aktiv;
    }

    public boolean isSpielvorbei(){
        if (spielfeldVoll()) return true;
        return false;
    }

    private boolean spielfeldVoll() {
        for(int spalte = 0; spalte <7; spalte++){
            if(spielfeld[spalte][5].equals(steinLeer)){
                break;
            }
            if(spalte == 6)
                return true;
        }
        return false;
    }

    public boolean isEinerGewinner() {
        String aktiverSpieler = ermitteleSpielstein();
        if (checkForVertikal(aktiverSpieler)) return true;
        if (checkForHorizontal(aktiverSpieler)) return true;
        if(checkSteigendeDiagonale(aktiverSpieler)) return true;
        if(checkFallendeDiagonale(aktiverSpieler)) return true;
        return false;
    }


    private boolean checkForVertikal(String aktiverSpieler) {
        for(int zeile = 0; zeile <= 2 ; zeile++) {
            for(int spalte=0; spalte <= 6; spalte++){
                if ( spielfeld[spalte][zeile].equals(aktiverSpieler) &&
                        spielfeld[spalte][zeile+1].equals(aktiverSpieler) &&
                        spielfeld[spalte][zeile+2].equals(aktiverSpieler) &&
                        spielfeld[spalte][zeile+3].equals(aktiverSpieler)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean checkForHorizontal(String aktiverSpieler) {
        for(int zeile = 0; zeile <= 5 ; zeile++) {
            for(int spalte=0; spalte <= 3; spalte++){
                if ( spielfeld[spalte][zeile].equals(aktiverSpieler) &&
                        spielfeld[spalte+1][zeile].equals(aktiverSpieler) &&
                        spielfeld[spalte+2][zeile].equals(aktiverSpieler) &&
                        spielfeld[spalte+3][zeile].equals(aktiverSpieler)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean checkSteigendeDiagonale(String aktiverSpieler) {
        for(int zeile = 0; zeile <= 2 ; zeile++) {
            for(int spalte=0; spalte <= 3; spalte++){
                if ( spielfeld[spalte][zeile].equals(aktiverSpieler) &&
                        spielfeld[spalte+1][zeile+1].equals(aktiverSpieler) &&
                        spielfeld[spalte+2][zeile+2].equals(aktiverSpieler) &&
                        spielfeld[spalte+3][zeile+3].equals(aktiverSpieler)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean checkFallendeDiagonale(String aktiverSpieler) {
        for(int zeile = 0; zeile <= 2 ; zeile++) {
            for(int spalte=0; spalte <= 3; spalte++){
                if ( spielfeld[spalte+3][zeile].equals(aktiverSpieler) &&
                        spielfeld[spalte+2][zeile+1].equals(aktiverSpieler) &&
                        spielfeld[spalte+1][zeile+2].equals(aktiverSpieler) &&
                        spielfeld[spalte][zeile+3].equals(aktiverSpieler)) {
                    return true;
                }
            }
        }
        return false;
    }

    public String[][] getSpielfeld() {
        return spielfeld;
    }

    public boolean isSpieler1aktiv() {
        return spieler1aktiv;
    }
}
