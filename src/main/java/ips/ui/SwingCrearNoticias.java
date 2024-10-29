package ips.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class SwingCrearNoticias extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JScrollPane scrollPane;
	private JTable table;
	private JPanel pnTitulo;
	private JLabel lbTitulo;
	private JPanel pnBotonera;
	private JButton btAniadir;
	private JButton btModificar;
	private JButton btEliminar;
	private JLabel lblNewLabel;
	private JButton btSalir;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			@Override
			public void run() {
				try {
					SwingCrearNoticias frame = new SwingCrearNoticias();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public SwingCrearNoticias() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 818, 502);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.add(getScrollPane(), BorderLayout.CENTER);
		contentPane.add(getPnTitulo(), BorderLayout.NORTH);
		contentPane.add(getPnBotonera(), BorderLayout.SOUTH);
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
			table.setBackground(new Color(255, 255, 255));
		}
		return table;
	}
	private JPanel getPnTitulo() {
		if (pnTitulo == null) {
			pnTitulo = new JPanel();
			FlowLayout flowLayout = (FlowLayout) pnTitulo.getLayout();
			flowLayout.setAlignment(FlowLayout.LEFT);
			pnTitulo.setBackground(new Color(255, 255, 255));
			pnTitulo.add(getLbTitulo());
		}
		return pnTitulo;
	}
	private JLabel getLbTitulo() {
		if (lbTitulo == null) {
			lbTitulo = new JLabel("Noticias disponibles:");
			lbTitulo.setHorizontalAlignment(SwingConstants.LEFT);
			lbTitulo.setFont(new Font("Arial Black", Font.BOLD, 15));
			lbTitulo.setBackground(new Color(255, 255, 255));
		}
		return lbTitulo;
	}
	private JPanel getPnBotonera() {
		if (pnBotonera == null) {
			pnBotonera = new JPanel();
			pnBotonera.setBackground(new Color(255, 255, 255));
			pnBotonera.add(getBtAniadir());
			pnBotonera.add(getBtModificar());
			pnBotonera.add(getBtEliminar());
			pnBotonera.add(getLblNewLabel());
			pnBotonera.add(getBtSalir());
		}
		return pnBotonera;
	}
	private JButton getBtAniadir() {
		if (btAniadir == null) {
			btAniadir = new JButton("Añadir");
		}
		return btAniadir;
	}
	private JButton getBtModificar() {
		if (btModificar == null) {
			btModificar = new JButton("Modificar");
		}
		return btModificar;
	}
	private JButton getBtEliminar() {
		if (btEliminar == null) {
			btEliminar = new JButton("Eliminar");
		}
		return btEliminar;
	}
	private JLabel getLblNewLabel() {
		if (lblNewLabel == null) {
			lblNewLabel = new JLabel("                             ");
		}
		return lblNewLabel;
	}
	private JButton getBtSalir() {
		if (btSalir == null) {
			btSalir = new JButton("Salir");
		}
		return btSalir;
	}
}
