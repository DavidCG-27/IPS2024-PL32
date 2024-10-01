package ips.ui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import ips.service.IPSPL3EQ2;

import java.awt.BorderLayout;
import net.miginfocom.swing.MigLayout;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class SwingVentanaInicio extends JFrame {

	private JPanel contentPane;
	private JPanel panel;
	private JLabel lbTitulo;
	private JButton btModificarEmpleados;
	private JButton btAniadirEmpleados;
	private JButton btCompraEntradas;
	private JButton btAniadirEquipos;
	private IPSPL3EQ2 serviceManager;
	
	/**
	 * Create the frame.
	 */
	public SwingVentanaInicio() {
		serviceManager = new IPSPL3EQ2();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 563, 336);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.add(getPanel(), BorderLayout.CENTER);
	}

	public void run() {
		this.setVisible(true);
	}
	
	private JPanel getPanel() {
		if (panel == null) {
			panel = new JPanel();
			GridBagLayout gbl_panel = new GridBagLayout();
			gbl_panel.columnWidths = new int[]{156, 115, 127, 0};
			gbl_panel.rowHeights = new int[]{65, 22, 33, 21, 21, 0};
			gbl_panel.columnWeights = new double[]{0.0, 0.0, 0.0, Double.MIN_VALUE};
			gbl_panel.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
			panel.setLayout(gbl_panel);
			GridBagConstraints gbc_lbTitulo = new GridBagConstraints();
			gbc_lbTitulo.anchor = GridBagConstraints.NORTH;
			gbc_lbTitulo.insets = new Insets(0, 0, 5, 0);
			gbc_lbTitulo.gridwidth = 2;
			gbc_lbTitulo.gridx = 1;
			gbc_lbTitulo.gridy = 1;
			panel.add(getLbTitulo(), gbc_lbTitulo);
			GridBagConstraints gbc_btAniadirEmpleados = new GridBagConstraints();
			gbc_btAniadirEmpleados.anchor = GridBagConstraints.NORTHWEST;
			gbc_btAniadirEmpleados.insets = new Insets(0, 0, 5, 5);
			gbc_btAniadirEmpleados.gridx = 1;
			gbc_btAniadirEmpleados.gridy = 3;
			panel.add(getBtAniadirEmpleados(), gbc_btAniadirEmpleados);
			GridBagConstraints gbc_btModificarEmpleados = new GridBagConstraints();
			gbc_btModificarEmpleados.anchor = GridBagConstraints.NORTHWEST;
			gbc_btModificarEmpleados.insets = new Insets(0, 0, 5, 0);
			gbc_btModificarEmpleados.gridx = 2;
			gbc_btModificarEmpleados.gridy = 3;
			panel.add(getBtModificarEmpleados(), gbc_btModificarEmpleados);
			GridBagConstraints gbc_btCompraEntradas = new GridBagConstraints();
			gbc_btCompraEntradas.anchor = GridBagConstraints.NORTHWEST;
			gbc_btCompraEntradas.insets = new Insets(0, 0, 0, 5);
			gbc_btCompraEntradas.gridx = 1;
			gbc_btCompraEntradas.gridy = 4;
			panel.add(getBtCompraEntradas(), gbc_btCompraEntradas);
			GridBagConstraints gbc_btAniadirEquipos = new GridBagConstraints();
			gbc_btAniadirEquipos.anchor = GridBagConstraints.NORTH;
			gbc_btAniadirEquipos.fill = GridBagConstraints.HORIZONTAL;
			gbc_btAniadirEquipos.gridx = 2;
			gbc_btAniadirEquipos.gridy = 4;
			panel.add(getBtAniadirEquipos(), gbc_btAniadirEquipos);
		}
		return panel;
	}
	private JLabel getLbTitulo() {
		if (lbTitulo == null) {
			lbTitulo = new JLabel("IPS PL3 Equipo 2");
			lbTitulo.setFont(new Font("Arial", Font.BOLD, 18));
		}
		return lbTitulo;
	}
	private JButton getBtModificarEmpleados() {
		if (btModificarEmpleados == null) {
			btModificarEmpleados = new JButton("Modificar Empleados");
			btModificarEmpleados.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					SwingEditarEmpleados sw = new SwingEditarEmpleados(serviceManager);
					sw.setVisible(true);
				}
			});
		}
		return btModificarEmpleados;
	}
	private JButton getBtAniadirEmpleados() {
		if (btAniadirEmpleados == null) {
			btAniadirEmpleados = new JButton("Añadir Empleados");
			btAniadirEmpleados.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					SwingAniadirEmpleados sw = new SwingAniadirEmpleados(serviceManager);
					sw.setVisible(true);
				}
			});
		}
		return btAniadirEmpleados;
	}
	private JButton getBtCompraEntradas() {
		if (btCompraEntradas == null) {
			btCompraEntradas = new JButton("Comprar Entradas");
			btCompraEntradas.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					SwingCompraEntradas sw = new SwingCompraEntradas(serviceManager);
					sw.setVisible(true);
				}
			});
		}
		return btCompraEntradas;
	}
	private JButton getBtAniadirEquipos() {
		if (btAniadirEquipos == null) {
			btAniadirEquipos = new JButton("Añadir Equipos");
			btAniadirEquipos.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					SwingAnadirEquipos sw = new SwingAnadirEquipos(serviceManager);
					sw.setVisible(true);
				}
			});
		}
		return btAniadirEquipos;
	}
}
