package ips.ui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import com.toedter.calendar.JDateChooser;

import ips.service.FacturaService;

import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTextPane;
import javax.swing.SwingConstants;
import java.awt.Component;

public class SwingHistorialVentas extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel panelSuperior;
	private JPanel panelFechas;
	private JPanel panel_2;
	private JLabel lblFechaInicio;
	private JDateChooser dcFechaInicio;
	private JLabel lblFechaFin;
	private JDateChooser dcFechaFinal;
	private JButton btnFiltrar;
	private JPanel panelDerecho;
	private JPanel panelIzq;
	private JScrollPane scrollPane;
	private JTable tableHistorial;
	private JTextPane textPane;
	private JPanel panelSur;
	private JPanel panel;
	private JPanel panelAtras;
	private JButton btnAtras;
	private JPanel panelCentral;
	private JPanel panel_1;
	private JPanel panel_3;
	private JLabel lblPrecio;
	private JLabel lblPrecioReal;
	private JLabel lbDolar;
	private FacturaService service;


	/**
	 * Create the frame.
	 * @param historialVentasService 
	 */
	public SwingHistorialVentas(FacturaService historialVentasService) {
		service = historialVentasService;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1067, 440);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.add(getPanelSuperior(), BorderLayout.NORTH);
		contentPane.add(getPanelDerecho(), BorderLayout.EAST);
		contentPane.add(getPanelIzq(), BorderLayout.WEST);
		contentPane.add(getPanelSur(), BorderLayout.SOUTH);
		contentPane.add(getPanelCentral(), BorderLayout.CENTER);
		rellenarTabla();
	}

	private void rellenarTabla() {
		DefaultTableModel tableModel = (DefaultTableModel) tableHistorial.getModel();
		tableModel.setRowCount(0);
		service.getFacturas();
	}

	private JPanel getPanelSuperior() {
		if (panelSuperior == null) {
			panelSuperior = new JPanel();
			panelSuperior.setLayout(new GridLayout(1, 2, 0, 0));
			panelSuperior.add(getPanelFechas());
			panelSuperior.add(getPanel_2());
		}
		return panelSuperior;
	}
	private JPanel getPanelFechas() {
		if (panelFechas == null) {
			panelFechas = new JPanel();
			panelFechas.add(getLblFechaInicio());
			panelFechas.add(getDcFechaInicio());
			panelFechas.add(getLblFechaFin());
			panelFechas.add(getDcFechaFinal());
			panelFechas.add(getBtnFiltrar());
		}
		return panelFechas;
	}
	private JPanel getPanel_2() {
		if (panel_2 == null) {
			panel_2 = new JPanel();
		}
		return panel_2;
	}
	private JLabel getLblFechaInicio() {
		if (lblFechaInicio == null) {
			lblFechaInicio = new JLabel("Fecha inicio:");
			lblFechaInicio.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblFechaInicio;
	}
	private JDateChooser getDcFechaInicio() {
		if (dcFechaInicio == null) {
			dcFechaInicio = new JDateChooser();
		}
		return dcFechaInicio;
	}
	private JLabel getLblFechaFin() {
		if (lblFechaFin == null) {
			lblFechaFin = new JLabel("Fecha final:");
			lblFechaFin.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblFechaFin;
	}
	private JDateChooser getDcFechaFinal() {
		if (dcFechaFinal == null) {
			dcFechaFinal = new JDateChooser();
		}
		return dcFechaFinal;
	}
	private JButton getBtnFiltrar() {
		if (btnFiltrar == null) {
			btnFiltrar = new JButton("Filtrar");
			btnFiltrar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnFiltrar;
	}
	private JPanel getPanelDerecho() {
		if (panelDerecho == null) {
			panelDerecho = new JPanel();
			panelDerecho.add(getTextPane());
		}
		return panelDerecho;
	}
	private JPanel getPanelIzq() {
		if (panelIzq == null) {
			panelIzq = new JPanel();
			panelIzq.add(getScrollPane());
			
		}
		return panelIzq;
	}
	private JScrollPane getScrollPane() {
		if (scrollPane == null) {
			scrollPane = new JScrollPane();
			scrollPane.setViewportView(getTableHistorial());
		}
		return scrollPane;
	}
	private JTable getTableHistorial() {
		if (tableHistorial == null) {
			tableHistorial = new JTable();
			tableHistorial.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"Concepto", "Fecha", "Total"
				}
			));
		}
		return tableHistorial;
	}
	private JTextPane getTextPane() {
		if (textPane == null) {
			textPane = new JTextPane();
			textPane.setPreferredSize(new Dimension(400, 200));  // Ancho: 300, Alto: 200
		}
		return textPane;
	}
	private JPanel getPanelSur() {
		if (panelSur == null) {
			panelSur = new JPanel();
			panelSur.setLayout(new GridLayout(1, 2, 0, 0));
			panelSur.add(getPanel());
			panelSur.add(getPanelAtras());
		}
		return panelSur;
	}
	private JPanel getPanel() {
		if (panel == null) {
			panel = new JPanel();
		}
		return panel;
	}
	private JPanel getPanelAtras() {
		if (panelAtras == null) {
			panelAtras = new JPanel();
			panelAtras.add(getBtnAtras());
		}
		return panelAtras;
	}
	private JButton getBtnAtras() {
		if (btnAtras == null) {
			btnAtras = new JButton("Atras");
			btnAtras.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnAtras;
	}
	private JPanel getPanelCentral() {
		if (panelCentral == null) {
			panelCentral = new JPanel();
			panelCentral.setLayout(new GridLayout(3, 1, 0, 0));
			panelCentral.add(getPanel_1());
			panelCentral.add(getPanel_3());
		}
		return panelCentral;
	}
	private JPanel getPanel_1() {
		if (panel_1 == null) {
			panel_1 = new JPanel();
		}
		return panel_1;
	}
	private JPanel getPanel_3() {
		if (panel_3 == null) {
			panel_3 = new JPanel();
			panel_3.add(getLblPrecio());
			panel_3.add(getLblPrecioReal());
			panel_3.add(getLbDolar());
		}
		return panel_3;
	}
	private JLabel getLblPrecio() {
		if (lblPrecio == null) {
			lblPrecio = new JLabel("Precio:");
			lblPrecio.setFont(new Font("Tahoma", Font.PLAIN, 18));
		}
		return lblPrecio;
	}
	private JLabel getLblPrecioReal() {
		if (lblPrecioReal == null) {
			lblPrecioReal = new JLabel("0");
			lblPrecioReal.setFont(new Font("Tahoma", Font.PLAIN, 18));
		}
		return lblPrecioReal;
	}
	private JLabel getLbDolar() {
		if (lbDolar == null) {
			lbDolar = new JLabel("$");
			lbDolar.setFont(new Font("Tahoma", Font.PLAIN, 18));
		}
		return lbDolar;
	}
}
