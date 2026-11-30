package TDAs;

import java.util.ArrayList;
import java.util.List;

public class ShortestPath {

    public static <V> Map<Vertex<V>, Integer> shortestPathLengths(Graph<V, Integer> g, Vertex<V> src) {
        Map<Vertex<V>, Integer> d = new ProbeHashMap<>();
        Map<Vertex<V>, Integer> cloud = new ProbeHashMap<>();
        AdaptablePriorityQueue<Integer, Vertex<V>> pq = new HeapAdaptablePriorityQueue<>();
        Map<Vertex<V>, Entry<Integer, Vertex<V>>> pqTokens = new ProbeHashMap<>();

        for (Vertex<V> v : g.vertices()) {
            if (v == src) {
                d.put(v, 0);
            } else {
                d.put(v, Integer.MAX_VALUE);
            }
            pqTokens.put(v, pq.insert(d.get(v), v));
        }

        while (!pq.isEmpty()) {
            Entry<Integer, Vertex<V>> entry = pq.removeMin();
            int key = entry.getKey();
            Vertex<V> u = entry.getValue();
            cloud.put(u, key);
            pqTokens.remove(u);
            for (Edge<Integer> e : g.outgoingEdges(u)) {
                Vertex<V> v = g.opposite(u, e);
                if (cloud.get(v) == null) {
                    int wgt = e.getElement();
                    if (key != Integer.MAX_VALUE && key + wgt < d.get(v)) {
                        d.put(v, key + wgt);
                        pq.replaceKey(pqTokens.get(v), d.get(v));
                    }
                }
            }
        }
        return cloud;
    }

    public static <V> Map<Vertex<V>, Edge<Integer>> spTree(Graph<V, Integer> g, Vertex<V> s,
                                                           Map<Vertex<V>, Integer> d) {
        Map<Vertex<V>, Edge<Integer>> tree = new ProbeHashMap<>();
        for (Vertex<V> v : d.keySet()) {
            if (v != s) {
                for (Edge<Integer> e : g.incomingEdges(v)) {
                    Vertex<V> u = g.opposite(v, e);
                    int wgt = e.getElement();
                    Integer du = d.get(u);
                    Integer dv = d.get(v);
                    if (du != null && dv != null && du.intValue() != Integer.MAX_VALUE
                            && dv.intValue() == du.intValue() + wgt) {
                        tree.put(v, e);
                        break;
                    }
                }
            }
        }
        return tree;
    }

    public static <V> PositionalList<Edge<Integer>> constructShortestPath(Graph<V, Integer> g,
                                                                          Vertex<V> src, Vertex<V> dest,
                                                                          Map<Vertex<V>, Edge<Integer>> tree) {
        return GraphAlgorithms.constructPath(g, src, dest, tree);
    }

    public static <V> List<V> getShortestPathVertices(Graph<V, Integer> g,
                                                      Vertex<V> src, Vertex<V> dest,
                                                      Map<Vertex<V>, Edge<Integer>> tree) {
        List<V> path = new ArrayList<>();
        if (dest == src) {
            path.add(src.getElement());
            return path;
        }
        if (tree.get(dest) == null) {
            return path;
        }
        PositionalList<Edge<Integer>> edgePath = constructShortestPath(g, src, dest, tree);
        path.add(src.getElement());
        Vertex<V> walk = src;
        for (Edge<Integer> edge : edgePath) {
            walk = g.opposite(walk, edge);
            path.add(walk.getElement());
        }
        return path;
    }
}
