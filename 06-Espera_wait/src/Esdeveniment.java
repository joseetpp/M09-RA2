import java.util.*;
public class Esdeveniment {
    private List<Assistent> assistents;
    private int placesMaximes;
    private int placesDisponibles;

    public Esdeveniment(int placesMaximes) {
        this.placesDisponibles = placesMaximes;
        this.placesMaximes = placesMaximes;
        this.assistents = new ArrayList<>();
    }

    public synchronized void ferReserva(Assistent assistent) {
        //Mientras no haya plazas, el hilo se queda esperando
        while (placesDisponibles == 0) {
            try {
                wait(); // Suelta el candado y se duerme hasta recibir notifyAll()
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        //Si sale del while, es que hay al menos 1 plaza libre:
        assistents.add(assistent);
        placesDisponibles--;
        System.out.println(assistent.getName() + " ha fet una reserva. Places disponibles: " + placesDisponibles);
    }
    public synchronized void cancelaReserva(Assistent assistent) {
        if(assistents.contains(assistent)){
            assistents.remove(assistent);
            placesDisponibles++;
            System.out.println(assistent.getName() + " ha cancel·lat una reserva. Places disponibles: " + placesDisponibles);
            notifyAll();

        }else{
            System.out.println(assistent.getName() + " no ha pogut cancel·lar una reserva inexistent. Places disponibles: " + placesDisponibles);
        }
    }
    
}