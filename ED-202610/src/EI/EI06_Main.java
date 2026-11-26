package EI;

public class EI06_Main {
    public static void main(String[] args) {
        EI06_ShortestPathModel model = new EI06_ShortestPathModel();
        EI06_ShortestPathView view = new EI06_ShortestPathView();
        EI06_ShortestPathController controller = new EI06_ShortestPathController(model, view);

        controller.start();
    }

    ///   PUNTO EXTRA BELLMAN-FORD
    ///  El algoritmo de Bellman-Ford calcula los caminos más cortos desde un vértice origen en grafos dirigidos ponderados, permitiendo aristas con pesos negativos donde Dijkstra falla. Su funcionamiento consiste en relajar todas
    ///   │ las aristas del grafo durante |V| - 1 iteraciones, garantizando encontrar las distancias mínimas óptimas si no existen ciclos negativos. Finalmente, realiza una iteración adicional de verificación: si alguna arista aún
    ///   │ puede reducir su distancia, detecta e informa la presencia de un ciclo de peso negativo. Su complejidad temporal es O(|V| · |E|).

    // Caso 1.a: Red de Entregas Urbanas (pesos positivos: minutos)
    //
    //                 (4 min)                    (5 min)                  (6 min)
    //   [Bodega Central] -----> [Estacion Norte] -------> [Estacion Valle] -----> [Terminal]
    //          |                       ^                     ^   |                    ^
    //          | (2 min)               | (1 min)     (8 min) |   | (2 min)            | (3 min)
    //          v                       |                     |   v                    |
    //   [Estacion Centro] -------------+---------------------+-> [Estacion Sur] ------+
    //                                  (10 min: Estacion Centro -> Estacion Sur)

    // Caso 1.b: Rutas de Vehiculo Electrico con Frenado Regenerativo (consumo neto en kWh)
    //
    //                (4 kWh)                   (3 kWh)                  (-2 kWh)
    //   [Estacion Base] -----> [Mirador Norte] -------> [Valle Alto] ----------> [Centro de Carga]
    //          |                      ^  \                  ^                         ^
    //          | (5 kWh)              |   \___(4 kWh)______|_________________________|
    //          v                      | (-3 kWh)            | (6 kWh)
    //   [Paso de Montana] ------------+---------------------+
    ///   PUNTO EXTRA BELLMAN-FORD
    ///  El algoritmo de Bellman-Ford calcula los caminos más cortos desde un vértice origen en grafos dirigidos ponderados, permitiendo aristas con pesos negativos donde Dijkstra falla. Su funcionamiento consiste en relajar todas
    ///   │ las aristas del grafo durante |V| - 1 iteraciones, garantizando encontrar las distancias mínimas óptimas si no existen ciclos negativos. Finalmente, realiza una iteración adicional de verificación: si alguna arista aún
    ///   │ puede reducir su distancia, detecta e informa la presencia de un ciclo de peso negativo. Su complejidad temporal es O(|V| · |E|).
}
