public class Taula {
    private Filosof[] comensals;
    private Forquilla[] forquilles;

    public Taula(int numFilosofs) {
        comensals = new Filosof[numFilosofs];
        forquilles = new Forquilla[numFilosofs];   // tantas forquillas como filósofos

        for (int i = 0; i < numFilosofs; i++) {
            forquilles[i] = new Forquilla(i);
        }

        for (int i = 0; i < numFilosofs; i++) {
            comensals[i] = new Filosof("fil" + i);
            comensals[i].setForquillaEsquerra(forquilles[i]);
            // % numFilosofs hace que el último use la forquilla 0 (mesa redonda)
            comensals[i].setForquillaDreta(forquilles[(i + 1) % numFilosofs]);
        }
    }

    public void showTaula() {
        for (Filosof f : comensals) {
            System.out.println("Comensal:" + f.getName()
                    + " esq:" + f.getForquillaEsquerra().getNumero()
                    + " dret:" + f.getForquillaDreta().getNumero());
        }
        System.out.println("-----------------------------");
    }

    public void cridarATaula() {
        for (Filosof f : comensals) {
            f.start();    // arranca el hilo de cada filósofo
        }
    }

    public static void main(String[] args) {
        Taula taula = new Taula(4);
        taula.showTaula();
        taula.cridarATaula();
    }
}