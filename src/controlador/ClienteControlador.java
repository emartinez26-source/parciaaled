/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.ClienteDAO;
import modelo.Cliente;
import java.util.List;

public class ClienteControlador {

    private ClienteDAO dao = new ClienteDAO();

    public void crearCliente(Cliente c) {
        dao.insertar(c);
    }

    public List<Cliente> obtenerClientes() {
        return dao.listar();
    }

    public void actualizarCliente(Cliente c) {
        dao.actualizar(c);
    }

    public void eliminarCliente(int id) {
        dao.eliminar(id);
    }
}