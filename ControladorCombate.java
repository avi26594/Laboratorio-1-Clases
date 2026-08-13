public class ControladorCombate {
    private Entrenador entrenador1;
    private Entrenador entrenador2;
    private DigimonDB digimonDB;
    private Marcador marcador;
    private HistorialCombate historial;
    private ConsolaVista vista;

    public ControladorCombate() {
        this.digimonDB = new DigimonDB();
        this.marcador = new Marcador();
        this.historial = new HistorialCombate();
        this.vista = new ConsolaVista();
    }

    public void registrarEntrenador() {
        vista.mostrarBienvenida();
        String nombre1 = vista.pedirNombreEntrenador(1);
        String nombre2 = vista.pedirNombreEntrenador(2);

        entrenador1 = new Entrenador(nombre1);
        entrenador2 = new Entrenador(nombre2);

        vista.mostrarCatalogo(digimonDB);

        int[] sel1 = vista.pedirSeleccionDigimons(nombre1);
        for (int idx : sel1) {
            entrenador1.agregarDigimon(digimonDB.getDigimons().get(idx));
        }

        int[] sel2 = vista.pedirSeleccionDigimons(nombre2);
        for (int idx : sel2) {
            entrenador2.agregarDigimon(digimonDB.getDigimons().get(idx));
        }
    }

    public boolean iniciarRonda() {
        return marcador.getRondaActual() <= 4;
    }

    public boolean loopCombate() {
        int rondaActual = marcador.getRondaActual();
        vista.mostrarMensaje("\n========================================");
        vista.mostrarMensaje("           RONDA NÚMERO " + rondaActual);
        vista.mostrarMensaje("========================================");

        int idx1 = vista.pedirDigimonRonda(entrenador1);
        entrenador1.setSelectedDigimonIndex(idx1);

        int idx2 = vista.pedirDigimonRonda(entrenador2);
        entrenador2.setSelectedDigimonIndex(idx2);

        calcularAtaques();
        marcador.incrementarRonda();
        
        return marcador.getRondaActual() <= 4;
    }

    public void calcularAtaques() {
        int rondaActual = marcador.getRondaActual();
        Digimon d1 = entrenador1.getDigimonSeleccionado();
        Digimon d2 = entrenador2.getDigimonSeleccionado();

        vista.mostrarMensaje("\n--- ENFRENTAMIENTO ---");
        vista.mostrarMensaje(entrenador1.getNombre() + " envía a " + d1.getNombre() + " (" + d1.getTipo() + ")");
        vista.mostrarMensaje(entrenador2.getNombre() + " envía a " + d2.getNombre() + " (" + d2.getTipo() + ")");

        boolean activarHabilidad1 = false;
        if (vista.pedirDecisionHabilidad(d1.getNombre())) {
            activarHabilidad1 = d1.activarDigievolucion();
        }

        boolean activarHabilidad2 = false;
        if (vista.pedirDecisionHabilidad(d2.getNombre())) {
            activarHabilidad2 = d2.activarDigievolucion();
        }

        int mod1 = EfectoTipo.calcularModificador(d1.getTipo(), d2.getTipo());
        int mod2 = EfectoTipo.calcularModificador(d2.getTipo(), d1.getTipo());

        int puntaje1 = d1.getAtaque() - d2.getDefensa() + mod1;
        if (activarHabilidad1) {
            puntaje1 += 20;
            historial.agregarEvento("Ronda " + rondaActual + ": " + d1.getNombre() + " activó su Digievolución.");
        }

        int puntaje2 = d2.getAtaque() - d1.getDefensa() + mod2;
        if (activarHabilidad2) {
            puntaje2 += 20;
            historial.agregarEvento("Ronda " + rondaActual + ": " + d2.getNombre() + " activó su Digievolución.");
        }

        vista.mostrarMensaje("Puntaje total de " + entrenador1.getNombre() + ": " + puntaje1);
        vista.mostrarMensaje("Puntaje total de " + entrenador2.getNombre() + ": " + puntaje2);

        resultadosRonda(puntaje1, puntaje2, rondaActual);
    }

    public void resultadosRonda(int puntaje1, int puntaje2, int rondaActual) {
        if (puntaje1 > puntaje2) {
            vista.mostrarMensaje("¡" + entrenador1.getNombre() + " gana la ronda " + rondaActual + "!");
            marcador.registrarVictoriasE1();
            historial.agregarEvento("Ronda " + rondaActual + " ganada por " + entrenador1.getNombre());
        } else if (puntaje2 > puntaje1) {
            vista.mostrarMensaje("¡" + entrenador2.getNombre() + " gana la ronda " + rondaActual + "!");
            marcador.registrarVictoriasE2();
            historial.agregarEvento("Ronda " + rondaActual + " ganada por " + entrenador2.getNombre());
        } else {
            vista.mostrarMensaje("¡La ronda " + rondaActual + " termina en empate!");
            historial.agregarEvento("Ronda " + rondaActual + " empatada.");
        }
    }

    public void jugar() {
        registrarEntrenador();
        
        boolean continuar = iniciarRonda();
        while (continuar) {
            continuar = loopCombate();
        }

        vista.mostrarMensaje("\n========================================");
        vista.mostrarMensaje("           RESULTADOS FINALES           ");
        vista.mostrarMensaje("========================================");
        vista.mostrarMensaje(marcador.getGanadorFinal(entrenador1.getNombre(), entrenador2.getNombre()));
        
        vista.mostrarMensaje("\n--- HISTORIAL DE EVENTOS ---");
        vista.mostrarMensaje(historial.obtenerHistorialCompleto());

        vista.cerrarScanner();
    }
}