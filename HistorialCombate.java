import java.util.ArrayList;
import java.util.List;

public class HistorialCombate {
    private List<String> registroEventos;

    public HistorialCombate() {
        registroEventos = new ArrayList<>();
    }

    public void agregarEvento(String evento) {
        registroEventos.add(evento);
    }

    public String obtenerHistorialCompleto() {
        StringBuilder sb = new StringBuilder();
        for (String evento : registroEventos) {
            sb.append("- ").append(evento).append("\n");
        }
        return sb.toString();
    }
}