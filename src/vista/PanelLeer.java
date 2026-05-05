package vista;

import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JScrollPane;

import java.awt.event.ActionListener;

import javax.swing.JButton;

public class PanelLeer extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTable table;
	private DefaultTableModel modelo;
	private JButton btnCrear;
	private JButton btnBorrar;
	private JButton btnModif;

	/**
	 * Create the panel.
	 */
	public PanelLeer() {
		setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(56, 10, 283, 161);
		add(scrollPane);
		
		modelo=new DefaultTableModel();
		modelo.addColumn("ID");
		modelo.addColumn("NOMBRE");
		modelo.addColumn("EDAD");
		
		table = new JTable(modelo);
		scrollPane.setViewportView(table);
		
		btnCrear = new JButton("CREAR USUARIO");
		btnCrear.setBounds(0, 205, 127, 20);
		add(btnCrear);
		
		btnBorrar = new JButton("BORRAR");
		btnBorrar.setBounds(135, 205, 117, 20);
		add(btnBorrar);
		
		btnModif = new JButton("MODIFICAR");
		btnModif.setBounds(260, 205, 99, 20);
		add(btnModif);

	}
	
	public DefaultTableModel getModelo() {
		return modelo;
	}
	
	public JTable getTable() {
		return table;
	}
	
	public void añadirListenerCrear(ActionListener listener) {
		btnCrear.addActionListener(listener);;
	}
	
	public void añadirListenerModif(ActionListener listener) {
		btnModif.addActionListener(listener);;
	}
	
	public void añadirListenerBorrar(ActionListener listener) {
		btnBorrar.addActionListener(listener);;
	}
}
