package EI;

import TDAs.Vertex;

public class EI05_NetworkController {
    private EI05_NetworkModel model;
    private EI05_NetworkView view;

    public EI05_NetworkController(EI05_NetworkModel model, EI05_NetworkView view) {
        this.model = model;
        this.view = view;
    }

    public void startSimulation() {
        view.showMessage("=== INICIANDO SIMULADOR DE CONEXIONES DE RED ===");


        view.showTopology(model.getTopologyDescription());


        Vertex<String> startPoint = model.getStartNode();
        view.showMessage("Punto de origen de los paquetes: [" + startPoint.getElement() + "]\n");


        view.showTraversalResult("DFS (Mapeo profundo / Rastreo de rutas)", model.executeDFS(startPoint));


        view.showTraversalResult("BFS (Difusión por niveles / Ruta más corta en saltos)", model.executeBFS(startPoint));

        view.showMessage("=== SIMULACIÓN FINALIZADA ===");
    }
}
