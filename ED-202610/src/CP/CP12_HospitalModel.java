package CP;

import TDAs.AdjacencyMapGraph;
import TDAs.ShortestPath;
import TDAs.Edge;
import TDAs.Graph;
import TDAs.GraphAlgorithms;
import TDAs.Map;
import TDAs.PositionalList;
import TDAs.ProbeHashMap;
import TDAs.Vertex;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class CP12_HospitalModel {

    private final Graph<String, Integer> graph = new AdjacencyMapGraph<>(false);
    private final Map<String, Vertex<String>> rooms = new ProbeHashMap<>();

    public CP12_HospitalModel() {
        buildHospital();
    }

    private void buildHospital() {
        addRoom("Emergencias");
        addRoom("Triaje");
        addRoom("Radiologia");
        addRoom("Cardiologia");
        addRoom("UCI");
        addRoom("Quirofano");
        addRoom("Laboratorio");
        addRoom("Farmacia");

        addCorridor("Emergencias", "Triaje", 15);
        addCorridor("Emergencias", "Radiologia", 45);
        addCorridor("Emergencias", "Farmacia", 45);
        addCorridor("Triaje", "Radiologia", 20);
        addCorridor("Triaje", "Laboratorio", 30);
        addCorridor("Radiologia", "Cardiologia", 25);
        addCorridor("Radiologia", "Quirofano", 35);
        addCorridor("Cardiologia", "UCI", 20);
        addCorridor("Cardiologia", "Laboratorio", 35);
        addCorridor("UCI", "Quirofano", 15);
        addCorridor("Quirofano", "Farmacia", 30);
        addCorridor("Laboratorio", "Farmacia", 25);
    }

    public Vertex<String> addRoom(String name) {
        Vertex<String> existing = rooms.get(name);
        if (existing != null) {
            return existing;
        }
        Vertex<String> v = graph.insertVertex(name);
        rooms.put(name, v);
        return v;
    }

    public Edge<Integer> addCorridor(String a, String b, int seconds) {
        Vertex<String> u = requireRoom(a);
        Vertex<String> v = requireRoom(b);
        Edge<Integer> existing = graph.getEdge(u, v);
        return existing != null ? existing : graph.insertEdge(u, v, seconds);
    }

    public List<String> getDiagram() {
        return List.of(
                "            +------------------(45 s)------------------+",
                "            |                                          |",
                "            |      (15 s)                   (20 s)     |          (35 s)",
                "      [Emergencias] ----- [Triaje] ----------- [Radiologia] ----------- [Quirofano] ----+",
                "            |                 |                     |                        |          |",
                "            | (45 s)          | (30 s)              | (25 s)                 | (15 s)   |",
                "            |                 |                     |                        |          |",
                "      [Farmacia] ------- [Laboratorio] ------- [Cardiologia] ------------- [UCI]        |",
                "            |      (25 s)              (35 s)                    (20 s)                 |",
                "            +----------------------------------(30 s)-----------------------------------+"
        );
    }

    public List<String> getTopology() {
        List<String> lines = new ArrayList<>();
        for (Vertex<String> v : graph.vertices()) {
            StringBuilder sb = new StringBuilder("[" + v.getElement() + "] <-> ");
            boolean first = true;
            for (Edge<Integer> e : graph.outgoingEdges(v)) {
                if (!first) {
                    sb.append(" | ");
                }
                sb.append(graph.opposite(v, e).getElement()).append(" (").append(e.getElement()).append(" s)");
                first = false;
            }
            lines.add(sb.toString());
        }
        return lines;
    }

    public String fastestRoute(String originName, String destName) {
        Vertex<String> origin = requireRoom(originName);
        Vertex<String> dest = requireRoom(destName);
        Map<Vertex<String>, Integer> dist = ShortestPath.shortestPathLengths(graph, origin);
        Integer time = dist.get(dest);
        if (time == null || time == Integer.MAX_VALUE) {
            return originName + " -> " + destName + ": Inalcanzable";
        }
        Map<Vertex<String>, Edge<Integer>> tree = ShortestPath.spTree(graph, origin, dist);
        List<String> path = ShortestPath.getShortestPathVertices(graph, origin, dest, tree);
        return originName + " -> " + destName + " (" + time + " s): " + String.join(" -> ", path);
    }

    public String fastestRouteToEmergencias(String originName) {
        return fastestRoute(originName, "Emergencias");
    }

    public List<String> routesFromEmergencias() {
        Vertex<String> origin = requireRoom("Emergencias");
        Map<Vertex<String>, Integer> dist = ShortestPath.shortestPathLengths(graph, origin);
        Map<Vertex<String>, Edge<Integer>> tree = ShortestPath.spTree(graph, origin, dist);
        List<String> routes = new ArrayList<>();
        for (Vertex<String> v : graph.vertices()) {
            Integer time = dist.get(v);
            if (time == null || time == Integer.MAX_VALUE) {
                routes.add(v.getElement() + ": Inalcanzable");
            } else {
                List<String> path = ShortestPath.getShortestPathVertices(graph, origin, v, tree);
                routes.add(v.getElement() + " (" + time + " s): " + String.join(" -> ", path));
            }
        }
        return routes;
    }

    public List<String> alternativeReturn(String originName, String destName) {
        Vertex<String> origin = requireRoom(originName);
        Vertex<String> dest = requireRoom(destName);

        Map<Vertex<String>, Integer> outDist = ShortestPath.shortestPathLengths(graph, origin);
        Integer outTime = outDist.get(dest);
        if (outTime == null || outTime == Integer.MAX_VALUE) {
            return List.of("No hay ruta de ida entre " + originName + " y " + destName);
        }

        Map<Vertex<String>, Edge<Integer>> outTree = ShortestPath.spTree(graph, origin, outDist);
        List<String> outPath = ShortestPath.getShortestPathVertices(graph, origin, dest, outTree);
        PositionalList<Edge<Integer>> outEdges = ShortestPath.constructShortestPath(graph, origin, dest, outTree);

        List<Vertex<String>[]> savedEnds = new ArrayList<>();
        List<Integer> savedWeights = new ArrayList<>();
        List<Edge<Integer>> toRemove = new ArrayList<>();
        for (Edge<Integer> e : outEdges) {
            savedEnds.add(graph.endVertices(e));
            savedWeights.add(e.getElement());
            toRemove.add(e);
        }
        for (Edge<Integer> e : toRemove) {
            graph.removeEdge(e);
        }

        List<String> result = new ArrayList<>();
        result.add("Ida (" + outTime + " s): " + String.join(" -> ", outPath));
        try {
            Map<Vertex<String>, Integer> retDist = ShortestPath.shortestPathLengths(graph, dest);
            Integer retTime = retDist.get(origin);
            if (retTime == null || retTime == Integer.MAX_VALUE) {
                result.add("Regreso alternativo: Inalcanzable sin repetir pasillos");
            } else {
                Map<Vertex<String>, Edge<Integer>> retTree = ShortestPath.spTree(graph, dest, retDist);
                List<String> retPath = ShortestPath.getShortestPathVertices(graph, dest, origin, retTree);
                result.add("Regreso alternativo (" + retTime + " s): " + String.join(" -> ", retPath));
                result.add("Tiempo total ida y vuelta: " + (outTime + retTime) + " s");
            }
        } finally {
            for (int i = 0; i < savedEnds.size(); i++) {
                graph.insertEdge(savedEnds.get(i)[0], savedEnds.get(i)[1], savedWeights.get(i));
            }
        }
        return result;
    }

    public List<String> executeDFS(String startName) {
        Vertex<String> start = requireRoom(startName);
        Set<Vertex<String>> known = new LinkedHashSet<>();
        Map<Vertex<String>, Edge<Integer>> forest = new ProbeHashMap<>();
        GraphAlgorithms.DFS(graph, start, known, forest);
        return toRoomNames(known);
    }

    public List<String> executeBFS(String startName) {
        Vertex<String> start = requireRoom(startName);
        Set<Vertex<String>> known = new LinkedHashSet<>();
        Map<Vertex<String>, Edge<Integer>> forest = new ProbeHashMap<>();
        GraphAlgorithms.BFS(graph, start, known, forest);
        return toRoomNames(known);
    }

    private List<String> toRoomNames(Set<Vertex<String>> vertices) {
        List<String> names = new ArrayList<>();
        for (Vertex<String> v : vertices) {
            names.add(v.getElement());
        }
        return names;
    }

    private Vertex<String> requireRoom(String name) {
        Vertex<String> room = rooms.get(name);
        if (room == null) {
            throw new IllegalArgumentException("Sala no encontrada: " + name);
        }
        return room;
    }
}
