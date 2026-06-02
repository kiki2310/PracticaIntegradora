package Vista;

import javax.swing.*;
import java.awt.*;

public abstract class FrmBaseCRUD extends JFrame {
    
    protected JPanel pnlCampos;
    protected JButton btnAgregar;
    protected JButton btnBuscar;
    protected JButton btnActualizar;
    protected JButton btnEliminar;

    public FrmBaseCRUD(String titulo) {
        setTitle(titulo);
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        pnlCampos = new JPanel();
        pnlCampos.setLayout(new GridLayout(0, 2, 10, 10));
        pnlCampos.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(pnlCampos, BorderLayout.CENTER);

        JPanel pnlBotones = new JPanel();
        btnAgregar = new JButton("Agregar");
        btnBuscar = new JButton("Buscar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");

        pnlBotones.add(btnAgregar);
        pnlBotones.add(btnBuscar);
        pnlBotones.add(btnActualizar);
        pnlBotones.add(btnEliminar);
        add(pnlBotones, BorderLayout.SOUTH);

        configurarFormulario();
        inicializarEventos();
    }

    protected abstract void configurarFormulario();

    protected abstract void inicializarEventos();
}