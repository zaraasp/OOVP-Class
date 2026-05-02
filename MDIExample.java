import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;

public class MDIExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("MDI Example");
        frame.setSize(500, 400);

        JDesktopPane desktop = new JDesktopPane();

        JInternalFrame internal1 = new JInternalFrame(
            "Window 1", true, true, true, true
        );

        internal1.setSize(200, 150);
        internal1.setVisible(true);

        JInternalFrame internal2 = new JInternalFrame(
            "Window 2", true, true, true, true
        );

        internal2.setSize(200, 150);
        internal2.setLocation(50, 50);
        internal2.setVisible(true);

        desktop.add(internal1);
        desktop.add(internal2);

        frame.add(desktop);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
