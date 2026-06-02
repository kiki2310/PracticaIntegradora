package Vista;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FrmRopa extends FrmBaseCRUD {

    private JTextField txtId;
    private JTextField txtDescripcion;
    private JTextField txtMarca;
    private JTextField txtPrecioC;
    private JTextField txtPrecioV;
    private JTextField txtStock;
    private JTextField txtTalla;
    private JTextField txtTipoTela;

    public FrmRopa() {
        super("Catalogo de Ropa");
    }

    @Override
    protected void configurarFormulario() {
        pnlCampos.add(new JLabel("ID Producto:"));
        txtId = new JTextField();
        pnlCampos.add(txtId);

        pnlCampos.add(new JLabel("Descripcion:"));
        txtDescripcion = new JTextField();
        pnlCampos.add(txtDescripcion);

        pnlCampos.add(new JLabel("Marca:"));
        txtMarca = new JTextField();
        pnlCampos.add(txtMarca);

        pnlCampos.add(new JLabel("Precio Compra:"));
        txtPrecioC = new JTextField();
        pnlCampos.add(txtPrecioC);

        pnlCampos.add(new JLabel("Precio Venta:"));
        txtPrecioV = new JTextField();
        pnlCampos.add(txtPrecioV);

        pnlCampos.add(new JLabel("Stock:"));
        txtStock = new JTextField();
        pnlCampos.add(txtStock);

        pnlCampos.add(new JLabel("Talla:"));
        txtTalla = new JTextField();
        pnlCampos.add(txtTalla);

        pnlCampos.add(new JLabel("Tipo de Tela:"));
        txtTipoTela = new JTextField();
        pnlCampos.add(txtTipoTela);
    }

    @Override
    protected void inicializarEventos() {
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = txtId.getText();
                String desc = txtDescripcion.getText();
                
                JOptionPane.showMessageDialog(null, "Registrando ropa: " + desc);
            }
        });
    }
}