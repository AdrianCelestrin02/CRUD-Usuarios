package vista;

import java.awt.CardLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class VistaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private CardLayout cardLayout;
	
	private PanelLeer panelLeer;
	private PanelCrear panelCrear;
	private PanelModificar panelModificar;
	
	/**
	 * Create the frame.
	 */
	public VistaPrincipal() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		cardLayout = new CardLayout();
		contentPane.setLayout(cardLayout);

	     panelLeer=new PanelLeer();
	     panelCrear=new PanelCrear();
	     panelModificar=new PanelModificar();
	     
	     contentPane.add(panelLeer, "LISTADO");
	     contentPane.add(panelCrear, "FORMULARIO");
	     contentPane.add(panelModificar, "EDITAR");

	     cardLayout.show(contentPane, "LISTADO");
	}
	
	public void mostrarMensaje(String mensaje) {
		JOptionPane.showMessageDialog(this, mensaje);
	}
	
	public int pedirConfirmacion(){
		int respuesta=JOptionPane.showConfirmDialog(this, "Estas seguro de que quieres borrar?");
		return respuesta;
	}

	public void mostrarListado() {
		cardLayout.show(contentPane, "LISTADO");
	}

	public void mostrarFormulario() {
		cardLayout.show(contentPane, "FORMULARIO");
	}

	public void mostrarEditar() {
		cardLayout.show(contentPane, "EDITAR");
	}

	public PanelCrear getPanelCrear() {
		return panelCrear;
	}
	
	public PanelLeer getPanelLeer() {
		return panelLeer;
	}
	
	public PanelModificar getPanelModif() {
		return panelModificar;
	}

}
