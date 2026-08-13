import java.util.List;
import java.util.Scanner;

public class ConsolaVista {
    private Scanner scanner;

    public ConsolaVista() {
        this.scanner = new Scanner(System.in);
    }

    public void mostrarBienvenida() {
        System.out.println("========================================");
        System.out.println("    SIMULADOR DE BATALLA DIGIMON        ");
        System.out.println("========================================");
    }

    public String pedirNombreEntrenador(int numero) {
        System.out.print("Ingrese el nombre del Entrenador " + numero + ": ");
        return scanner.nextLine();
    }

    public void mostrarCatalogo(DigimonDB db) {
        System.out.println("\n--- CATÁLOGO DE DIGIMONS DISPONIBLES ---");
        List<Digimon> lista = db.getDigimons();
        for (int i = 0; i < lista.size(); i++) {
            Digimon d = lista.get(i);
            System.out.println("["+ i + "] " + d.getNombre() + " | Tipo: " + d.getTipo() + " | Ataque: " + d.getAtaque() + " | Defensa: " + d.getDefensa());
        }
    }

    public int[] pedirSeleccionDigimons(String nombreEntrenador) {
        System.out.println("\n" + nombreEntrenador + ", elija 4 índices de Digimons separados por espacio:");
        int[] seleccion = new int[4];
        boolean entradaValida = false;
        while (!entradaValida) {
            try {
                for (int i = 0; i < 4; i++) {
                    seleccion[i] = scanner.nextInt();
                }
                scanner.nextLine(); // Limpiar buffer
                entradaValida = true;
            } catch (Exception e) {
                System.out.println("Entrada inválida. Ingrese 4 números enteros correpondientes a los índices.");
                scanner.nextLine(); // Limpiar buffer erróneo
            }
        }
        return seleccion;
    }

    public int pedirDigimonRonda(Entrenador entrenador) {
        System.out.println("\nTurno de " + entrenador.getNombre() + ". Elija su Digimon para esta ronda:");
        Digimon[] equipo = entrenador.getDigimons();
        for (int i = 0; i < equipo.length; i++) {
            if (equipo[i] != null) {
                System.out.println("[" + i + "] " + equipo[i].getNombre() + " (Tipo: " + equipo[i].getTipo() + ")");
            }
        }
        System.out.println("Ingrese el índice del Digimon a usar: ");
        int idx = -1;
        boolean valido = false;
        while (!valido) {
            try {
                idx = scanner.nextInt();
                scanner.nextLine();
                if (idx >= 0 && idx < equipo.length && equipo[idx] != null) {
                    valido = true;
                } else {
                    System.out.print("Índice fuera de rango. Intente de nuevo: ");
                }
            } catch (Exception e) {
                System.out.println("Por favor ingrese un número entero válido.");
                scanner.nextLine();
            }
        }
        return idx;
    }

    public boolean pedirDecisionHabilidad(String nombreDigimon) {
        System.out.print("¿Desea intentar activar la Digievolución para " + nombreDigimon + "? (true/false): ");
        while (!scanner.hasNextBoolean()) {
            System.out.print("Por favor ingrese true o false: ");
            scanner.next();
        }
        boolean decision = scanner.nextBoolean();
        scanner.nextLine(); // Limpiar buffer
        return decision;
    }

    public void mostrarMensaje (String mensaje) {
        System.out.println(mensaje);
    }

    public void cerrarScanner() {
        scanner.close();
    }
}