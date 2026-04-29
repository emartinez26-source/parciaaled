/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;
import controlador.ClienteControlador;
import modelo.Cliente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VistaCliente extends JFrame {

    private JTextField txtId, txtNombre, txtTelefono, txtCorreo;
    private ClienteControlador controlador = new ClienteControlador();

    private JTable tabla;
    private DefaultTableModel modelo;

    public VistaCliente() {
        setTitle("CRUD Cliente");
        setSize(500, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        // Labels
        JLabel lblId = new JLabel("ID:");
        JLabel lblNombre = new JLabel("Nombre:");
        JLabel lblTelefono = new JLabel("Teléfono:");
        JLabel lblCorreo = new JLabel("Correo:");

        lblId.setBounds(30, 20, 80, 25);
        lblNombre.setBounds(30, 60, 80, 25);
        lblTelefono.setBounds(30, 100, 80, 25);
        lblCorreo.setBounds(30, 140, 80, 25);

        add(lblId);
        add(lblNombre);
        add(lblTelefono);
        add(lblCorreo);

        // Campos
        txtId = new JTextField();
        txtNombre = new JTextField();
        txtTelefono = new JTextField();
        txtCorreo = new JTextField();

        txtId.setBounds(120, 20, 200, 25);
        txtNombre.setBounds(120, 60, 200, 25);
        txtTelefono.setBounds(120, 100, 200, 25);
        txtCorreo.setBounds(120, 140, 200, 25);

        add(txtId);
        add(txtNombre);
        add(txtTelefono);
        add(txtCorreo);

        // Botones
        JButton btnGuardar = new JButton("Guardar");
        JButton btnListar = new JButton("Listar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");

        btnGuardar.setBounds(30, 180, 100, 30);
        btnListar.setBounds(140, 180, 100, 30);
        btnActualizar.setBounds(250, 180, 110, 30);
        btnEliminar.setBounds(370, 180, 100, 30);

        add(btnGuardar);
        add(btnListar);
        add(btnActualizar);
        add(btnEliminar);

        // Tabla
        modelo = new DefaultTableModel(new String[]{"ID", "Nombre", "Teléfono", "Correo"}, 0);
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        scroll.setBounds(30, 230, 440, 150);
        add(scroll);

        // EVENTOS

        // Guardar
        btnGuardar.addActionListener(e -> {
            Cliente c = new Cliente();
            c.setId(Integer.parseInt(txtId.getText()));
            c.setNombre(txtNombre.getText());
            c.setTelefono(txtTelefono.getText());
            c.setCorreo(txtCorreo.getText());

            controlador.crearCliente(c);
            JOptionPane.showMessageDialog(this, "Insertado");
            limpiarCampos();
        });

        // Listar
        btnListar.addActionListener(e -> {
            modelo.setRowCount(0);

            for (Cliente c : controlador.obtenerClientes()) {
                modelo.addRow(new Object[]{
                        c.getId(),
                        c.getNombre(),
                        c.getTelefono(),
                        c.getCorreo()
                });
            }
        });

        // Actualizar
        btnActualizar.addActionListener(e -> {
            Cliente c = new Cliente();
            c.setId(Integer.parseInt(txtId.getText()));
            c.setNombre(txtNombre.getText());
            c.setTelefono(txtTelefono.getText());
            c.setCorreo(txtCorreo.getText());

            controlador.actualizarCliente(c);
            JOptionPane.showMessageDialog(this, "Actualizado");
            limpiarCampos();
        });

        // Eliminar
        btnEliminar.addActionListener(e -> {
            int id = Integer.parseInt(txtId.getText());
            controlador.eliminarCliente(id);
            JOptionPane.showMessageDialog(this, "Eliminado");
            limpiarCampos();
        });

        // Cargar datos al hacer click en la tabla
        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int fila = tabla.getSelectedRow();
                txtId.setText(modelo.getValueAt(fila, 0).toString());
                txtNombre.setText(modelo.getValueAt(fila, 1).toString());
                txtTelefono.setText(modelo.getValueAt(fila, 2).toString());
                txtCorreo.setText(modelo.getValueAt(fila, 3).toString());
            }
        });
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
    }
}