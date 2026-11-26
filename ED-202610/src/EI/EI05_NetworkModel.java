package EI;

import TDAs.*;

import java.util.*;

public class EI05_NetworkModel {
    private Graph<String, String> network;
    private Vertex<String> startNode;

    public EI05_NetworkModel() {

        network = new AdjacencyMapGraph<>(false);
        buildNetwork();
    }

    private void buildNetwork() {
        startNode = network.insertVertex("Cliente 1");
        Vertex<String> routerA = network.insertVertex("Router A");
        Vertex<String> routerB = network.insertVertex("Router B");
        Vertex<String> routerC = network.insertVertex("Router C");
        Vertex<String> server = network.insertVertex("Servidor Principal");


        network.insertEdge(startNode, routerA, "Fibra (10ms)");
        network.insertEdge(routerA, routerB, "Fibra (5ms)");
        network.insertEdge(routerA, routerC, "Cobre (25ms)");
        network.insertEdge(routerC, routerB, "Fibra (10ms)");
        network.insertEdge(routerB, server, "Enlace Dedicado (2ms)");
    }

    public Vertex<String> getStartNode() {
        return startNode;
    }


    public List<String> executeDFS(Vertex<String> start) {
        List<String> visitedOrder = new ArrayList<>();
        Set<Vertex<String>> known = new HashSet<>();
        dfsRecursive(start, known, visitedOrder);
        return visitedOrder;
    }

    private void dfsRecursive(Vertex<String> u, Set<Vertex<String>> known, List<String> visitedOrder) {
        known.add(u);
        visitedOrder.add(u.getElement());

        for (Edge<String> e : network.outgoingEdges(u)) {
            Vertex<String> v = network.opposite(u, e);
            if (!known.contains(v)) {
                dfsRecursive(v, known, visitedOrder);
            }
        }
    }


    public List<String> executeBFS(Vertex<String> start) {
        List<String> visitedOrder = new ArrayList<>();
        Set<Vertex<String>> known = new HashSet<>();

        LinkedQueue<Vertex<String>> queue = new LinkedQueue<>();

        known.add(start);
        queue.enqueue(start);

        while (!queue.isEmpty()) {
            Vertex<String> u = queue.dequeue();
            visitedOrder.add(u.getElement());

            for (Edge<String> e : network.outgoingEdges(u)) {
                Vertex<String> v = network.opposite(u, e);
                if (!known.contains(v)) {
                    known.add(v);
                    queue.enqueue(v);
                }
            }
        }
        return visitedOrder;
    }


    public List<String> getTopologyDescription() {
        List<String> description = new ArrayList<>();
        for (Vertex<String> v : network.vertices()) {
            StringBuilder sb = new StringBuilder();
            sb.append("[").append(v.getElement()).append("] enlaza con: ");
            for (Edge<String> e : network.outgoingEdges(v)) {
                sb.append(network.opposite(v, e).getElement())
                        .append(" (").append(e.getElement()).append(") | ");
            }
            description.add(sb.toString());
        }
        return description;
    }
}