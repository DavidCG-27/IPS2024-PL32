package ips.ui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Dialog.ModalExclusionType;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.GridLayout;

public class SwingCrearFranjas extends JFrame {

	private JPanel contentPane;
	private JLabel lblSeleccioneEnt;
	private JPanel panel;
	private JButton btnCerrar;
	private JButton btnConfirmar;



	/**
	 * Create the frame.
	 */
	public SwingCrearFranjas() {
		setTitle("Franjas para entrevistas");
		setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 797, 440);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.add(getLblSeleccioneEnt(), BorderLayout.NORTH);
		contentPane.add(getPanel(), BorderLayout.SOUTH);
	}

	private JLabel getLblSeleccioneEnt() {
		if (lblSeleccioneEnt == null) {
			lblSeleccioneEnt = new JLabel("Seleccione entrenador:");
			lblSeleccioneEnt.setFont(new Font("Tahoma", Font.PLAIN, 39));
			lblSeleccioneEnt.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lblSeleccioneEnt;
	}
	private JPanel getPanel() {
		if (panel == null) {
			panel = new JPanel();
			panel.setLayout(new GridLayout(0, 2, 0, 0));
			panel.add(getBtnCerrar());
			panel.add(getBtnConfirmar());
		}
		return panel;
	}
	private JButton getBtnCerrar() {
		if (btnCerrar == null) {
			btnCerrar = new JButton("Cancelar");
			btnCerrar.setFont(new Font("Tahoma", Font.PLAIN, 25));
		}
		return btnCerrar;
	}
	private JButton getBtnConfirmar() {
		if (btnConfirmar == null) {
			btnConfirmar = new JButton("Confirmar");
			btnConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 25));
		}
		return btnConfirmar;
	}
}
