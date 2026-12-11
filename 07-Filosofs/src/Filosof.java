public class Filosof extends Thread {  
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    // veces seguidas que ha fallado al comer
    private int gana;                    
    public Filosof(String nom) {
        super(nom);                      
        this.gana = 0;
    }

    public void setForquillaDreta(Forquilla f)   { this.forquillaDreta = f; }
    public void setForquillaEsquerra(Forquilla f) { this.forquillaEsquerra = f; }
    public Forquilla getForquillaDreta()   { return forquillaDreta; }
    public Forquilla getForquillaEsquerra() { return forquillaEsquerra; }

    // Devuelve un número aleatorio de milisegundos entre min y max
    private int tempsAleatori(int min, int max) {
        return min + (int) (Math.random() * (max - min + 1));
    }

    // Intenta comer; no termina hasta que lo consigue
    public void menjar() throws InterruptedException {
        boolean haMenjat = false;

        while (!haMenjat) {
            // Siempre primero la izquierda
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);   // la cojo
                System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra " + forquillaEsquerra.getNumero());

                // Ahora intento la derecha
                if (!forquillaDreta.isEnUs()) {
                    forquillaDreta.setEnUs(true);
                    System.out.println("Filòsof: " + getName()
                            + " agafa la forquilla dreta " + forquillaDreta.getNumero());

                    System.out.println("Filòsof: " + getName() + " menja");
                    Thread.sleep(tempsAleatori(1000, 2000));   // comer: 1-2 s

                    // Suelto las dos y reinicio el hambre
                    forquillaEsquerra.setEnUs(false);
                    forquillaDreta.setEnUs(false);
                    gana = 0;
                    System.out.println("Filòsof: " + getName() + " ha acabat de menjar");
                    haMenjat = true;
                } else {
                    //  Derecha ocupada: suelto la izquierda para no bloquear a nadie
                    forquillaEsquerra.setEnUs(false);
                    System.out.println("Filòsof: " + getName() + " deixa l'esquerra("
                            + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
                    gana++;
                    System.out.println("Filòsof: " + getName() + " gana=" + gana);
                    Thread.sleep(tempsAleatori(500, 1000));    // espera: 0,5-1 s
                }
            } else {
                // Izquierda ocupada: espero y reintento
                gana++;
                System.out.println("Filòsof: " + getName() + " gana=" + gana);
                Thread.sleep(tempsAleatori(500, 1000));
            }
        }
    }

    public void pensar() throws InterruptedException {
        System.out.println("Filòsof: " + getName() + " pensant");
        Thread.sleep(tempsAleatori(1000, 2000));   // pensar: 1-2 s
    }

    // Lo que ejecuta el hilo cuando hacemos start()
    @Override
    public void run() {
        try {
            while (true) {        // vida del filósofo: comer y pensar para siempre
                menjar();
                pensar();
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " interromput");
        }
    }
}