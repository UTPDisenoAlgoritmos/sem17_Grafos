package pe.utp;

import java.nio.file.Path;
import java.util.*;

public class App {
    public static void main(String[] args) {
        try {
            // Primer argumento opcional: archivo CSV; segundo: sede inicial.
            Path ruta = Path.of(args.length > 0 ? args[0] : "datos/enlaces.csv");
            List<String> sedes = List.of("A", "B", "C", "D", "E", "F");
            Grafo g = Grafo.leerCsv(ruta, sedes);
            String inicio;
            if (args.length > 1) inicio = args[1].trim().toUpperCase(Locale.ROOT);
            else {
                System.out.print("Sede inicial de Prim (A-F): ");
                Scanner teclado = new Scanner(System.in);
                inicio = teclado.hasNextLine() ? teclado.nextLine().trim().toUpperCase(Locale.ROOT) : "A";
                if (inicio.isEmpty()) inicio = "A";
            }
            Resultado p = Prim.resolver(g, inicio);
            Resultado k = Kruskal.resolver(g);
            mostrar("PRIM", p); mostrar("KRUSKAL", k);
            long costoTodos = g.aristas().stream().mapToLong(Arista::costo).sum();
            long presupuesto = 15;
            System.out.println("Costos iguales: " + (p.costoTotal() == k.costoTotal()));
            System.out.printf("Todos los enlaces: %d | ahorro: %d | presupuesto: %d%n",
                    costoTodos, costoTodos - p.costoTotal(), presupuesto);
            System.out.println(p.costoTotal() <= presupuesto ? "Dentro del presupuesto" : "Excede el presupuesto");
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }
    static void mostrar(String nombre, Resultado r) {
        System.out.println("\n=== " + nombre + " (costos en miles de soles) ===");
        for (String paso : r.pasos()) System.out.println(paso);
        System.out.println("Aristas: " + r.elegidas());
        System.out.println("Cantidad: " + r.elegidas().size() + " | costo: " + r.costoTotal()
                + " | inspecciones: " + r.inspecciones());
    }
}