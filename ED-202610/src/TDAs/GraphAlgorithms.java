package TDAs;


import java.util.Set;
import java.util.HashSet;

public class GraphAlgorithms {

    /** Performs depth-first search of Graph g starting at Vertex u (Code Fragment 14.5). */
    public static <V, E> void DFS(Graph<V, E> g, Vertex<V> u,
                                  Set<Vertex<V>> known, Map<Vertex<V>, Edge<E>> forest) {
        known.add(u); // u has been discovered
        for (Edge<E> e : g.outgoingEdges(u)) { // for every outgoing edge from u
            Vertex<V> v = g.opposite(u, e);
            if (!known.contains(v)) {
                forest.put(v, e); // e is the tree edge that discovered v
                DFS(g, v, known, forest); // recursively explore from v
            }
        }
    }

    /** Returns an ordered list of edges comprising the directed path from u to v (Code Fragment 14.6). */
    public static <V, E> PositionalList<Edge<E>> constructPath(Graph<V, E> g, Vertex<V> u, Vertex<V> v,
                                                               Map<Vertex<V>, Edge<E>> forest) {
        PositionalList<Edge<E>> path = new LinkedPositionalList<>();
        if (forest.get(v) != null) { // v was discovered during the search
            Vertex<V> walk = v; // we construct the path from back to front
            while (walk != u) {
                Edge<E> edge = forest.get(walk);
                path.addFirst(edge); // add edge to *front* of path
                walk = g.opposite(walk, edge); // repeat with opposite endpoint
            }
        }
        return path;
    }

    /** Performs DFS for the entire graph and returns the DFS forest as a map (Code Fragment 14.7). */
    public static <V, E> Map<Vertex<V>, Edge<E>> DFSComplete(Graph<V, E> g) {
        Set<Vertex<V>> known = new HashSet<>();
        Map<Vertex<V>, Edge<E>> forest = new ProbeHashMap<>();
        for (Vertex<V> u : g.vertices())
            if (!known.contains(u))
                DFS(g, u, known, forest); // (re)start the DFS process at u
        return forest;
    }

    /** Performs breadth-first search of Graph g starting at Vertex s (Code Fragment 14.8). */
    public static <V, E> void BFS(Graph<V, E> g, Vertex<V> s,
                                  Set<Vertex<V>> known, Map<Vertex<V>, Edge<E>> forest) {
        PositionalList<Vertex<V>> level = new LinkedPositionalList<>();
        known.add(s);
        level.addLast(s); // first level includes only s
        while (!level.isEmpty()) {
            PositionalList<Vertex<V>> nextLevel = new LinkedPositionalList<>();
            for (Vertex<V> u : level)
                for (Edge<E> e : g.outgoingEdges(u)) {
                    Vertex<V> v = g.opposite(u, e);
                    if (!known.contains(v)) {
                        known.add(v);
                        forest.put(v, e); // e is the tree edge that discovered v
                        nextLevel.addLast(v); // v will be further considered in next pass
                    }
                }
            level = nextLevel; // relabel 'next' level to become the current
        }
    }

    /** Performs breadth-first search for the entire graph and returns the BFS forest as a map. */
    public static <V, E> Map<Vertex<V>, Edge<E>> BFSComplete(Graph<V, E> g) {
        Set<Vertex<V>> known = new HashSet<>();
        Map<Vertex<V>, Edge<E>> forest = new ProbeHashMap<>();
        for (Vertex<V> u : g.vertices())
            if (!known.contains(u))
                BFS(g, u, known, forest);
        return forest;
    }

    /** Converts graph g into its transitive closure (Code Fragment 14.9). */
    public static <V, E> void transitiveClosure(Graph<V, E> g) {
        for (Vertex<V> k : g.vertices())
            for (Vertex<V> i : g.vertices())
                // verify that edge (i,k) exists in the partial closure
                if (i != k && g.getEdge(i, k) != null)
                    for (Vertex<V> j : g.vertices())
                        // verify that edge (k,j) exists in the partial closure
                        if (i != j && j != k && g.getEdge(k, j) != null)
                            // if (i,j) not yet included, add it to the closure
                            if (g.getEdge(i, j) == null)
                                g.insertEdge(i, j, null);
    }

