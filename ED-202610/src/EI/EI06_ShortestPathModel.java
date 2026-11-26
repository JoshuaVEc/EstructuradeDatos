package EI;

import TDAs.AdjacencyMapGraph;
import TDAs.BellmanFord;
import TDAs.Edge;
import TDAs.Graph;
import TDAs.Map;
import TDAs.ShortestPath;
import TDAs.Vertex;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class EI06_ShortestPathModel {

    public static class PathResult {
        private final String vertexName;
        private final int distance;
        private final boolean reachable;
        private final List<String> path;

        public PathResult(String vertexName, int distance, boolean reachable, List<String> path) {
            this.vertexName = vertexName;
            this.distance = distance;
            this.reachable = reachable;
            this.path = Collections.unmodifiableList(new ArrayList<>(path));
        }

        public String getVertexName() {
            return vertexName;
        }

        public int getDistance() {
            return distance;
        }

        public boolean isReachable() {
            return reachable;
        }

        public List<String> getPath() {
            return path;
        }
    }

    private final Graph<String, Integer> deliveryGraph;
    private Vertex<String> deliveryStart;

    private final Graph<String, Integer> evGraph;
    private Vertex<String> evStart;

    public EI06_ShortestPathModel() {
        this.deliveryGraph = new AdjacencyMapGraph<>(true);
        this.evGraph = new AdjacencyMapGraph<>(true);
        buildDeliveryGraph();
        buildEvGraph();
    }

    private void buildDeliveryGraph() {
        Vertex<String> bodega = deliveryGraph.insertVertex("Bodega Central");
        Vertex<String> norte = deliveryGraph.insertVertex("Estacion Norte");
        Vertex<String> centro = deliveryGraph.insertVertex("Estacion Centro");
        Vertex<String> valle = deliveryGraph.insertVertex("Estacion Valle");
        Vertex<String> sur = deliveryGraph.insertVertex("Estacion Sur");
        Vertex<String> terminal = deliveryGraph.insertVertex("Terminal");

        deliveryStart = bodega;

        deliveryGraph.insertEdge(bodega, norte, 4);
        deliveryGraph.insertEdge(bodega, centro, 2);
        deliveryGraph.insertEdge(centro, norte, 1);
        deliveryGraph.insertEdge(norte, valle, 5);
        deliveryGraph.insertEdge(centro, valle, 8);
        deliveryGraph.insertEdge(centro, sur, 10);
        deliveryGraph.insertEdge(valle, sur, 2);
        deliveryGraph.insertEdge(valle, terminal, 6);
        deliveryGraph.insertEdge(sur, terminal, 3);
    }

    private void buildEvGraph() {
        Vertex<String> base = evGraph.insertVertex("Estacion Base");
        Vertex<String> mirador = evGraph.insertVertex("Mirador Norte");
        Vertex<String> paso = evGraph.insertVertex("Paso de Montana");
        Vertex<String> valle = evGraph.insertVertex("Valle Alto");
        Vertex<String> carga = evGraph.insertVertex("Centro de Carga");

        evStart = base;

        evGraph.insertEdge(base, mirador, 4);
        evGraph.insertEdge(base, paso, 5);
        evGraph.insertEdge(mirador, valle, 3);
        evGraph.insertEdge(paso, mirador, -3);
        evGraph.insertEdge(paso, valle, 6);
        evGraph.insertEdge(valle, carga, -2);
        evGraph.insertEdge(mirador, carga, 4);
    }

    public Graph<String, Integer> getDeliveryGraph() {
        return deliveryGraph;
    }

    public Vertex<String> getDeliveryStart() {
        return deliveryStart;
    }

    public Graph<String, Integer> getEvGraph() {
        return evGraph;
    }

    public Vertex<String> getEvStart() {
        return evStart;
    }

    public List<String> getGraphTopology(Graph<String, Integer> graph, String unit) {
        List<String> lines = new ArrayList<>();
        for (Vertex<String> v : graph.vertices()) {
            StringBuilder sb = new StringBuilder();
            sb.append("[").append(v.getElement()).append("] -> ");
            if (graph.outDegree(v) == 0) {
                sb.append("Sin rutas salientes");
            } else {
                boolean first = true;
                for (Edge<Integer> e : graph.outgoingEdges(v)) {
                    if (!first) {
                        sb.append(" | ");
                    }
                    Vertex<String> dest = graph.opposite(v, e);
                    sb.append(dest.getElement()).append(" (").append(e.getElement()).append(" ").append(unit).append(")");
                    first = false;
                }
            }
            lines.add(sb.toString());
        }
        return lines;
    }

    public List<String> getDeliveryGraphDiagram() {
        List<String> diagram = new ArrayList<>();
        diagram.add("                (4 min)                    (5 min)                  (6 min)");
        diagram.add("  [Bodega Central] -----> [Estacion Norte] -------> [Estacion Valle] -----> [Terminal]");
        diagram.add("         |                       ^                     ^   |                    ^");
        diagram.add("         | (2 min)               | (1 min)     (8 min) |   | (2 min)            | (3 min)");
        diagram.add("         v                       |                     |   v                    |");
        diagram.add("  [Estacion Centro] -------------+---------------------+-> [Estacion Sur] ------+");
        diagram.add("                                 (10 min: Estacion Centro -> Estacion Sur)");
        return diagram;
    }

    public List<String> getEvGraphDiagram() {
        List<String> diagram = new ArrayList<>();
        diagram.add("               (4 kWh)                   (3 kWh)                  (-2 kWh)");
        diagram.add("  [Estacion Base] -----> [Mirador Norte] -------> [Valle Alto] ----------> [Centro de Carga]");
        diagram.add("         |                      ^  \\                  ^                         ^");
        diagram.add("         | (5 kWh)              |   \\___(4 kWh)______|_________________________|");
        diagram.add("         v                      | (-3 kWh)            | (6 kWh)");
        diagram.add("  [Paso de Montana] ------------+---------------------+");
        return diagram;
    }

    public List<PathResult> executeShortestPath(Graph<String, Integer> graph, Vertex<String> start) {
        Map<Vertex<String>, Integer> distances = ShortestPath.shortestPathLengths(graph, start);
        Map<Vertex<String>, Edge<Integer>> tree = ShortestPath.spTree(graph, start, distances);
        return buildPathResults(graph, start, distances, tree);
    }

    public List<PathResult> executeBellmanFord(Graph<String, Integer> graph, Vertex<String> start) {
        Map<Vertex<String>, Integer> distances = BellmanFord.shortestPathLengths(graph, start);
        Map<Vertex<String>, Edge<Integer>> tree = BellmanFord.spTree(graph, start, distances);
        return buildPathResults(graph, start, distances, tree);
    }

    private List<PathResult> buildPathResults(Graph<String, Integer> graph, Vertex<String> start,
                                              Map<Vertex<String>, Integer> distances,
                                              Map<Vertex<String>, Edge<Integer>> tree) {
        List<PathResult> results = new ArrayList<>();
        for (Vertex<String> v : graph.vertices()) {
            if (v == start) {
                List<String> path = new ArrayList<>();
                path.add(start.getElement());
                results.add(new PathResult(v.getElement(), 0, true, path));
                continue;
            }

            Integer dist = distances.get(v);
            if (dist == null || dist.intValue() == Integer.MAX_VALUE) {
                results.add(new PathResult(v.getElement(), Integer.MAX_VALUE, false, Collections.emptyList()));
                continue;
            }

            List<String> pathNames = BellmanFord.getShortestPathVertices(graph, start, v, tree);
            results.add(new PathResult(v.getElement(), dist.intValue(), true, pathNames));
        }
        return results;
    }
}
