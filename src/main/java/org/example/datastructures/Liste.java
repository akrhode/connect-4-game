package org.example.datastructures;

public class Liste {

    public Knoten startKnoten;
    public Knoten endKnoten;

    public Liste(){
        startKnoten = null;
        endKnoten = null;
    }

    //TODO: diese Methoden implementieren
    public void addNode(int value){
         Knoten neuerKnoten = new Knoten(value);
    }
    public boolean removeNode(){
        return false;
    }
    public int searchNode(){
        return 69;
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
