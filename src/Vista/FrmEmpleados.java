package Vista;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FrmEmpleados extends FrmBaseCRUD {

    private JTextField txtNombre;
    private JTextField txtTelefono;
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JComboBox<String> cbTurno;
    private JTextField txtPuesto;

    public FrmEmpleados() {
        super("Gestión de Empleados");
    }

    @Override
    protected void configurarFormulario() {
        pnlCampos.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        pnlCampos.add(txtNombre);

        pnlCampos.add(new JLabel("Teléfono:"));
        txtTelefono = new JTextField();
        pnlCampos.add(txtTelefono);

        pnlCampos.add(new JLabel("Usuario:"));
        txtUsuario = new JTextField();
        pnlCampos.add(txtUsuario);

        pnlCampos.add(new JLabel("Contraseña:"));
        txtContrasena = new JPasswordField();
        pnlCampos.add(txtContrasena);

        pnlCampos.add(new JLabel("Turno:"));
        cbTurno = new JComboBox<>(new String[]{"Matutino", "Vespertino"});
        pnlCampos.add(cbTurno);

        pnlCampos.add(new JLabel("Puesto:"));
        txtPuesto = new JTextField();
        pnlCampos.add(txtPuesto);
    }

    @Override
    protected void inicializarEventos() {
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = txtNombre.getText();
                String usuario = txtUsuario.getText();
                String contrasena = new String(txtContrasena.getPassword());
                
                JOptionPane.showMessageDialog(null, "Llamando a EmpleadoDAO para guardar a: " + nombre);
            }
        });
        
    }
}