package ips.ui.partidos;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;

import ips.model.Partido;
import ips.service.PartidosService;

public class SwingCronicaPartidos extends JDialog {

	private static final long serialVersionUID = 1L;
	private JPanel panel;
	private JLabel lblTitulo;
	private JPanel panel_1;
	private JPanel ventana1;
	private JPanel panel_2;
	private JScrollPane scrollPane;
	private JTable partidos;
	private JPanel panel_3;
	private JPanel panel_4;
	private JButton btnSeleeccionarPartido;
	private JPanel panel_5;
	private JLabel lblTitulo2;
	private JPanel panel_6;
	private JPanel panel_7;
	private JPanel panel_8;
	private JLabel lblPartido_1;
	private JLabel lblPartidoAct_1;
	private JLabel lblResultado;
	private JSpinner spinnerLocal;
	private JLabel lblNewLabel;
	private JSpinner spinnerVisitante;
	private JPanel panel_9;
	private JButton btnSiguiente;
	private JButton btnAtras;
	private JPanel ventana2;
	private JPanel panel_10;
	private JScrollPane scrollPane_1;
	private JTable tableJugadores;
	private JPanel panel_11;
	private JButton btnSeleccionaJugador;
	private JPanel panel_12;
	private JPanel panel_13;
	private JLabel lblMinutos;
	private JSpinner spinnerMinutos;
	private JPanel panel_14;
	private JLabel lblGoles;
	private JSpinner spinnerMinutos_1;
	private JPanel panel_15;
	private JPanel panel_16;
	private JPanel panel_17;
	private JPanel panel_18;
	private JPanel panel_19;
	private JPanel panel_20;
	private JButton btnConfirmar;
	private JButton btnSalir;
	private JLabel lblFaltasProvocadas;
	private JSpinner spinnerMinutos_5;
	private JLabel lblFaltasRecibidas;
	private JSpinner spinnerMinutos_4;
	private JLabel lblRojas;
	private JSpinner spinnerMinutos_3;
	private JLabel lblAmarillas;
	private JSpinner spinnerMinutos_2;
	private JLabel lblAsistencias;
	private JSpinner spinnerMinutos_2_1;
	private PartidosService partidosService;


