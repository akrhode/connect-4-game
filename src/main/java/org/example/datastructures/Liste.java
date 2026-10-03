package org.example.datastructures;

public class Liste {

    public Knoten start;
    public Knoten ende;

    public Liste(){
        start = null;
        ende = null;
    }

    public void add(int value){
        Knoten neuerKnoten = new Knoten(value);
        if(start == null) {
            neuerKnoten.nodeVorgaenger = null;
            neuerKnoten.nodeNachfolger = null;
            start = neuerKnoten;
            ende = neuerKnoten;
        } else {
            ende.nodeNachfolger = neuerKnoten;
            neuerKnoten.nodeVorgaenger = ende;
            neuerKnoten.nodeNachfolger = null;
            ende = neuerKnoten;
        }
    }

    public boolean removeNode() {
        if (start == null) {
            return false; // Liste ist leer
        }

        if (start == ende) {
            // Nur ein Knoten in der Liste
            start = null;
            ende = null;
        } else {
            // Letzten Knoten entfernen
            ende = ende.nodeVorgaenger;
            ende.nodeNachfolger = null;
        }
        return true;
    }

    public boolean searchNode(int searchedValue) {
        Knoten aktuellerKnoten = start;

        while (aktuellerKnoten != null) {
            if (aktuellerKnoten.value == searchedValue) {
                return true;
            }

            aktuellerKnoten = aktuellerKnoten.nodeNachfolger;
        }
        return false;
    }

    private static class Knoten {
        public Knoten nodeVorgaenger;
        public Knoten nodeNachfolger;
        int value;

        public Knoten(int neueZahl) {
            nodeVorgaenger = null;
            nodeNachfolger = null;
            value = neueZahl;
        }
    }
}
