package EI;

import java.util.List;


public class EI06_ShortestPathView {

    public void showHeader(String title) {
        System.out.println("======================================================================");
        System.out.println("  " + title);
        System.out.println("======================================================================");
    }

    public void showSection(String sectionTitle) {
        System.out.println("\n--- " + sectionTitle + " ---");
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    public void showGraphDiagram(List<String> diagramLines) {
        System.out.println("\nMapa de rutas:");
        for (String line : diagramLines) {
            System.out.println("  " + line);
        }
    }

    public void showTopology(List<String> topologyLines) {
        System.out.println("\nConexiones disponibles:");
        for (String line : topologyLines) {
            System.out.println("  " + line);
        }
    }

    public void showShortestPathResults(String algorithmName, String origin, String unit,
                                        List<EI06_ShortestPathModel.PathResult> results) {
        String metricLabel = unit.equals("kWh") ? "Consumo neto" : "Costo total";
        System.out.println("\nRutas optimas (" + algorithmName + ") desde [" + origin + "]:");
        for (EI06_ShortestPathModel.PathResult result : results) {
            if (!result.isReachable()) {
                System.out.println("  Destino [" + result.getVertexName() + "] -> Inalcanzable");
            } else {
                String route = String.join(" -> ", result.getPath());
                System.out.println("  Destino [" + result.getVertexName() + "] | "
                        + metricLabel + ": " + result.getDistance() + " " + unit
                        + " | Ruta: " + route);
            }
        }
    }
}