	/**
	 * Create the dialog.
	 */
	public SwingCronicaPartidos(PartidosService partidosService) {
		this.partidosService = partidosService;
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 600, 400);
		setLocationRelativeTo(null);
		getContentPane().add(getPanel(), BorderLayout.NORTH);
		getContentPane().add(getPanel_1(), BorderLayout.CENTER);
		rellenarPartidosDisputados();
	}

	private void rellenarPartidosDisputados() {
		DefaultTableModel tableModel = (DefaultTableModel) getTablePartidos().getModel();
		tableModel.setRowCount(0);
		for (Partido partido: partidosService.getPartidosDisputados()) {
			Object[] rowData = {
	                partido.getEquipoLocal().getNombre(), 
	                partido.getEquipoVisitante().getNombre(),  
	                partido.getFecha(),
	                partido.getHora()
	            };
	            tableModel.addRow(rowData);  
		}
	}

	private JPanel getPanel() {
		if (panel == null) {
			panel = new JPanel();
			panel.add(getLblTitulo());
		}
		return panel;
	}
	private JLabel getLblTitulo() {
		if (lblTitulo == null) {
			lblTitulo = new JLabel("Crónica del Partido");
			lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 24));
		}
		return lblTitulo;
	}
	private JPanel getPanel_1() {
		if (panel_1 == null) {
			panel_1 = new JPanel();
			panel_1.setLayout(new CardLayout(0, 0));
			panel_1.add(getVentana1(), "name_31300408383100");
			panel_1.add(getVentana2(), "name_32957258851000");
		}
		return panel_1;
	}
	private JPanel getVentana1() {
		if (ventana1 == null) {
			ventana1 = new JPanel();
			ventana1.setLayout(new BorderLayout(0, 0));
			ventana1.add(getPanel_2(), BorderLayout.WEST);
			ventana1.add(getPanel_3(), BorderLayout.CENTER);
		}
		return ventana1;
	}
	private JPanel getPanel_2() {
		if (panel_2 == null) {
			panel_2 = new JPanel();
			panel_2.setLayout(new BorderLayout(0, 0));
			panel_2.add(getScrollPane());
			panel_2.add(getPanel_4(), BorderLayout.SOUTH);
			panel_2.add(getPanel_5(), BorderLayout.NORTH);
		}
		return panel_2;
	}
	private JScrollPane getScrollPane() {
		if (scrollPane == null) {
			scrollPane = new JScrollPane();
			scrollPane.setPreferredSize(new Dimension(350, 200));
			scrollPane.setViewportView(getTablePartidos());
		}
		return scrollPane;
	}
	private JTable getTablePartidos() {
		if (partidos == null) {
			partidos = new JTable();
			partidos.getTableHeader().setReorderingAllowed(false);
			partidos.setPreferredScrollableViewportSize(new Dimension(600, 400));
			partidos.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"Equipo Local", "Equipo Visitante", "Fecha", "Hora"
				}
			){
				 /**
				 * 
				 */
				private static final long serialVersionUID = 1L;

				@Override
				    public boolean isCellEditable(int row, int column) {
				        return false;  // Ninguna celda es editable
				    }
			});
		}
		return partidos;
	}
	private JPanel getPanel_3() {
		if (panel_3 == null) {
			panel_3 = new JPanel();
			panel_3.setLayout(new GridLayout(4, 1, 0, 0));
			panel_3.add(getPanel_6());
			panel_3.add(getPanel_7());
			panel_3.add(getPanel_8());
			panel_3.add(getPanel_9());
		}
		return panel_3;
	}
	private JPanel getPanel_4() {
		if (panel_4 == null) {
			panel_4 = new JPanel();
			panel_4.add(getBtnSeleeccionarPartido());
		}
		return panel_4;
	}
	private JButton getBtnSeleeccionarPartido() {
		if (btnSeleeccionarPartido == null) {
			btnSeleeccionarPartido = new JButton("Seleeccionar Partido");
			btnSeleeccionarPartido.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnSeleeccionarPartido;
	}
	private JPanel getPanel_5() {
		if (panel_5 == null) {
			panel_5 = new JPanel();
			panel_5.add(getLblTitulo2());
		}
		return panel_5;
	}
	private JLabel getLblTitulo2() {
		if (lblTitulo2 == null) {
			lblTitulo2 = new JLabel("Partidos Disputados");
			lblTitulo2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		}
		return lblTitulo2;
	}
	private JPanel getPanel_6() {
		if (panel_6 == null) {
			panel_6 = new JPanel();
		}
		return panel_6;
	}
	private JPanel getPanel_7() {
		if (panel_7 == null) {
			panel_7 = new JPanel();
			panel_7.add(getLblPartido_1());
			panel_7.add(getLblPartidoAct_1());
		}
		return panel_7;
	}
	private JPanel getPanel_8() {
		if (panel_8 == null) {
			panel_8 = new JPanel();
			panel_8.add(getLblResultado());
			panel_8.add(getSpinnerLocal());
			panel_8.add(getLblNewLabel());
			panel_8.add(getSpinnerVisitante());
		}
		return panel_8;
	}
	private JLabel getLblPartido_1() {
		if (lblPartido_1 == null) {
			lblPartido_1 = new JLabel("Partido:");
			lblPartido_1.setPreferredSize(new Dimension(45, 13));
			lblPartido_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblPartido_1;
	}
	private JLabel getLblPartidoAct_1() {
		if (lblPartidoAct_1 == null) {
			lblPartidoAct_1 = new JLabel("");
			lblPartidoAct_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblPartidoAct_1;
	}
	private JLabel getLblResultado() {
		if (lblResultado == null) {
			lblResultado = new JLabel("Resultado:");
			lblResultado.setPreferredSize(new Dimension(60, 13));
			lblResultado.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblResultado;
	}
	private JSpinner getSpinnerLocal() {
		if (spinnerLocal == null) {
			spinnerLocal = new JSpinner();
			spinnerLocal.setModel(new SpinnerNumberModel(Integer.valueOf(0), Integer.valueOf(0), null, Integer.valueOf(1)));
		}
		return spinnerLocal;
	}
	private JLabel getLblNewLabel() {
		if (lblNewLabel == null) {
			lblNewLabel = new JLabel(":");
		}
		return lblNewLabel;
	}
	private JSpinner getSpinnerVisitante() {
		if (spinnerVisitante == null) {
			spinnerVisitante = new JSpinner();
			spinnerVisitante.setModel(new SpinnerNumberModel(Integer.valueOf(0), Integer.valueOf(0), null, Integer.valueOf(1)));
		}
		return spinnerVisitante;
	}
	private JPanel getPanel_9() {
		if (panel_9 == null) {
			panel_9 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_9.getLayout();
			flowLayout.setVgap(35);
			panel_9.add(getBtnSiguiente());
			panel_9.add(getBtnAtras());
		}
		return panel_9;
	}
	private JButton getBtnSiguiente() {
		if (btnSiguiente == null) {
			btnSiguiente = new JButton("Siguiente");
			btnSiguiente.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnSiguiente;
	}
	private JButton getBtnAtras() {
		if (btnAtras == null) {
			btnAtras = new JButton("Atras");
			btnAtras.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnAtras;
	}
	private JPanel getVentana2() {
		if (ventana2 == null) {
			ventana2 = new JPanel();
			ventana2.setLayout(new BorderLayout(0, 0));
			ventana2.add(getPanel_10(), BorderLayout.WEST);
			ventana2.add(getPanel_12(), BorderLayout.CENTER);
		}
		return ventana2;
	}
	private JPanel getPanel_10() {
		if (panel_10 == null) {
			panel_10 = new JPanel();
			panel_10.setLayout(new BorderLayout(0, 0));
			panel_10.add(getScrollPane_1());
			panel_10.add(getPanel_11(), BorderLayout.SOUTH);
		}
		return panel_10;
	}
	private JScrollPane getScrollPane_1() {
		if (scrollPane_1 == null) {
			scrollPane_1 = new JScrollPane();
			scrollPane_1.setPreferredSize(new Dimension(350, 200));
			scrollPane_1
			.setViewportView(getTableJugadores());
		}
		return scrollPane_1;
	}
	private JTable getTableJugadores() {
		if (tableJugadores == null) {
			tableJugadores = new JTable();
			tableJugadores.getTableHeader().setReorderingAllowed(false);
			tableJugadores.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"DNI", "Nombre", "Apellidos"
				}
			){
				 /**
				 * 
				 */
				private static final long serialVersionUID = 1L;

				@Override
				    public boolean isCellEditable(int row, int column) {
				        return false;  // Ninguna celda es editable
				    }
			});
		}
		return tableJugadores;
	}
	private JPanel getPanel_11() {
		if (panel_11 == null) {
			panel_11 = new JPanel();
			panel_11.add(getBtnSeleccionaJugador());
		}
		return panel_11;
	}
	private JButton getBtnSeleccionaJugador() {
		if (btnSeleccionaJugador == null) {
			btnSeleccionaJugador = new JButton("Seleccionar Jugador");
			btnSeleccionaJugador.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnSeleccionaJugador;
	}
	private JPanel getPanel_12() {
		if (panel_12 == null) {
			panel_12 = new JPanel();
			panel_12.setLayout(new GridLayout(8, 1, 0, 0));
			panel_12.add(getPanel_13());
			panel_12.add(getPanel_14());
			panel_12.add(getPanel_15());
			panel_12.add(getPanel_16());
			panel_12.add(getPanel_17());
			panel_12.add(getPanel_18());
			panel_12.add(getPanel_19());
			panel_12.add(getPanel_20());
		}
		return panel_12;
	}
	private JPanel getPanel_13() {
		if (panel_13 == null) {
			panel_13 = new JPanel();
			panel_13.add(getLblMinutos());
			panel_13.add(getSpinnerMinutos());
		}
		return panel_13;
	}
	private JLabel getLblMinutos() {
		if (lblMinutos == null) {
			lblMinutos = new JLabel("Minutos:");
			lblMinutos.setPreferredSize(new Dimension(50, 13));
			lblMinutos.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblMinutos;
	}
	private JSpinner getSpinnerMinutos() {
		if (spinnerMinutos == null) {
			spinnerMinutos = new JSpinner();
			spinnerMinutos.setModel(new SpinnerNumberModel(0, 0, 90, 1));
		}
		return spinnerMinutos;
	}
	private JPanel getPanel_14() {
		if (panel_14 == null) {
			panel_14 = new JPanel();
			panel_14.add(getLblGoles());
			panel_14.add(getSpinnerMinutos_1());
		}
		return panel_14;
	}
	private JLabel getLblGoles() {
		if (lblGoles == null) {
			lblGoles = new JLabel("Goles:");
			lblGoles.setPreferredSize(new Dimension(50, 13));
			lblGoles.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblGoles;
	}
	private JSpinner getSpinnerMinutos_1() {
		if (spinnerMinutos_1 == null) {
			spinnerMinutos_1 = new JSpinner();
			spinnerMinutos_1.setModel(new SpinnerNumberModel(0, 0, 90, 1));
		}
		return spinnerMinutos_1;
	}
	private JPanel getPanel_15() {
		if (panel_15 == null) {
			panel_15 = new JPanel();
			panel_15.add(getLblAmarillas_1_1());
			panel_15.add(getSpinnerMinutos_2_1_1());
		}
		return panel_15;
	}
	private JPanel getPanel_16() {
		if (panel_16 == null) {
			panel_16 = new JPanel();
			panel_16.add(getLblAmarillas_1());
			panel_16.add(getSpinnerMinutos_2_1());
		}
		return panel_16;
	}
	private JPanel getPanel_17() {
		if (panel_17 == null) {
			panel_17 = new JPanel();
			panel_17.add(getLblRojas_1());
			panel_17.add(getSpinnerMinutos_3_1());
		}
		return panel_17;
	}
	private JPanel getPanel_18() {
		if (panel_18 == null) {
			panel_18 = new JPanel();
			panel_18.add(getLblFaltasRecibidas_1());
			panel_18.add(getSpinnerMinutos_4_1());
		}
		return panel_18;
	}
	private JPanel getPanel_19() {
		if (panel_19 == null) {
			panel_19 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_19.getLayout();
			flowLayout.setVgap(10);
			panel_19.add(getLblFaltasProvocadas_1());
			panel_19.add(getSpinnerMinutos_5_1());
		}
		return panel_19;
	}
	private JPanel getPanel_20() {
		if (panel_20 == null) {
			panel_20 = new JPanel();
			panel_20.add(getBtnConfirmar_1());
			panel_20.add(getBtnSalir_1());
		}
		return panel_20;
	}
	private JButton getBtnConfirmar_1() {
		if (btnConfirmar == null) {
			btnConfirmar = new JButton("Confirmar");
			btnConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnConfirmar;
	}
	private JButton getBtnSalir_1() {
		if (btnSalir == null) {
			btnSalir = new JButton("Salir");
			btnSalir.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnSalir;
	}
	private JLabel getLblFaltasProvocadas_1() {
		if (lblFaltasProvocadas == null) {
			lblFaltasProvocadas = new JLabel("Faltas provocadas:");
			lblFaltasProvocadas.setPreferredSize(new Dimension(100, 13));
			lblFaltasProvocadas.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblFaltasProvocadas;
	}
	private JSpinner getSpinnerMinutos_5_1() {
		if (spinnerMinutos_5 == null) {
			spinnerMinutos_5 = new JSpinner();
		}
		return spinnerMinutos_5;
	}
	private JLabel getLblFaltasRecibidas_1() {
		if (lblFaltasRecibidas == null) {
			lblFaltasRecibidas = new JLabel("Faltas recibidas:");
			lblFaltasRecibidas.setPreferredSize(new Dimension(90, 13));
			lblFaltasRecibidas.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblFaltasRecibidas;
	}
	private JSpinner getSpinnerMinutos_4_1() {
		if (spinnerMinutos_4 == null) {
			spinnerMinutos_4 = new JSpinner();
		}
		return spinnerMinutos_4;
	}
	private JLabel getLblRojas_1() {
		if (lblRojas == null) {
			lblRojas = new JLabel("Rojas:");
			lblRojas.setPreferredSize(new Dimension(50, 13));
			lblRojas.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblRojas;
	}
	private JSpinner getSpinnerMinutos_3_1() {
		if (spinnerMinutos_3 == null) {
			spinnerMinutos_3 = new JSpinner();
		}
		return spinnerMinutos_3;
	}
	private JLabel getLblAmarillas_1() {
		if (lblAmarillas == null) {
			lblAmarillas = new JLabel("Amarillas:");
			lblAmarillas.setPreferredSize(new Dimension(50, 13));
			lblAmarillas.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblAmarillas;
	}
	private JSpinner getSpinnerMinutos_2_1() {
		if (spinnerMinutos_2 == null) {
			spinnerMinutos_2 = new JSpinner();
		}
		return spinnerMinutos_2;
	}
	private JLabel getLblAmarillas_1_1() {
		if (lblAsistencias == null) {
			lblAsistencias = new JLabel("Asistencias:");
			lblAsistencias.setPreferredSize(new Dimension(65, 13));
			lblAsistencias.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblAsistencias;
	}
	private JSpinner getSpinnerMinutos_2_1_1() {
		if (spinnerMinutos_2_1 == null) {
			spinnerMinutos_2_1 = new JSpinner();
			spinnerMinutos_2_1.setModel(new SpinnerNumberModel(0, 0, 30, 1));
		}
		return spinnerMinutos_2_1;
	}
}