    /** Returns a list of vertices of directed acyclic graph g in topological order (Code Fragment 14.10). */
    public static <V, E> PositionalList<Vertex<V>> topologicalSort(Graph<V, E> g) {
        // list of vertices placed in topological order
        PositionalList<Vertex<V>> topo = new LinkedPositionalList<>();
        // container of vertices that have no remaining constraints
        Stack<Vertex<V>> ready = new LinkedStack<>();
        // map keeping track of remaining in-degree for each vertex
        Map<Vertex<V>, Integer> inCount = new ProbeHashMap<>();
        for (Vertex<V> u : g.vertices()) {
            inCount.put(u, g.inDegree(u)); // initialize with actual in-degree
            if (inCount.get(u) == 0)       // if u has no incoming edges,
                ready.push(u);             // it is free of constraints
        }
        while (!ready.isEmpty()) {
            Vertex<V> u = ready.pop();
            topo.addLast(u);
            for (Edge<E> e : g.outgoingEdges(u)) { // consider all outgoing neighbors of u
                Vertex<V> v = g.opposite(u, e);
                inCount.put(v, inCount.get(v) - 1); // v has one less constraint without u
                if (inCount.get(v) == 0)
                    ready.push(v);
            }
        }
        return topo;
    }

    /** Returns true if directed graph g is strongly connected. */
    public static <V, E> boolean isStronglyConnected(Graph<V, E> g) {
        if (g.numVertices() == 0) {
            return true;
        }
        Vertex<V> start = g.vertices().iterator().next();
        Set<Vertex<V>> known = new HashSet<>();
        Map<Vertex<V>, Edge<E>> forest = new ProbeHashMap<>();
        DFS(g, start, known, forest);
        if (known.size() != g.numVertices()) {
            return false;
        }

        // Build G' with all edges reversed
        Graph<V, E> reversed = new AdjacencyMapGraph<>(true);
        Map<Vertex<V>, Vertex<V>> vertexMap = new ProbeHashMap<>();
        for (Vertex<V> u : g.vertices()) {
            vertexMap.put(u, reversed.insertVertex(u.getElement()));
        }
        for (Edge<E> e : g.edges()) {
            Vertex<V>[] endpoints = g.endVertices(e);
            reversed.insertEdge(vertexMap.get(endpoints[1]), vertexMap.get(endpoints[0]), e.getElement());
        }

        Set<Vertex<V>> knownRev = new HashSet<>();
        Map<Vertex<V>, Edge<E>> forestRev = new ProbeHashMap<>();
        DFS(reversed, vertexMap.get(start), knownRev, forestRev);
        return knownRev.size() == reversed.numVertices();
    }

    /** Computes shortest-path distances from src in a weighted DAG using topological ordering. */
    public static <V> Map<Vertex<V>, Integer> dagShortestPathLengths(Graph<V, Integer> g, Vertex<V> src) {
        PositionalList<Vertex<V>> topo = topologicalSort(g);
        if (topo.size() != g.numVertices()) {
            throw new IllegalArgumentException("El grafo contiene un ciclo y no es un DAG.");
        }
        Map<Vertex<V>, Integer> d = new ProbeHashMap<>();
        for (Vertex<V> v : g.vertices()) {
            d.put(v, (v == src) ? 0 : Integer.MAX_VALUE);
        }
        for (Vertex<V> u : topo) {
            int du = d.get(u);
            if (du == Integer.MAX_VALUE) {
                continue;
            }
            for (Edge<Integer> e : g.outgoingEdges(u)) {
                Vertex<V> v = g.opposite(u, e);
                int wgt = e.getElement();
                if (du + wgt < d.get(v)) {
                    d.put(v, du + wgt);
                }
            }
        }
        return d;
    }

    public static <V> Map<Vertex<V>, Integer> shortestPathLengths(Graph<V, Integer> g, Vertex<V> src) {
        return ShortestPath.shortestPathLengths(g, src);
    }

    public static <V> Map<Vertex<V>, Edge<Integer>> spTree(Graph<V, Integer> g, Vertex<V> s,
                                                           Map<Vertex<V>, Integer> d) {
        return ShortestPath.spTree(g, s, d);
    }
}