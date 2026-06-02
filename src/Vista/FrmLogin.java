package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FrmLogin extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnIngresar;

    public FrmLogin() {
        setTitle("Acceso al Sistema");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel pnlCentro = new JPanel(new GridLayout(3, 2, 5, 15));
        pnlCentro.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        pnlCentro.add(new JLabel("Usuario:"));
        txtUsuario = new JTextField();
        pnlCentro.add(txtUsuario);

        pnlCentro.add(new JLabel("Contraseña:"));
        txtContrasena = new JPasswordField();
        pnlCentro.add(txtContrasena);

        add(pnlCentro, BorderLayout.CENTER);

        btnIngresar = new JButton("Ingresar");
        JPanel pnlSur = new JPanel();
        pnlSur.add(btnIngresar);
        add(pnlSur, BorderLayout.SOUTH);

        btnIngresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String user = txtUsuario.getText();
                String pass = new String(txtContrasena.getPassword());

                if (!user.isEmpty() && !pass.isEmpty()) {
                    FrmMenuPrincipal menu = new FrmMenuPrincipal();
                    menu.setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "Credenciales inválidas");
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FrmLogin().setVisible(true);
        });
    }
}