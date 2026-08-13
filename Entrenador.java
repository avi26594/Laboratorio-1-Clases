public class Entrenador {
    private String nombre;
    private int selectedDigimonIndex;
    private Digimon[] digimons;
    private int contadorDigimons;

    public Entrenador(String nombre) {
        this.nombre = nombre;
        this.digimons = new Digimon[4];
        this.contadorDigimons = 0;
        this.selectedDigimonIndex = 0;
    }

    public void agregarDigimon(Digimon digom) {
        if (contadorDigimons < 4) {
            digimons[contadorDigimons] = digom;
            contadorDigimons++;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public Digimon[] getDigimons() {
        return digimons;
    }

    public void setSelectedDigimonIndex(int index) {
        this.selectedDigimonIndex = index;
    }

    public Digimon getDigimonSeleccionado() {
        return digimons[selectedDigimonIndex];
    }
}