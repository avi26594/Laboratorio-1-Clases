public class Marcador {
    private int rondaActual;
    private int victoriasEntrenador1;
    private int victoriasEntrenador2;

    public Marcador() {
        this.rondaActual = 1;
        this.victoriasEntrenador1 = 0;
        this.victoriasEntrenador2 = 0;
    }

    public void incrementarRonda() {
        rondaActual++;
    }

    public void registrarVictoriasE1() {
        victoriasEntrenador1++;
    }

    public void registrarVictoriasE2() {
        victoriasEntrenador2++;
    }

    public String getGanadorFinal(String nombre1, String nombre2) {
        if (victoriasEntrenador1 > victoriasEntrenador2) {
            return "¡Ganador general de la partida: " + nombre1 + "!";
        } else if (victoriasEntrenador2 > victoriasEntrenador1) {
            return "Ganador general de la partida: " + nombre2 + "!";
        } else {
            return "¡El juego termina en un empate técnico!";
        }
    }

    public int getRondaActual() {
        return rondaActual;
    }
}