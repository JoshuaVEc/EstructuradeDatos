package CP;

import java.util.List;

public class CP12_HospitalView {

    public void showTitle(String title) {
        System.out.println("======================================================================");
        System.out.println("  " + title);
        System.out.println("======================================================================");
    }

    public void showSection(String title) {
        System.out.println("\n--- " + title + " ---");
    }

    public void showLine(String text) {
        System.out.println("  " + text);
    }

    public void showList(String label, List<String> items) {
        System.out.println("\n" + label + ":");
        for (String item : items) {
            System.out.println("  " + item);
        }
    }

    public void showTraversal(String algorithm, List<String> order) {
        System.out.println("\n" + algorithm + ": " + String.join(" -> ", order));
    }
}
