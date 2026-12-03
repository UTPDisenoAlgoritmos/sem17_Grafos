package pe.utp;

import java.util.List;

// Se devuelve la solución y su traza para poder explicarla y probarla.
public record Resultado(List<Arista> elegidas, long costoTotal,
                        long inspecciones, List<String> pasos) {
    public Resultado {
        elegidas = List.copyOf(elegidas);
        pasos = List.copyOf(pasos);
    }
}