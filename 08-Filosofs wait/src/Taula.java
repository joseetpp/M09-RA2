public class Taula {
    private Filosof[] comensals;
    private Forquilla[] forquilles;

    public Taula(int numFilosofs) {
        forquilles = new Forquilla[numFilosofs];
        comensals = new Filosof[numFilosofs];

        for (int i = 0; i < numFilosofs; i++) {
            forquilles[i] = new Forquilla(i);
        }

        for (int i = 0; i < numFilosofs; i++) {
            Forquilla esquerra = forquilles[i];
            Forquilla dreta = forquilles[(i + 1) % numFilosofs];
            comensals[i] = new Filosof(i, esquerra, dreta);
        }
    }

    public void showTaula() {
        for (int i = 0; i < comensals.length; i++) {
            Filosof f = comensals[i];
            System.out.println("Comensal: Fil" + f.getNum()
                    + " esq:" + f.getForquillaEsquerra().getNumero()
                    + " dret:" + f.getForquillaDreta().getNumero());
        }
    }

    public void cridarATaula() {
        for (int i = 0; i < comensals.length; i++) {
            comensals[i].start();
        }
    }

    public static void main(String[] args) {
        Taula taula = new Taula(4);
        taula.showTaula();
        taula.cridarATaula();
    }
}