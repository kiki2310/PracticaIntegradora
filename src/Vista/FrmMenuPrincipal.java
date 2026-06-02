package Vista;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FrmMenuPrincipal extends JFrame {

    public FrmMenuPrincipal() {
        setTitle("Sistema de Gestión - Tienda de Ropa");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();
        
        JMenu menuCatalogos = new JMenu("Catálogos (ABCs)");
        JMenuItem itemEmpleados = new JMenuItem("Empleados");
        JMenuItem itemClientes = new JMenuItem("Clientes");
        JMenuItem itemRopa = new JMenuItem("Ropa");
        JMenuItem itemCalzado = new JMenuItem("Calzado");
        JMenuItem itemAccesorios = new JMenuItem("Accesorios");

        menuCatalogos.add(itemEmpleados);
        menuCatalogos.add(itemClientes);
        menuCatalogos.addSeparator();
        menuCatalogos.add(itemRopa);
        menuCatalogos.add(itemCalzado);
        menuCatalogos.add(itemAccesorios);

        JMenu menuOperaciones = new JMenu("Operaciones");
        JMenuItem itemVentas = new JMenuItem("Punto de Venta");
        menuOperaciones.add(itemVentas);

        menuBar.add(menuCatalogos);
        menuBar.add(menuOperaciones);

        setJMenuBar(menuBar);

        itemEmpleados.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirFormulario(new FrmEmpleados());
            }
        });
    }

    private void abrirFormulario(FrmBaseCRUD formulario) {
        formulario.setVisible(true);
    }
}