import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {

    public DashboardPanel() {

        setLayout(new GridLayout(2,2,20,20));

        add(crearTarjeta("Ventas Hoy", "$450.000"));
        add(crearTarjeta("Productos", "120"));
        add(crearTarjeta("Clientes", "35"));
        add(crearTarjeta("Ganancias", "$280.000"));
    }

    private JPanel crearTarjeta(String titulo,String valor){

        JPanel p = new JPanel();
        p.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        p.setLayout(new BorderLayout());

        JLabel t = new JLabel(titulo,SwingConstants.CENTER);
        JLabel v = new JLabel(valor,SwingConstants.CENTER);

        t.setFont(new Font("Arial",Font.BOLD,20));
        v.setFont(new Font("Arial",Font.BOLD,30));

        p.add(t,BorderLayout.NORTH);
        p.add(v,BorderLayout.CENTER);

        return p;
    }
}