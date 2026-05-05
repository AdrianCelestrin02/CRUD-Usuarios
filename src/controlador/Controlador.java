package controlador;

import java.sql.SQLException;
import java.util.ArrayList;

import java.util.List;

import javax.swing.JOptionPane;

import modelo.DAO;
import modelo.Usuario;
import vista.VistaPrincipal;

public class Controlador {
	VistaPrincipal vista=new VistaPrincipal();
	int idSeleccionado;
	DAO dao=new DAO();
	
	public Controlador() {
		List<Usuario> lista=new ArrayList<Usuario>();
		try {
			lista=dao.listar();
		} catch (SQLException e) {
			vista.mostrarMensaje("Error: "+ e.getMessage());
		}
		for(Usuario u:lista) {
			vista.getPanelLeer().getModelo().addRow(new Object[] {u.getId(),u.getNombre(),u.getEdad()});
		}
		
		vista.getPanelLeer().añadirListenerCrear(e->vista.mostrarFormulario());
		vista.getPanelCrear().añadirListenerCrear(e->crearUsuario());
		vista.getPanelCrear().añadirListenerLimpiar(e->	vista.getPanelCrear().limpiarCampos());
		vista.getPanelCrear().añadirListenerVolver(e->volverAListado());
		
		vista.getPanelLeer().añadirListenerBorrar(e->borrar());
		
		vista.getPanelLeer().añadirListenerModif(e->irAlPanelUpdate());
		vista.getPanelModif().añadirListenerVolver(e->volverAListado());
		vista.getPanelModif().añadirListenerModificar(e->update());
		
		vista.setVisible(true);
		
	}

	public void update() {
	
		Usuario u=new Usuario(idSeleccionado,vista.getPanelModif().devolverNombre(),vista.getPanelModif().devolverEdad());
		try {
			dao.actualizar(u);
			vista.mostrarMensaje("Usuario Actulizado correctamente");
		} catch (SQLException e) {
			vista.mostrarMensaje("Error en la BD-> "+ e.getMessage());
		}
	}

	public void irAlPanelUpdate() {
		 idSeleccionado=(int)vista.getPanelLeer().getTable().getValueAt(vista.getPanelLeer().getTable().getSelectedRow(), 0);
		String nombre=(String)vista.getPanelLeer().getTable().getValueAt(vista.getPanelLeer().getTable().getSelectedRow(), 1);
		int edad=(int)vista.getPanelLeer().getTable().getValueAt(vista.getPanelLeer().getTable().getSelectedRow(), 2);
		Usuario u=new Usuario(idSeleccionado,nombre,edad);
		
		vista.mostrarEditar();
		vista.getPanelModif().llenarCamposInicial(u);
		
	}

	

	public void borrar() {
		int id=(int)vista.getPanelLeer().getTable().getValueAt(vista.getPanelLeer().getTable().getSelectedRow(), 0);
		try {
			if(vista.pedirConfirmacion()==JOptionPane.OK_OPTION) {
				vista.getPanelLeer().getModelo().removeRow(vista.getPanelLeer().getTable().getSelectedRow());
				dao.eliminar(id);
				vista.mostrarMensaje("Usuario eliminado correctamente");
			}
			
			} catch (SQLException e) {
			vista.mostrarMensaje("Error en la BD-> "+ e.getMessage());
		}
	}

	public void volverAListado() {
		vista.getPanelLeer().getModelo().setRowCount(0);
		List<Usuario> lista=new ArrayList<Usuario>();
		try {
			lista=dao.listar();
		} catch (SQLException e) {
			vista.mostrarMensaje("Error: "+ e.getMessage());
		}
		for(Usuario u:lista) {
			vista.getPanelLeer().getModelo().addRow(new Object[] {u.getId(),u.getNombre(),u.getEdad()});
		}
		vista.mostrarListado();
	}

	public void crearUsuario() {
		Usuario u=new Usuario(vista.getPanelCrear().devolverNombre(), vista.getPanelCrear().devolverEdad());
		try {
			dao.crearUsuario(u);
			vista.mostrarMensaje("Usuario creado correcto");
		} catch (SQLException e) {
		    vista.mostrarMensaje("Error en la BD-> "+ e.getMessage());
		}
	}

	}
