import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ProductosPanel extends JPanel {

    public ProductosPanel() {

        setLayout(new BorderLayout());

        String columnas[] = {
            "Código",
            "Producto",
            "Talla",
            "Color",
            "Precio",
            "Stock"
        };

        Object datos[][] = {
            {"001","Camiseta Oversize","M","Negro","55000","20"},
            {"002","Jean Slim","32","Azul","95000","10"},
            {"003","Hoodie","L","Gris","120000","5"}
        };

        JTable tabla = new JTable(
                new DefaultTableModel(datos,columnas));

        add(new JScrollPane(tabla));
    }
}