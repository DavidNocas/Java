import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    JPanel contenido;

    public MainFrame() {

        setTitle("Moda Elite");
        setSize(1200,700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel menu = new JPanel();
        menu.setPreferredSize(new Dimension(220,700));
        menu.setBackground(new Color(17,24,39));
        menu.setLayout(new GridLayout(6,1));

        JButton dashboard = new JButton("Dashboard");
        JButton productos = new JButton("Productos");
        JButton inventario = new JButton("Inventario");
        JButton ventas = new JButton("Ventas");
        JButton reportes = new JButton("Reportes");
        JButton salir = new JButton("Salir");

        menu.add(dashboard);
        menu.add(productos);
        menu.add(inventario);
        menu.add(ventas);
        menu.add(reportes);
        menu.add(salir);

        contenido = new JPanel(new BorderLayout());

        setLayout(new BorderLayout());

        add(menu, BorderLayout.WEST);
        add(contenido, BorderLayout.CENTER);

        mostrarDashboard();

        dashboard.addActionListener(e -> mostrarDashboard());
        productos.addActionListener(e -> mostrarProductos());
        inventario.addActionListener(e -> mostrarInventario());


        salir.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void mostrarDashboard() {
        contenido.removeAll();
        contenido.add(new DashboardPanel());
        contenido.revalidate();
    }

    private void mostrarProductos() {
        contenido.removeAll();
        contenido.add(new ProductosPanel());
        contenido.revalidate();
    }

    private void mostrarInventario() {
        contenido.removeAll();
        contenido.add(new InventarioPanel());
        contenido.revalidate();
    }


}