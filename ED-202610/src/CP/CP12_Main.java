package CP;

public class CP12_Main {
    public static void main(String[] args) {
        CP12_HospitalModel model = new CP12_HospitalModel();
        CP12_HospitalView view = new CP12_HospitalView();
        CP12_HospitalController controller = new CP12_HospitalController(model, view);

        controller.start();
    }
}
