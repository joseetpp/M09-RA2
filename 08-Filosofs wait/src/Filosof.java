import java.util.Random;

public class Filosof extends Thread {
    private int num;
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;
    private Random random;

    public Filosof(int num, Forquilla forquillaEsquerra, Forquilla forquillaDreta) {
        this.num = num;
        this.forquillaEsquerra = forquillaEsquerra;
        this.forquillaDreta = forquillaDreta;
        this.gana = 0;
        this.random = new Random();
    }

    public int getNum() {
        return num;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    private void esperarAleatori(int minMs, int maxMs) {
        try {
            int temps = minMs + random.nextInt(maxMs - minMs + 1);
            Thread.sleep(temps);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void pensar() {
        System.out.println("Fil" + num + " pensant");
        esperarAleatori(1000, 2000);
    }

    public void agafarForquillaEsquerra() throws InterruptedException {
        synchronized (forquillaEsquerra) {
            while (forquillaEsquerra.getPropietari() != Forquilla.LLIURE) {
                System.out.println("Fil" + num + " espera forquilla esq en mans de:" + forquillaEsquerra.getPropietari());
                forquillaEsquerra.wait();
            }
            forquillaEsquerra.setPropietari(num);
        }
    }

    public boolean agafarForquillaDreta() {
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() == Forquilla.LLIURE) {
                forquillaDreta.setPropietari(num);
                return true;
            }
            return false;
        }
    }

    public void deixarForquilla(Forquilla forquilla) {
        synchronized (forquilla) {
            if (forquilla.getPropietari() == num) {
                forquilla.setPropietari(Forquilla.LLIURE);
                forquilla.notifyAll();
            }
        }
    }

    public void deixarForquilles() {
        deixarForquilla(forquillaEsquerra);
        deixarForquilla(forquillaDreta);
    }

    public void agafarForquilles() throws InterruptedException {
        boolean teLesDues = false;
        while (!teLesDues) {
            System.out.println("Fil" + num + " intenta agafar forquilla esquerra");
            agafarForquillaEsquerra();

            if (agafarForquillaDreta()) {
                teLesDues = true;
                System.out.println("Fil" + num + " té forquilles esq (" + forquillaEsquerra.getNumero()
                        + ") dreta (" + forquillaDreta.getNumero() + ") i gana:" + gana);
            } else {
                // Suelta la izquierda para evitar deadlock antes de reintentar
                deixarForquilla(forquillaEsquerra);
                gana++;
                esperarAleatori(500, 1000);
            }
        }
    }

    public void menjar() throws InterruptedException {
        agafarForquilles();
        gana = 0;
        System.out.println("Fil" + num + " menja");
        esperarAleatori(1000, 2000);
        System.out.println("Fil" + num + " ha acabat de menjar");
        deixarForquilles();
    }

    @Override
    public void run() {
        try {
            while (true) {
                menjar();
                pensar();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}