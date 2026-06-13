import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {

        setTitle("Moda Elite - Login");
        setSize(500,400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(17,24,39));
        panel.setLayout(null);

        JLabel titulo = new JLabel("MODA ELITE");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setBounds(150,40,250,40);

        JLabel usuario = new JLabel("Usuario");
        usuario.setForeground(Color.WHITE);
        usuario.setBounds(80,120,100,30);

        JTextField txtUsuario = new JTextField();
        txtUsuario.setBounds(80,150,300,35);

        JLabel clave = new JLabel("Contraseña");
        clave.setForeground(Color.WHITE);
        clave.setBounds(80,200,100,30);

        JPasswordField txtClave = new JPasswordField();
        txtClave.setBounds(80,230,300,35);

        JButton ingresar = new JButton("Ingresar");
        ingresar.setBounds(150,300,180,40);

        ingresar.addActionListener(e -> {
            new MainFrame();
            dispose();
        });

        panel.add(titulo);
        panel.add(usuario);
        panel.add(txtUsuario);
        panel.add(clave);
        panel.add(txtClave);
        panel.add(ingresar);

        add(panel);
        setVisible(true);
    }
}