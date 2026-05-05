package vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;

import java.awt.event.ActionListener;

import javax.swing.JButton;

public class PanelCrear extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField nombreField;
	private JTextField edadField;
	private JButton btnVolver;
	private JButton btnCrear;
	private JButton btnLimpiar;

	/**
	 * Create the panel.
	 */
	public PanelCrear() {
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("NOMBRE");
		lblNewLabel.setBounds(42, 50, 66, 20);
		add(lblNewLabel);
		
		nombreField = new JTextField();
		nombreField.setBounds(118, 51, 117, 18);
		add(nombreField);
		nombreField.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("EDAD");
		lblNewLabel_1.setBounds(42, 101, 66, 12);
		add(lblNewLabel_1);
		
		edadField = new JTextField();
		edadField.setBounds(118, 98, 112, 18);
		add(edadField);
		edadField.setColumns(10);
		
	    btnVolver = new JButton("VOLVER");
		btnVolver.setBounds(21, 179, 84, 20);
		add(btnVolver);
		
		btnCrear = new JButton("CREAR");
		btnCrear.setBounds(118, 179, 92, 20);
		add(btnCrear);
		
	    btnLimpiar = new JButton("LIMPIAR");
		btnLimpiar.setBounds(232, 179, 92, 20);
		add(btnLimpiar);

	}
	
	public void añadirListenerVolver(ActionListener listener) {
		btnVolver.addActionListener(listener);
	}
	
	public void añadirListenerCrear(ActionListener listener) {
		btnCrear.addActionListener(listener);
	}
	public void añadirListenerLimpiar(ActionListener listener) {
		btnLimpiar.addActionListener(listener);
	}
	
	public String devolverNombre() {
		return nombreField.getText();
	}
	
	public int devolverEdad() {
		return Integer.parseInt(edadField.getText());
	}
	
	public void limpiarCampos() {
		nombreField.setText("");
		edadField.setText("");
	}
}
