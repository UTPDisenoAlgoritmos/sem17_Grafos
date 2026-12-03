package pe.utp;

import java.util.*;

public class Prim {
    public static Resultado resolver(Grafo g, String inicio) {
        if (!g.vertices().contains(inicio))
            throw new IllegalArgumentException("Sede inicial desconocida");
        Set<String> visitados = new LinkedHashSet<>();
        List<Arista> elegidas = new ArrayList<>();
        List<String> pasos = new ArrayList<>();
        long total = 0, inspecciones = 0;
        visitados.add(inicio); // Comenzamos con un árbol de un solo nodo.

        while (visitados.size() < g.vertices().size()) {
            Arista mejor = null;
            // Buscamos la arista mínima que cruza el corte visitados/no visitados.
            for (Arista a : g.aristas()) {
                inspecciones++;
                boolean u = visitados.contains(a.origen());
                boolean v = visitados.contains(a.destino());
                if (u != v && (mejor == null || Arista.POR_COSTO.compare(a, mejor) < 0))
                    mejor = a;
            }
            if (mejor == null) throw new IllegalStateException("Red desconectada");
            // Uno de los extremos ya está visitado; el otro se incorpora.
            visitados.add(mejor.origen());
            visitados.add(mejor.destino());
            elegidas.add(mejor);
            total += mejor.costo();
            pasos.add("Elegir " + mejor + " | visitados=" + visitados + " | costo=" + total);
        }
        return new Resultado(elegidas, total, inspecciones, pasos);
    }
}