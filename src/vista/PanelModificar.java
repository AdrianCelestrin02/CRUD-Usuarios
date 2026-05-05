package vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;

import modelo.Usuario;

import java.awt.event.ActionListener;

import javax.swing.JButton;

public class PanelModificar extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textNombre;
	private JTextField textEdad;
	private JButton btnVolver;
	private JButton btnModif;

	/**
	 * Create the panel.
	 */
	public PanelModificar() {
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("NOMBRE");
		lblNewLabel.setBounds(29, 37, 66, 19);
		add(lblNewLabel);
		
		textNombre = new JTextField();
		textNombre.setBounds(122, 37, 116, 18);
		add(textNombre);
		textNombre.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("EDAD");
		lblNewLabel_1.setBounds(29, 85, 63, 19);
		add(lblNewLabel_1);
		
		textEdad = new JTextField();
		textEdad.setBounds(119, 85, 119, 18);
		add(textEdad);
		textEdad.setColumns(10);
		
		btnVolver = new JButton("VOLVER");
		btnVolver.setBounds(29, 154, 84, 20);
		add(btnVolver);
		
		btnModif = new JButton("MODIFCAR");
		btnModif.setBounds(171, 154, 84, 20);
		add(btnModif);

	}
	
	public void llenarCamposInicial(Usuario u) {
		textNombre.setText(u.getNombre());
		textEdad.setText(String.valueOf(u.getEdad()));
	}
	
	public void añadirListenerVolver(ActionListener listener) {
		btnVolver.addActionListener(listener);
	}
	
	public void añadirListenerModificar(ActionListener listener) {
		btnModif.addActionListener(listener);
	}
	
	public String devolverNombre() {
		return textNombre.getText();
	}
	
	public int devolverEdad() {
		return Integer.parseInt(textEdad.getText());
	}
	

}
