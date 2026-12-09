public class Organitzator {
    public static void main(String[] args) {
        Esdeveniment esdeveniment = new Esdeveniment(5);
        //Crea 10 asistencias
        for (int i = 0; i < 10; i++) {
            Assistent assistent = new Assistent("Assistent-" + i, esdeveniment);
            assistent.start();
        }
    }
}
