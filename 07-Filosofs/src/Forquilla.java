public class Forquilla {
    private int numero;
    private boolean enUs;    // true = alguien la tiene cogida

    public Forquilla(int numero) {
        this.numero = numero;
        // al principio está libre
        this.enUs = false;
    }

    public int getNumero() { return numero; }

    public boolean isEnUs() { return enUs; }

    public void setEnUs(boolean enUs) { this.enUs = enUs; }
}