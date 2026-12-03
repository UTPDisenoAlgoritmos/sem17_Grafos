package pe.utp;

import java.util.*;

public class Kruskal {
    public static Resultado resolver(Grafo g) {
        List<Arista> ordenadas = new ArrayList<>(g.aristas());
        ordenadas.sort(Arista.POR_COSTO); // Orden global de menor a mayor.
        UnionFind componentes = new UnionFind(g.vertices());
        List<Arista> elegidas = new ArrayList<>();
        List<String> pasos = new ArrayList<>();
        long total = 0, inspecciones = 0;
        for (Arista a : ordenadas) {
            if (elegidas.size() == g.vertices().size() - 1) break;
            inspecciones++;
            if (componentes.unir(a.origen(), a.destino())) {
                elegidas.add(a);
                total += a.costo();
                pasos.add("Aceptar " + a + " | costo=" + total);
            } else {
                pasos.add("Descartar " + a + " | forma ciclo");
            }
        }
        if (elegidas.size() != g.vertices().size() - 1)
            throw new IllegalStateException("Red desconectada");
        return new Resultado(elegidas, total, inspecciones, pasos);
    }
}