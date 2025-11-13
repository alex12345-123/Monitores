package es.etg.dam;

public class Main {

    public final static int TOTAL = 100;

    public static void main(String[] args) throws InterruptedException {

        Sala sala = new Sala();

        final int TOTAL_ENTRADAS = 10;
        final int TOTAL_SALIDAS = 15;
        for (int i = 0; i < TOTAL_ENTRADAS; i++) {
            new Thread(new Entrada(sala)).start();
        }

        for (int i = 0; i < TOTAL_SALIDAS; i++) {
            new Thread(new Salida(sala)).start();
        }
        Thread.sleep(TOTAL*10);


        System.out.println(sala.getVisitantes());
    }
}
