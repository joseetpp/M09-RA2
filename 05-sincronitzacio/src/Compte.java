public class Compte {
    // Instancia única para cumplir con el patrón Singleton
    private static Compte instancia;
    private float saldo;

    // Constructor privado para evitar que se hagan "new Compte()" desde fuera
    private Compte() {
        this.saldo = 0.0f;
    }

    // Método sincronizado para obtener la única instancia de forma segura entre hilos
    public static synchronized Compte getInstancia() {
        if (instancia == null) {
            instancia = new Compte();
        }
        return instancia;
    }

    // Getter y Setter sincronizados para evitar condiciones de carrera al leer/escribir
    public synchronized float getSaldo() {
        return saldo;
    }

    public synchronized void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    // Métodos auxiliares sincronizados para garantizar que la lectura + modificación sea atómica
    public synchronized void ingressar(float quantitat) {
        setSaldo(getSaldo() + quantitat);
    }

    public synchronized void retirar(float quantitat) {
        setSaldo(getSaldo() - quantitat);
    }
}