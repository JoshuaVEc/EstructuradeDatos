package TDAs;

import java.util.List;

/**
 * Implementación reutilizable del algoritmo de Bellman-Ford
 * para caminos más cortos con pesos enteros (incluyendo pesos negativos)
 * y detección de ciclos de peso negativo.
 */
public class BellmanFord {

    /**
     * Calcula las distancias más cortas desde {@code src} hacia todos los
     * vértices de {@code g} permitiendo aristas con ponderaciones negativas.
     *
     * @throws IllegalStateException si existe un ciclo de peso negativo alcanzable desde {@code src}
     */
    public static <V> Map<Vertex<V>, Integer> shortestPathLengths(Graph<V, Integer> g, Vertex<V> src) {
        Map<Vertex<V>, Integer> d = new ProbeHashMap<>();
        for (Vertex<V> v : g.vertices()) {
            if (v == src) {
                d.put(v, 0);
            } else {
                d.put(v, Integer.MAX_VALUE);
            }
        }

        int numVertices = g.numVertices();
        for (int i = 0; i < numVertices - 1; i++) {
            boolean updated = false;
            for (Vertex<V> u : g.vertices()) {
                Integer du = d.get(u);
                if (du == null || du.intValue() == Integer.MAX_VALUE) {
                    continue;
                }
                for (Edge<Integer> e : g.outgoingEdges(u)) {
                    Vertex<V> v = g.opposite(u, e);
                    Integer dv = d.get(v);
                    int wgt = e.getElement();
                    if (dv != null && du.intValue() + wgt < dv.intValue()) {
                        d.put(v, du.intValue() + wgt);
                        updated = true;
                    }
                }
            }
            if (!updated) {
                break;
            }
        }

        for (Vertex<V> u : g.vertices()) {
            Integer du = d.get(u);
            if (du == null || du.intValue() == Integer.MAX_VALUE) {
                continue;
            }
            for (Edge<Integer> e : g.outgoingEdges(u)) {
                Vertex<V> v = g.opposite(u, e);
                Integer dv = d.get(v);
                int wgt = e.getElement();
                if (dv != null && du.intValue() + wgt < dv.intValue()) {
                    throw new IllegalStateException(
                            "El grafo contiene un ciclo de peso negativo alcanzable desde el origen."
                    );
                }
            }
        }

        return d;
    }

    /**
     * Verifica si el grafo {@code g} contiene un ciclo de peso negativo
     * alcanzable desde el vértice origen {@code src}.
     */
    public static <V> boolean hasNegativeCycle(Graph<V, Integer> g, Vertex<V> src) {
        try {
            shortestPathLengths(g, src);
            return false;
        } catch (IllegalStateException e) {
            return true;
        }
    }

    /**
     * Reconstruye el árbol de caminos mínimos con raíz en {@code s},
     * dado el mapa de distancias {@code d}.
     */
    public static <V> Map<Vertex<V>, Edge<Integer>> spTree(Graph<V, Integer> g, Vertex<V> s,
                                                           Map<Vertex<V>, Integer> d) {
        return ShortestPath.spTree(g, s, d);
    }

    /**
     * Reconstruye la secuencia ordenada de aristas del camino más corto
     * desde {@code src} hasta {@code dest} usando el árbol {@code tree}.
     */
    public static <V> PositionalList<Edge<Integer>> constructShortestPath(Graph<V, Integer> g,
                                                                          Vertex<V> src, Vertex<V> dest,
                                                                          Map<Vertex<V>, Edge<Integer>> tree) {
        return ShortestPath.constructShortestPath(g, src, dest, tree);
    }

    /**
     * Devuelve la secuencia ordenada de elementos de vértices desde {@code src}
     * hasta {@code dest} utilizando el árbol de caminos mínimos {@code tree}.
     */
    public static <V> List<V> getShortestPathVertices(Graph<V, Integer> g,
                                                      Vertex<V> src, Vertex<V> dest,
                                                      Map<Vertex<V>, Edge<Integer>> tree) {
        return ShortestPath.getShortestPathVertices(g, src, dest, tree);
    }
}
