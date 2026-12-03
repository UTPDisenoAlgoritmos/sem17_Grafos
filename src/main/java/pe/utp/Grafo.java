package pe.utp;

import java.util.*;
import java.nio.file.*;
import java.io.IOException;

// Las sedes se declaran por separado para detectar incluso sedes aisladas.
public record Grafo(List<String> vertices, List<Arista> aristas) {
    public Grafo {
        vertices = List.copyOf(vertices);
        aristas = List.copyOf(aristas);
        Set<String> ids = new HashSet<>(vertices);
        if (vertices.isEmpty() || ids.size() != vertices.size())
            throw new IllegalArgumentException("Lista de sedes inválida");
        Set<List<String>> pares = new HashSet<>();
        for (Arista a : aristas) {
            if (!ids.contains(a.origen()) || !ids.contains(a.destino()))
                throw new IllegalArgumentException("Sede desconocida: " + a);
            if (!pares.add(List.of(a.origen(), a.destino())))
                throw new IllegalArgumentException("Enlace duplicado: " + a);
        }
    }
    public static Grafo leerCsv(Path ruta, List<String> sedes) throws IOException {
        List<String> lineas = Files.readAllLines(ruta);
        if (lineas.isEmpty() || !lineas.get(0).trim().equals("origen,destino,costo"))
            throw new IllegalArgumentException("Cabecera CSV incorrecta");
        List<Arista> enlaces = new ArrayList<>();
        for (int i = 1; i < lineas.size(); i++) {
            if (lineas.get(i).isBlank()) continue;
            String[] campos = lineas.get(i).split(",", -1);
            if (campos.length != 3) throw new IllegalArgumentException("Fila " + (i+1));
            enlaces.add(new Arista(campos[0].trim(), campos[1].trim(),
                    Integer.parseInt(campos[2].trim())));
        }
        return new Grafo(sedes, enlaces);
    }
}