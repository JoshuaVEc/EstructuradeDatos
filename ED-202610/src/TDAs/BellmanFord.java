package TDAs;

import java.util.List;

public class BellmanFord {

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

    public static <V> boolean hasNegativeCycle(Graph<V, Integer> g, Vertex<V> src) {
        try {
            shortestPathLengths(g, src);
            return false;
        } catch (IllegalStateException e) {
            return true;
        }
    }

    public static <V> Map<Vertex<V>, Edge<Integer>> spTree(Graph<V, Integer> g, Vertex<V> s,
                                                           Map<Vertex<V>, Integer> d) {
        return ShortestPath.spTree(g, s, d);
    }

    public static <V> PositionalList<Edge<Integer>> constructShortestPath(Graph<V, Integer> g,
                                                                          Vertex<V> src, Vertex<V> dest,
                                                                          Map<Vertex<V>, Edge<Integer>> tree) {
        return ShortestPath.constructShortestPath(g, src, dest, tree);
    }

    public static <V> List<V> getShortestPathVertices(Graph<V, Integer> g,
                                                      Vertex<V> src, Vertex<V> dest,
                                                      Map<Vertex<V>, Edge<Integer>> tree) {
        return ShortestPath.getShortestPathVertices(g, src, dest, tree);
    }
}
