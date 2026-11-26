package EI;

import java.util.List;

public class EI05_NetworkView {

    public void showMessage(String message) {
        System.out.println(message);
    }

    public void showTopology(List<String> topologyData) {
        System.out.println("\n--- TOPOLOGÍA DE LA RED ---");
        for (String nodeData : topologyData) {
            System.out.println(nodeData);
        }
        System.out.println("---------------------------\n");
    }

    public void showTraversalResult(String algorithmName, List<String> traversalOrder) {
        System.out.println("-> Ejecutando: " + algorithmName);
        System.out.print("Ruta de exploración: ");
        for (int i = 0; i < traversalOrder.size(); i++) {
            System.out.print(traversalOrder.get(i));
            if (i < traversalOrder.size() - 1) {
                System.out.print(" => ");
            }
        }
        System.out.println("\n");
    }
}