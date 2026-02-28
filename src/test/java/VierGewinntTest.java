import org.example.game.VierGewinnt;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class VierGewinntTest {
    public VierGewinnt kevin = new VierGewinnt(true);
    private final String steinLeer = "_";
    private final String steinSpieler1 = "X";
    private final String steinSpieler2 = "O";

    @BeforeEach
    public void before(){
        kevin = new VierGewinnt(true);

    }
    @Test
    public void wechselSpieler1zu2() {
        Assertions.assertTrue(kevin.isSpieler1aktiv());
        kevin.wechselSpieler();
        Assertions.assertFalse(kevin.isSpieler1aktiv());

    }

    @Test
    public void wechselSpieler2zu1() {
        kevin = new VierGewinnt(false);
        Assertions.assertFalse(kevin.isSpieler1aktiv());
        kevin.wechselSpieler();
        Assertions.assertTrue(kevin.isSpieler1aktiv());
    }

    @Test
    public void setzeSpielsteinBeiVollerReihe() {
        setzeSpielstein(0, 5, steinSpieler2);
        boolean result = kevin.setzeSpielsteinAnPosition(0);
        Assertions.assertFalse(result);
    }

    @Test
    public void setzeSpielsteinBeiNichtExistierendemFeld() {
        boolean result = kevin.setzeSpielsteinAnPosition(-1);
        Assertions.assertFalse(result);
        boolean result2 = kevin.setzeSpielsteinAnPosition(7);
        Assertions.assertFalse(result2);
    }

    @Test
    public void setzeSpielsteinAufFremdenStein() {
        for(int spalte = 0; spalte < 7; spalte++){
            setzeSpielstein( spalte, 0, steinSpieler2);
            boolean result = kevin.setzeSpielsteinAnPosition(spalte);
            Assertions.assertTrue(result);
            Assertions.assertTrue(kevin.getSpielfeld()[spalte][0].equals(steinSpieler2));
            Assertions.assertTrue(kevin.getSpielfeld()[spalte][1].equals(steinSpieler1));
        }
    }

    @Test
    public void setzeSpielsteinInLeereSpalte() {
        for (int spalte = 0; spalte < 7; spalte++) {
            boolean result = kevin.setzeSpielsteinAnPosition(spalte);
            Assertions.assertTrue(result);
            Assertions.assertTrue(kevin.getSpielfeld()[spalte][0].equals(steinSpieler1));
        }
    }

    @Test
    public void setzeSpielsteinBeiLeererReiheTrotzAndererVollenReihe() {
        setzeSpielstein(0, 5, steinSpieler2);
        boolean result = kevin.setzeSpielsteinAnPosition(2);
        Assertions.assertTrue(result);
    }

    @Test
    public void isSpielvorbei_weilVoll() {
        for(int spalte = 0; spalte <7; spalte++){
            setzeSpielstein(spalte,5, steinSpieler1);
        }
        boolean result = kevin.isSpielvorbei();
        Assertions.assertTrue(result);
    }

    @Test
    public void isSpielvorbei_nein() {
        setzeSpielstein(0, 5, steinSpieler1);
        for(int spalte = 4; spalte <7; spalte++){
            setzeSpielstein(spalte,5, steinSpieler1);
        }
        boolean result = kevin.isSpielvorbei();
        Assertions.assertFalse(result);
    }

    @Test
    public void isEinerWinnerVertikal(){
        setzeSpielstein(6, 2, steinSpieler1);
        setzeSpielstein(6, 3, steinSpieler1);
        setzeSpielstein(6, 4, steinSpieler1);
        setzeSpielstein(6, 5, steinSpieler1);
        boolean result = kevin.isEinerGewinner();
        Assertions.assertTrue(result);
    }

    @Test
    public void isEinerWinnerHorizontal(){
        setzeSpielstein(3, 5, steinSpieler1);
        setzeSpielstein(4, 5, steinSpieler1);
        setzeSpielstein(5, 5, steinSpieler1);
        setzeSpielstein(6, 5, steinSpieler1);
        boolean result = kevin.isEinerGewinner();
        Assertions.assertTrue(result);
    }

    @Test
    public void isEinerWinnerSteigendeDiagonale(){
        setzeSpielstein(0, 0, steinSpieler2);
        setzeSpielstein(1, 1, steinSpieler2);
        setzeSpielstein(2, 2, steinSpieler2);
        setzeSpielstein(3, 3, steinSpieler2);
        boolean result = kevin.isEinerGewinner();
        Assertions.assertFalse(result);
    }

    @Test
    public void isEinerWinnerFallendeDiagonale(){
        setzeSpielstein(3, 0, steinSpieler1);
        setzeSpielstein(2, 1, steinSpieler1);
        setzeSpielstein(1, 2, steinSpieler1);
        setzeSpielstein(0, 3, steinSpieler1);
        boolean result = kevin.isEinerGewinner();
        Assertions.assertTrue(result);
    }

    /* Negativfälle */


    @Test
    public void isEinerWinnerVertikalNein(){
        setzeSpielstein(0, 0, steinSpieler1);
        setzeSpielstein(0, 1, steinSpieler1);
        setzeSpielstein(0, 2, steinSpieler2);
        setzeSpielstein(0, 3, steinSpieler1);
        boolean result = kevin.isEinerGewinner();
        Assertions.assertFalse(result);
    }

    @Test
    public void isEinerWinnerHorizontalNein(){
        setzeSpielstein(3, 5, steinSpieler1);
        setzeSpielstein(4, 5, steinSpieler2);
        setzeSpielstein(5, 5, steinSpieler1);
        setzeSpielstein(6, 5, steinSpieler1);
        boolean result = kevin.isEinerGewinner();
        Assertions.assertFalse(result);
    }

    @Test
    public void isEinerWinnerSteigendeDiagonaleNein(){
        setzeSpielstein(0, 0, steinSpieler2);
        setzeSpielstein(1, 1, steinSpieler1);
        setzeSpielstein(2, 2, steinSpieler1);
        setzeSpielstein(3, 3, steinSpieler1);
        boolean result = kevin.isEinerGewinner();
        Assertions.assertFalse(result);
    }

    @Test
    public void isEinerWinnerVonLinksObenVertikalNein(){
        setzeSpielstein(3, 0, steinLeer);
        setzeSpielstein(2, 1, steinSpieler1);
        setzeSpielstein(1, 2, steinSpieler2);
        setzeSpielstein(0, 3, steinSpieler1);
        boolean result = kevin.isEinerGewinner();
        Assertions.assertFalse(result);
    }

    @Test
    public void displayTest(){
        setzeSpielstein(3, 0, steinSpieler1);
        setzeSpielstein(2, 0, steinSpieler2);
        kevin.displaySpielfeld();
    }

    public void setzeSpielstein(int spalte, int zeile, String wert){
        kevin.getSpielfeld()[spalte][zeile] = wert;
    }
}
