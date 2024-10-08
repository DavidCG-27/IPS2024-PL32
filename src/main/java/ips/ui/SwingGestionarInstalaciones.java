
package ips.ui;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import ips.service.IPSPL3EQ2;
import net.miginfocom.swing.MigLayout;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JDialog;
import javax.swing.JButton;
import java.awt.CardLayout;
import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.ActionEvent;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Color;
import javax.swing.ListSelectionModel;

public class SwingGestionarInstalaciones extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private CardLayout layout;
	IPSPL3EQ2 serviceManager;

	/**
	 * Create the frame.
	 * 
	 * @param serviceManager
	 */
	public SwingGestionarInstalaciones(IPSPL3EQ2 serviceManager) {
		this.serviceManager = serviceManager;
		setBounds(100, 100, 1000, 350);
		setMinimumSize(new Dimension(1100, 300));
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		this.setModal(true);

		this.layout = new CardLayout(0, 0);
		contentPane.setLayout(layout);
	}

	/**
	 * Retorna true si esta vacio o blanco el string pasado como parámetro
	 * 
	 * @param value String a comprobar
	 * @return true si lo cumple
	 */
	private boolean vacioOBlanco(String value) {
		return value.isBlank() || value.isEmpty();
	}
}
