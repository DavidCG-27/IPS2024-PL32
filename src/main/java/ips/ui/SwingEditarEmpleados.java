
package ips.ui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import ips.service.IPSPL3EQ2;
import net.miginfocom.swing.MigLayout;
import java.awt.FlowLayout;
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
	private JPanel panelEmpleados;
	private JPanel panelEscoger;
	private JTextArea textArea;
	private JScrollBar scrollBar;
	private JLabel lbEmpleados;
	private JTextField textField;
	private JLabel lbIntroduzcaDNI;
	private JButton btContinuar;	
	
	
	/**
	 * Create the frame.
	 */
	public SwingEditarEmpleados(IPSPL3EQ2 service) {
		this.service=service;
		setModal(true);
		setBounds(100, 100, 611, 423);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new CardLayout());
		contentPane.add(getPanelPrincipal(), "Panel1");
		
		mostrarEmpleadosDisponibles();
	}
	
	private JPanel getPanelPrincipal() {
		if (panelPrincipal == null) {
			panelPrincipal = new JPanel();
			panelPrincipal.setLayout(new MigLayout("", "[][grow][grow]", "[][grow]"));
			panelPrincipal.add(getLbEmpleados(), "cell 1 0,alignx center");
			panelPrincipal.add(getPanelEmpleados(), "cell 1 1,grow");
			panelPrincipal.add(getPanelEscoger(), "cell 2 1,grow");
		}
		return panelPrincipal;
	}
	
	private void mostrarEmpleadosDisponibles() {
		List<String> empleados = service.getEmpleados();
		String listado = "";
		for(String e : empleados) {
			listado+=e;
			listado+="---------------";
		}
		getTextArea().setText(listado);
	}

	private JPanel getPanelEmpleados() {
		if (panelEmpleados == null) {
			panelEmpleados = new JPanel();
			panelEmpleados.setLayout(new BorderLayout(0, 0));
			panelEmpleados.add(getTextArea(), BorderLayout.CENTER);
			panelEmpleados.add(getScrollBar(), BorderLayout.EAST);
		}
		return panelEmpleados;
	}
	private JPanel getPanelEscoger() {
		if (panelEscoger == null) {
			panelEscoger = new JPanel();
			panelEscoger.setLayout(new MigLayout("", "[][][][grow][]", "[][][][][][][][][][][][]"));
			panelEscoger.add(getLbIntroduzcaDNI(), "cell 3 2,alignx center");
			panelEscoger.add(getTextField(), "cell 3 3,growx");
			panelEscoger.add(getBtContinuar(), "cell 4 11");
		}
		return panelEscoger;
	}
	private JTextArea getTextArea() {
		if (textArea == null) {
			textArea = new JTextArea();
			textArea.setEditable(false);
		}
		return textArea;
	}
	private JScrollBar getScrollBar() {
		if (scrollBar == null) {
			scrollBar = new JScrollBar();
		}
		return scrollBar;
	}
	private JLabel getLbEmpleados() {
		if (lbEmpleados == null) {
			lbEmpleados = new JLabel("Empleados actuales");
			lbEmpleados.setFont(new Font("Arial", Font.BOLD, 14));
			lbEmpleados.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lbEmpleados;
	}
	private JTextField getTextField() {
		if (textField == null) {
			textField = new JTextField();
			textField.setColumns(10);
		}
		return textField;
	}
	private JLabel getLbIntroduzcaDNI() {
		if (lbIntroduzcaDNI == null) {
			lbIntroduzcaDNI = new JLabel("Introduzca DNI del empleado");
		}
		return lbIntroduzcaDNI;
	}
	private JButton getBtContinuar() {
		if (btContinuar == null) {
			btContinuar = new JButton("Continuar");
			btContinuar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					comprobarEstadoCorrecto();
				}
			});
		}
		return btContinuar;
	}
	
	/**
	 * Comprueba que se puede pasar a la siguiente ventana
	 */
	private void comprobarEstadoCorrecto() {
		if(getTextField().getText().isBlank() || getTextField().getText().isEmpty()) {
			JOptionPane.showMessageDialog(contentPane, "ERROR\nRellene el DNI del empleado que quiere modificar");
		}
	}
}
