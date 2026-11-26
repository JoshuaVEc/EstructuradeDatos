package EI;

import TDAs.Graph;
import TDAs.Vertex;

import java.util.List;


public class EI06_ShortestPathController {
    private final EI06_ShortestPathModel model;
    private final EI06_ShortestPathView view;

    public EI06_ShortestPathController(EI06_ShortestPathModel model, EI06_ShortestPathView view) {
        this.model = model;
        this.view = view;
    }

    public void start() {
        view.showHeader("EI06 - APLICACIONES DE SHORTEST PATH (DIJKSTRA) EN MVC");


        runCase(
                "Caso 1.a: Red de Entregas Urbanas (tiempo de traslado en minutos)",
                model.getDeliveryGraph(),
                model.getDeliveryStart(),
                model.getDeliveryGraphDiagram(),
                "min"
        );


        runCase(
                "Caso 1.b: Rutas de Vehiculo Electrico con Frenado Regenerativo (consumo neto en kWh)",
                model.getEvGraph(),
                model.getEvStart(),
                model.getEvGraphDiagram(),
                "kWh"
        );

        view.showSection("Punto Extra (+1 punto): Algoritmo Bellman-Ford aplicado al Caso 1.b (Vehiculo Electrico)");
        List<EI06_ShortestPathModel.PathResult> bfResults =
                model.executeBellmanFord(model.getEvGraph(), model.getEvStart());
        view.showShortestPathResults("Bellman-Ford", model.getEvStart().getElement(), "kWh", bfResults);

        view.showMessage("\n======================================================================");
        view.showMessage("  SIMULACION EI06 FINALIZADA");
        view.showMessage("======================================================================");
    }

    private void runCase(String title, Graph<String, Integer> graph,
                         Vertex<String> start, List<String> diagram, String unit) {
        view.showSection(title);
        view.showGraphDiagram(diagram);
        view.showTopology(model.getGraphTopology(graph, unit));
        List<EI06_ShortestPathModel.PathResult> results = model.executeShortestPath(graph, start);
        view.showShortestPathResults("Dijkstra", start.getElement(), unit, results);
    }
}
