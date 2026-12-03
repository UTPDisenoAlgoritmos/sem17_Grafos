package pe.utp;

import java.util.Comparator;

// Un enlace no dirigido: sus extremos se guardan en orden canónico.
public record Arista(String origen, String destino, int costo) {
    public Arista {
        if (origen == null || destino == null || origen.isBlank() || destino.isBlank()
                || origen.equals(destino) || costo <= 0) {
            throw new IllegalArgumentException("Enlace inválido");
        }
        if (origen.compareTo(destino) > 0) {
            String temporal = origen;
            origen = destino;
            destino = temporal;
        }
    }
    // Desempate determinista por códigos de sede.
    public static final Comparator<Arista> POR_COSTO = Comparator
            .comparingInt(Arista::costo).thenComparing(Arista::origen)
            .thenComparing(Arista::destino);
    @Override public String toString() {
        return origen + "-" + destino + " (" + costo + ")";
    }
}