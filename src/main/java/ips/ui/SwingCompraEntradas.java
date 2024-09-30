package ips.ui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Panel;
import java.awt.GridLayout;
import javax.swing.JComboBox;

public class SwingCompraEntradas extends JFrame {

	private JPanel contentPane;
	private JLabel lblCompra;
	private Panel panel;
	private JComboBox cBTribuna;
	private JComboBox cBSeccion;
	private JLabel lblNewLabel;
	private JLabel lblSeccion;

	

	/**
	 * Create the frame.
	 */
	public SwingCompraEntradas() {
		setResizable(false);
		setAlwaysOnTop(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 575, 406);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.add(getLblCompra(), BorderLayout.NORTH);
		contentPane.add(getPanel(), BorderLayout.CENTER);
	}

	private JLabel getLblCompra() {
		if (lblCompra == null) {
			lblCompra = new JLabel("Compra de entradas");
			lblCompra.setFont(new Font("Tahoma", Font.PLAIN, 34));
			lblCompra.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lblCompra;
	}
	private Panel getPanel() {
		if (panel == null) {
			panel = new Panel();
			panel.setLayout(new GridLayout(2, 2, 0, 0));
			panel.add(getLblNewLabel());
			panel.add(getCBTribuna());
			panel.add(getLblSeccion());
			panel.add(getCBSeccion());
		}
		return panel;
	}
	private JComboBox getCBTribuna() {
		if (cBTribuna == null) {
			cBTribuna = new JComboBox();
		}
		return cBTribuna;
	}
	private JComboBox getCBSeccion() {
		if (cBSeccion == null) {
			cBSeccion = new JComboBox();
		}
		return cBSeccion;
	}
	private JLabel getLblNewLabel() {
		if (lblNewLabel == null) {
			lblNewLabel = new JLabel("Tribuna");
			lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 29));
			lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lblNewLabel;
	}
	private JLabel getLblSeccion() {
		if (lblSeccion == null) {
			lblSeccion = new JLabel("Seccion");
			lblSeccion.setFont(new Font("Tahoma", Font.PLAIN, 29));
			lblSeccion.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lblSeccion;
	}
}
