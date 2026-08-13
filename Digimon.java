public class Digimon {
    private String nombre;
    private Tipo tipo;
    private int ataque;
    private int defensa;
    private int probabilidadActivacion;
    private String efectoDigievolucion;

    public Digimon(String nombre, Tipo tipo, int ataque, int defensa, int probabilidadActivacion, String efectoDigievolucion) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ataque = ataque;
        this.defensa = defensa;
        this.probabilidadActivacion = probabilidadActivacion;
        this.efectoDigievolucion = efectoDigievolucion;
    }

    public boolean activarDigievolucion() {
        int random = (int) (Math.random() * 100) + 1;
        return random <= probabilidadActivacion;
    }

    public String getNombre() {
        return nombre;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public String getEfectoDigievolucion() {
        return efectoDigievolucion;
    }
}