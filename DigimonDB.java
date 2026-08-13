import java.util.ArrayList;
import java.util.List;

public class DigimonDB {
    private List<Digimon> digimons;

    public DigimonDB() {
        digimons = new ArrayList();
        digimons.add(new Digimon("Agumon", Tipo.Fuego, 55, 30, 40, "+20 Ataque"));
        digimons.add(new Digimon("Palmon", Tipo.Planta, 48, 35, 50, "+15 Defensa"));
        digimons.add(new Digimon("Gabumon", Tipo.Agua, 50, 32, 45, "+25 Ataque"));
        digimons.add(new Digimon("Electromon", Tipo.Electrico, 53, 28, 35, "+30 Ataque"));
        digimons.add(new Digimon("Biyomon", Tipo.Fuego, 49, 30, 50, "+20 Ataque"));
        digimons.add(new Digimon("Tentomon", Tipo.Planta, 45, 38, 40, "+20 Defensa"));
    }

    public List<Digimon> getDigimons() {
        return digimons;
    }
}