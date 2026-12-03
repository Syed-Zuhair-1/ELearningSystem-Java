package main;
import javax.swing.SwingUtilities;
import model.ELearningSystem;
import service.DefaultPaymentFactory;
import service.LearnHubService;
import ui.LearnHubFrame;

/** Application entry point. */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                ELearningSystem system = new ELearningSystem();
                system.loadSampleData();
                LearnHubService service = new LearnHubService(system, new DefaultPaymentFactory());
                new LearnHubFrame(service).setVisible(true);
            }
        });
    }
}
