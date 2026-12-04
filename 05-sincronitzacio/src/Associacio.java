public class Associacio {
    private final int numSocis = 1000;
    private final Soci[] socis;

    public Associacio() {
        this.socis = new Soci[numSocis];
        for (int i = 0; i < numSocis; i++) {
            socis[i] = new Soci();
        }
    }

    // Arranca todos los hilos de los socios
    public void iniciaCompteTempsSocis() {
        for (Soci soci : socis) {
            soci.start();
        }
    }

    // Espera a que todos los socios terminen sus 10 años de movimientos
    public void esperaPeriodeSocis() {
        for (Soci soci : socis) {
            try {
                soci.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Error esperant el soci: " + e.getMessage());
            }
        }
    }

    // Muestra el saldo final formateado a dos decimales
    public void mostraBalancComptes() {
        float saldoFinal = Compte.getInstancia().getSaldo();
        System.out.printf("Saldo: %.2f%n", saldoFinal);
    }

    public static void main(String[] args) {
        Associacio associacio = new Associacio();
        associacio.iniciaCompteTempsSocis();
        associacio.esperaPeriodeSocis();
        associacio.mostraBalancComptes();
    }
}