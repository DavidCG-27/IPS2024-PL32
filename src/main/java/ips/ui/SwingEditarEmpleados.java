package ips.ui;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import ips.service.IPSPL3EQ2;
import net.miginfocom.swing.MigLayout;
import java.awt.BorderLayout;
import java.awt.CardLayout;

import javax.swing.JTextArea;
import javax.swing.JScrollBar;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.util.List;

import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JDialog;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JList;
import javax.swing.AbstractListModel;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

/**
 * Interfaz de usuario que permite ver los empleados existentes y modificarlos o eliminarlos
 * @author David
 *
 */

public class SwingEditarEmpleados extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private IPSPL3EQ2 service;
	private JPanel panelPrincipal;
	private JPanel contentPane;
	private JPanel panelEscoger;
	private JLabel lbEmpleados;
	private JScrollPane scrollPane;
	private JTable table;
	
	
	/**
	 * Create the frame.
	 */
	public SwingEditarEmpleados(IPSPL3EQ2 service) {
		this.service=service;
		setModal(true);
		setBounds(100, 100, 903, 509);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new CardLayout());
		contentPane.add(getPanelPrincipal(), "Panel1");
		
		mostrarEmpleados();
	}
	
	private JPanel getPanelPrincipal() {
		if (panelPrincipal == null) {
			panelPrincipal = new JPanel();
			panelPrincipal.setLayout(new MigLayout("", "[][grow][grow]", "[][grow]"));
			panelPrincipal.add(getLbEmpleados(), "cell 1 0,alignx center");
			panelPrincipal.add(getScrollPane(), "cell 1 1,grow");
			panelPrincipal.add(getPanelEscoger(), "cell 2 1,grow");
		}
		return panelPrincipal;
	}
	
	private JPanel getPanelEscoger() {
		if (panelEscoger == null) {
			panelEscoger = new JPanel();
			panelEscoger.setLayout(new MigLayout("", "[][][][grow][]", "[][][][][][][][][][][][]"));
		}
		return panelEscoger;
	}
	private JLabel getLbEmpleados() {
		if (lbEmpleados == null) {
			lbEmpleados = new JLabel("Empleados actuales");
			lbEmpleados.setFont(new Font("Arial", Font.BOLD, 14));
			lbEmpleados.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lbEmpleados;
	}
	private JScrollPane getScrollPane() {
		if (scrollPane == null) {
			scrollPane = new JScrollPane();
			scrollPane.setViewportView(getTable());
		}
		return scrollPane;
	}
	private JTable getTable() {
		if (table == null) {
			table = new JTable();
			table.getTableHeader().setReorderingAllowed(false);
//			table.setModel(new DefaultTableModel(
//				new Object[][] {
//				},
//				new String[] {
//					"DNI", "Nombre", "Apellido", "Tel\u00E9fono", "Fecha Nacimiento", "Salario"
//				}
//			));
//			table.getColumnModel().getColumn(4).setPreferredWidth(109);
		}
		return table;
	}

	/**
	 * Muestra los empleados disponibles en la tabla
	 */
	private void mostrarEmpleados() {
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] {"DNI", "Nombre", "Apellido", "Tel\u00E9fono", "Fecha Nacimiento", "Salario"};
		for(String col : columnas) {
			model.addColumn(col);
		}		
		List<String[]> empleados = service.getEmpleados();
		for(String[] empleado : empleados)
			model.addRow(empleado);
		getTable().setModel(model);
			
	}
}
