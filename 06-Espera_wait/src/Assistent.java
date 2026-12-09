public class Assistent extends Thread{
    private Esdeveniment esdeveniment;

    public Assistent(String nom, Esdeveniment esdeveniment) {
        super(nom);
        this.esdeveniment = esdeveniment;
    }
    @Override
    public void run(){
        while (true) {
            if(Math.random()<0.5){
                esdeveniment.ferReserva(this);
            } else {
                esdeveniment.cancelaReserva(this);
            }
            // Espera un tiempo aleatorio entre 0 y 1000 ms (0 y 1 segundo)
            try {
                Thread.sleep((long) (Math.random() * 1000));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
