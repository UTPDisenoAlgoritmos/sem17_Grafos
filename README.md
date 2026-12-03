# RedAndina | Prim y Kruskal

## Ejecutar (Java 17 y Maven 3.9 recomendado)

Desde la carpeta raíz del proyecto:

```bash
mvn clean test
mvn package
java -jar target/grafos-mst-1.0.0.jar datos/enlaces.csv A
```
Sin segundo argumento, el programa pide la sede inicial. No requiere dependencias en tiempo de ejecución. Maven descarga las dependencias de pruebas en el primer uso. Los datos son ficticios.

## Arquitectura y orden recomendado para enseñar

```mermaid
flowchart LR
 CSV[CSV] --> Grafo
 App --> Grafo
 App --> Prim
 App --> Kruskal
 Grafo --> Arista
 Kruskal --> UnionFind
 Prim --> Resultado
 Kruskal --> Resultado
```

1. **Arista**: record que guarda extremos y costo, valida y normaliza el orden; el comparador resuelve empates.
2. **Grafo**: lista de sedes y enlaces. `leerCsv` interpreta la cabecera y convierte el costo a entero. Declara las sedes aparte para detectar nodos aislados.
3. **Prim**: `visitados` define el corte; `u != v` exige exactamente un extremo visitado; `mejor` conserva la arista más barata; después agrega el nuevo nodo y suma el costo. Recorre toda la lista en cada vuelta: O(VE) tiempo, bajo supuesto de acceso promedio O(1) al conjunto.
4. **UnionFind**: `buscar` devuelve la raíz; `unir` retorna falso cuando ambas raíces coinciden, o une el componente menor al mayor. Compresión de caminos + unión por tamaño.
5. **Kruskal**: copia y ordena las aristas, prueba `unir` y acepta solo si conecta componentes distintos. Se detiene con V−1 aristas. Complejidad O(E log E) en grafo conexo, considerando ordenación y Union-Find amortizado.
6. **Resultado**: estructura inmutable que facilita reportar y comprobar aristas, costos y trazas.
7. **App**: lee parámetros, ejecuta los algoritmos y muestra resultados. `inspecciones` no incluye comparaciones de ordenamiento ni trabajo interno de Union-Find; no equivale al tiempo de ejecución.
8. **MstTest**: pruebas JUnit de costo, número de enlaces, conectividad, empates, entrada inválida y un único vértice.

## Solución docente

Prim desde A: AC(2), BC(1), BD(5), DE(2), EF(3). Kruskal: BC(1), AC(2), DE(2), EF(3), descartar AB(4), BD(5). Ambos: 13 miles de soles, 5 aristas. Instalar todo cuesta 48; ahorro 35 (72.92%); presupuesto 15; saldo 2. La solución es un árbol, no una red resiliente.

Variante autónoma B-D=9: ambos deben obtener 15 (BC, AC, DE, EF, BE), presupuesto exacto. Si se eliminan DF y EF, F queda aislada y ambos algoritmos rechazan el grafo.

## Alcance
CSV sencillo, sin campos entrecomillados. Costos enteros positivos por la naturaleza del caso; matemáticamente un MST también admite pesos negativos. Para más sedes, editar la lista en App o extender la lectura de vértices. La traza agrega memoria adicional. El Prim deliberadamente escanea toda la lista para facilitar la explicación; no utiliza heap.

## Verificación realizada

Código principal compilado con javac --release 17 y ejecutado con OpenJDK 21. Se verificaron los seis orígenes, el caso modificado, la desconexión, un solo vértice y empates mediante un comprobador independiente. Maven no está instalado en el entorno de generación; las pruebas JUnit incluidas deben ejecutarse localmente con mvn clean test.
