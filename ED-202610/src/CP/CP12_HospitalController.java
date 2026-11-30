package CP;

public class CP12_HospitalController {
    private final CP12_HospitalModel model;
    private final CP12_HospitalView view;

    public CP12_HospitalController(CP12_HospitalModel model, CP12_HospitalView view) {
        this.model = model;
        this.view = view;
    }

    public void start() {
        view.showTitle("CP12 - HOSPITAL METROPOLITANO DE QUITO (MVC)");

        view.showSection("a & f. Grafo G ponderado (tiempos en segundos)");
        view.showList("Mapa de corredores", model.getDiagram());
        view.showList("Conexiones por sala", model.getTopology());

        view.showSection("b. Rutas mas rapidas en emergencias");
        view.showLine(model.fastestRoute("Laboratorio", "UCI"));
        view.showLine(model.fastestRoute("Farmacia", "Cardiologia"));
        view.showLine(model.fastestRouteToEmergencias("Cardiologia"));
        view.showLine(model.fastestRouteToEmergencias("UCI"));

        view.showSection("c. Recorrido desde Emergencias hacia todas las salas");
        view.showList("Rutas optimas desde Emergencias", model.routesFromEmergencias());

        view.showSection("d. Alternativa de regreso al punto de partida");
        view.showList("Emergencias <-> Cardiologia", model.alternativeReturn("Emergencias", "Cardiologia"));
        view.showList("Emergencias <-> UCI", model.alternativeReturn("Emergencias", "UCI"));

        view.showSection("e. Visitar todas las salas con DFS y BFS");
        view.showTraversal("DFS desde Emergencias", model.executeDFS("Emergencias"));
        view.showTraversal("BFS desde Emergencias", model.executeBFS("Emergencias"));
    }
}
