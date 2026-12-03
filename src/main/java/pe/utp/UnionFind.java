package pe.utp;

import java.util.*;

// Cada sede pertenece a un componente. La raíz identifica ese componente.
class UnionFind {
    private final Map<String, String> padre = new HashMap<>();
    private final Map<String, Integer> tamano = new HashMap<>();
    UnionFind(List<String> vertices) {
        for (String v : vertices) { padre.put(v, v); tamano.put(v, 1); }
    }
    String buscar(String v) {
        if (!padre.get(v).equals(v))
            padre.put(v, buscar(padre.get(v))); // Compresión de caminos.
        return padre.get(v);
    }
    boolean unir(String u, String v) {
        String a = buscar(u), b = buscar(v);
        if (a.equals(b)) return false; // Unirlos cerraría un ciclo.
        if (tamano.get(a) < tamano.get(b)) { String t = a; a = b; b = t; }
        padre.put(b, a); // El componente pequeño se une al grande.
        tamano.put(a, tamano.get(a) + tamano.get(b));
        return true;
    }
}