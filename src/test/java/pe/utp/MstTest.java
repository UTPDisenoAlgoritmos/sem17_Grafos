package pe.utp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.Path;
import java.util.*;

class MstTest {
    Grafo base() throws Exception {
        return Grafo.leerCsv(Path.of("datos/enlaces.csv"), List.of("A","B","C","D","E","F"));
    }
    @Test void primObtieneCostoMinimoDesdeTodasLasSedes() throws Exception {
        Grafo g = base();
        for (String v : g.vertices()) {
            Resultado r = Prim.resolver(g, v);
            assertEquals(13, r.costoTotal()); assertEquals(5, r.elegidas().size());
        }
    }
    @Test void kruskalObtieneCostoMinimo() throws Exception {
        Resultado r = Kruskal.resolver(base());
        assertEquals(13, r.costoTotal()); assertEquals(5, r.elegidas().size());
    }
    @Test void redDesconectada() {
        Grafo g = new Grafo(List.of("A","B","C"), List.of(new Arista("A","B",2)));
        assertThrows(IllegalStateException.class, () -> Prim.resolver(g,"A"));
        assertThrows(IllegalStateException.class, () -> Kruskal.resolver(g));
    }
    @Test void unSoloVertice() {
        Grafo g = new Grafo(List.of("A"), List.of());
        assertEquals(0, Prim.resolver(g,"A").costoTotal());
        assertEquals(0, Kruskal.resolver(g).costoTotal());
    }
    @Test void empatePuedeTenerVariasSoluciones() {
        Grafo g = new Grafo(List.of("A","B","C"), List.of(new Arista("A","B",1),
                new Arista("B","C",1),new Arista("A","C",1)));
        assertEquals(2, Prim.resolver(g,"C").costoTotal());
        assertEquals(2, Kruskal.resolver(g).costoTotal());
    }
    @Test void validaEntradas() {
        assertThrows(IllegalArgumentException.class, () -> new Arista("A","A",1));
        assertThrows(IllegalArgumentException.class, () -> new Arista("A","B",0));
        assertThrows(IllegalArgumentException.class, () -> new Grafo(List.of("A","B"),
                List.of(new Arista("A","B",2),new Arista("B","A",3))));
    }
}