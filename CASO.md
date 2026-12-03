# Caso práctico: RedAndina Servicios

La empresa RedAndina Servicios necesita conectar seis sedes mediante enlaces bidireccionales de fibra óptica para centralizar sus aplicaciones, respaldos y comunicaciones. Actualmente, cada sede opera con servicios independientes y la gerencia desea reducir los costos de instalación sin dejar ningún establecimiento aislado. El área de infraestructura ha identificado diez enlaces técnicamente viables y ha estimado sus costos en miles de soles. Cada enlace conecta dos sedes y puede utilizarse en ambos sentidos.

El presupuesto disponible para implementar la primera etapa asciende a quince mil soles. La gerencia solicita una propuesta que garantice conectividad entre todas las sedes, minimice la suma de los costos seleccionados y evite enlaces redundantes. No se requiere tolerancia a fallas en esta etapa; dicha necesidad deberá analizarse posteriormente, porque la pérdida de un enlace del árbol podría interrumpir la comunicación.

El equipo de desarrollo construirá una aplicación de consola utilizando Java y Maven. La aplicación leerá los enlaces desde un archivo CSV, representará la red mediante un grafo no dirigido ponderado y ejecutará los algoritmos de Prim y Kruskal. El usuario podrá elegir la sede inicial de Prim. Ambos algoritmos deberán mostrar las aristas seleccionadas, el costo acumulado, las decisiones relevantes y el costo final. También deberán detectar una red desconectada.

Finalmente, los estudiantes compararán los resultados, verificarán que existan exactamente cinco enlaces, calcularán el ahorro respecto de instalar todas las conexiones disponibles y determinarán si cumplen el presupuesto. Mediante pruebas unitarias, validarán el resultado esperado y justificarán por qué ambos métodos obtienen costos mínimos equivalentes.

## Diccionario de datos

| Campo | Tipo | Regla / descripción | Ejemplo |
|---|---|---|---|
| origen | String | Código de sede A–F, primer extremo | A |
| destino | String | Código de sede A–F, diferente del origen | C |
| costo | int | Miles de soles, entero positivo | 2 |
| inicio | String | Parámetro de Prim, código A–F | A |
| costoTotal | long | Suma de costos elegidos, miles de soles | 13 |
| presupuesto | long | Límite de instalación, miles de soles | 15 |
| inspecciones | long | Aristas examinadas por el algoritmo; no incluye ordenación | 50 |

Sedes: A=Central, B=Comercial, C=Operaciones, D=Logística, E=Soporte, F=Almacén. CSV sin comillas ni separadores dentro de los campos.

## Actividad autónoma
1. Cambiar el costo B,D de 5 a 9 en una copia del CSV.
2. Predecir manualmente Prim desde F y Kruskal.
3. Ejecutar ambos, comparar el costo y justificar el presupuesto.
4. Eliminar todos los enlaces incidentes a F y verificar el rechazo de una red desconectada.
5. Entregar trazas, capturas, costo total y explicación individual.
