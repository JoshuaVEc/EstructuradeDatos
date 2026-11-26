package EI;

public class EI05_Main {
    public static void main(String[] args) {

        EI05_NetworkModel model = new EI05_NetworkModel();
        EI05_NetworkView view = new EI05_NetworkView();


        EI05_NetworkController controller = new EI05_NetworkController(model, view);


        controller.startSimulation();
    }

    //Grafo

//    [Cliente 1] ------ (Fibra) ------ [Router A] ------- (Cobre) ------- [Router C]
//            |                                  |
//            (Fibra)                            (Fibra)
//            |                                  |
//            [Router B] -----------------------------
//            |
//            (Enlace Dedicado)
//            |
//            [Servidor Principal]


}