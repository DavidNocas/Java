import javax.swing.*;

public class InventarioPanel extends JPanel {

    public InventarioPanel() {

        JTextArea area = new JTextArea();

        area.setText("""
STOCK BAJO

Hoodie Gris : 5

Jean Negro : 3

Camiseta Blanca : 2
""");

        add(area);
    }
}