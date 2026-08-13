public class EfectoTipo {
    public static int calcularModificador(Tipo t1, Tipo t2) {
        if(t1 == Tipo.Fuego && t2 == Tipo.Planta) return 20;
        if(t1 == Tipo.Planta && t2 == Tipo.Agua) return 20;
        if(t1 == Tipo.Agua && t2 == Tipo.Electrico) return 20;
        if(t1 == Tipo.Electrico && t2 == Tipo.Fuego) return 20;

        if(t2 == Tipo.Fuego && t1 == Tipo.Planta) return -10;
        if(t2 == Tipo.Planta && t1 == Tipo.Agua) return -10;
        if(t2 == Tipo.Agua && t1 == Tipo.Electrico) return -10;
        if(t2 == Tipo.Electrico && t1 == Tipo.Fuego) return -10;

        return 0; //Neutro
    }
}