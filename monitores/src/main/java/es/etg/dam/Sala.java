package es.etg.dam;

public class Sala {
    private static int visitantes = 100; 
    public int getVisitantes() {
        return visitantes;
    }
    
    public synchronized void incrementar(){
        visitantes++;
    }
    public synchronized void decrementar(){
        visitantes--;    }
}

