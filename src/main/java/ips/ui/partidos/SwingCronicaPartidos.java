package ips.ui.partidos;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;

import ips.model.Jugador;
import ips.model.Partido;
import ips.service.NoticiasService;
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
	private JLabel lblPartido;
	private JLabel lblPartidoAct;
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
	private JPanel panel_12;
	private JPanel panel_13;
	private JLabel lblMinutos;
	private JSpinner spinnerMinutos;
	private JPanel panel_14;
	private JLabel lblGoles;
	private JSpinner spinnerGoles;
	private JPanel panel_15;
	private JPanel panel_16;
	private JPanel panel_17;
	private JPanel panel_18;
	private JPanel panel_19;
	private JPanel panel_20;
	private JButton btnConfirmar;
	private JButton btnSalir;
	private JLabel lblFaltasProvocadas;
	private JSpinner spinnerFaltasProvocadas;
	private JLabel lblFaltasRecibidas;
	private JSpinner spinnerFaltasRecibidas;
	private JLabel lblRojas;
	private JSpinner spinnerRojas;
	private JLabel lblAmarillas;
	private JSpinner spinnerAmarillas;
	private JLabel lblAsistencias;
	private JSpinner spinnerAsistencias;
	private PartidosService partidosService;
	private JPanel panel_21;
	private JPanel panel_22;
	private JButton btnSeleccionaJugador;
	private JLabel lblJugador;
	private JLabel lblJugadorReal;
	private JButton btnGrabadDatos;
	private NoticiasService noticiasService;


	/**
	 * Create the dialog.
	 */
	public SwingCronicaPartidos(PartidosService partidosService, NoticiasService noticiasService) {
		this.noticiasService = noticiasService;
		this.partidosService = partidosService;
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 743, 400);
		setMinimumSize(new Dimension(400, 300));
		setLocationRelativeTo(null);
		getContentPane().add(getPanel(), BorderLayout.NORTH);
		getContentPane().add(getPanel_1(), BorderLayout.CENTER);
		partidosService.inicializar();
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
			panel_1.add(getVentana1(), "ventana1");
			panel_1.add(getVentana2(), "ventana2");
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
			scrollPane.setPreferredSize(new Dimension(550, 200));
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
			btnSeleeccionarPartido.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					seleccionarPartido();
				}
			});
			btnSeleeccionarPartido.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnSeleeccionarPartido;
	}
	
	public void seleccionarPartido() {
		 int filaSeleccionada = getTablePartidos().getSelectedRow(); 
		 if (filaSeleccionada != -1) {
			 getBtnSiguiente().setEnabled(true);
			 Partido partido = partidosService.partidoSeleccionado(filaSeleccionada);
			 getLblPartidoAct().setText(partido.getEquipoLocal().getNombre()
					 + " vs " + partido.getEquipoVisitante().getNombre());
		 }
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
			panel_7.add(getLblPartido());
			panel_7.add(getLblPartidoAct());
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
	private JLabel getLblPartido() {
		if (lblPartido == null) {
			lblPartido = new JLabel("Partido:");
			lblPartido.setPreferredSize(new Dimension(45, 13));
			lblPartido.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblPartido;
	}
	private JLabel getLblPartidoAct() {
		if (lblPartidoAct == null) {
			lblPartidoAct = new JLabel("");
			lblPartidoAct.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblPartidoAct;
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
			flowLayout.setVgap(50);
			panel_9.add(getBtnSiguiente());
			panel_9.add(getBtnAtras());
		}
		return panel_9;
	}
	private JButton getBtnSiguiente() {
		if (btnSiguiente == null) {
			btnSiguiente = new JButton("Siguiente");
			btnSiguiente.setEnabled(false);
			btnSiguiente.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					CardLayout cl = (CardLayout) (getPanel_1().getLayout());
				    cl.show(getPanel_1(), "ventana2");
				    rellenarTablaJugadores();
					partidosService.grabarResultado((int)getSpinnerLocal().getValue(),
							(int)getSpinnerVisitante().getValue());
				}
			});
			btnSiguiente.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnSiguiente;
	}
	
	private void rellenarTablaJugadores() {
		DefaultTableModel tableModel = (DefaultTableModel) getTableJugadores().getModel();
		tableModel.setRowCount(0);
		for (Jugador jugador: partidosService.getPartidoSeleccionado().getEquipoLocal().getJugadores()) {
			Object[] rowData = {
	                jugador.getDni(),
	                jugador.getNombre(), 
	                jugador.getApellido() 
	            };
	            tableModel.addRow(rowData);  
		}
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
			scrollPane_1.setPreferredSize(new Dimension(550, 200));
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
			panel_11.setLayout(new GridLayout(0, 2, 0, 0));
			panel_11.add(getPanel_21());
			panel_11.add(getPanel_22());
		}
		return panel_11;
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
			panel_14.add(getSpinnerGoles());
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
	private JSpinner getSpinnerGoles() {
		if (spinnerGoles == null) {
			spinnerGoles = new JSpinner();
			spinnerGoles.setModel(new SpinnerNumberModel(0, 0, 90, 1));
		}
		return spinnerGoles;
	}
	private JPanel getPanel_15() {
		if (panel_15 == null) {
			panel_15 = new JPanel();
			panel_15.add(getLblAmarillas_1_1());
			panel_15.add(getSpinnerAsistencias());
		}
		return panel_15;
	}
	private JPanel getPanel_16() {
		if (panel_16 == null) {
			panel_16 = new JPanel();
			panel_16.add(getLblAmarillas_1());
			panel_16.add(getSpinnerAmarillas());
		}
		return panel_16;
	}
	private JPanel getPanel_17() {
		if (panel_17 == null) {
			panel_17 = new JPanel();
			panel_17.add(getLblRojas_1());
			panel_17.add(getSpinnerRojas());
		}
		return panel_17;
	}
	private JPanel getPanel_18() {
		if (panel_18 == null) {
			panel_18 = new JPanel();
			panel_18.add(getLblFaltasRecibidas_1());
			panel_18.add(getSpinnerFaltasRecibidas());
		}
		return panel_18;
	}
	private JPanel getPanel_19() {
		if (panel_19 == null) {
			panel_19 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_19.getLayout();
			flowLayout.setVgap(10);
			panel_19.add(getLblFaltasProvocadas_1());
			panel_19.add(getSpinnerFaltasProvocadas());
		}
		return panel_19;
	}
	private JPanel getPanel_20() {
		if (panel_20 == null) {
			panel_20 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_20.getLayout();
			flowLayout.setVgap(10);
			panel_20.add(getBtnGrabadDatos());
			panel_20.add(getBtnSalir_1());
		}
		return panel_20;
	}
	private JButton getBtnConfirmar() {
		if (btnConfirmar == null) {
			btnConfirmar = new JButton("Confirmar");
			btnConfirmar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					if (((int)getSpinnerLocal().getValue() >= partidosService.golesEquipo() + 
							(int)getSpinnerGoles().getValue())){
						if ((int)getSpinnerMinutos().getValue() == 0 &&
							    ((int)getSpinnerGoles().getValue() > 0 ||
							     (int)getSpinnerAsistencias().getValue() > 0 ||
							     (int)getSpinnerAmarillas().getValue() > 0 ||
							     (int)getSpinnerRojas().getValue() > 0 ||
							     (int)getSpinnerFaltasProvocadas().getValue() > 0 ||
							     (int)getSpinnerFaltasRecibidas().getValue() > 0)) {
							JOptionPane.showMessageDialog(null, "No es posible que un jugador tenga varias estadísticas\n"
									+ "con 0 minutos jugados", "error", JOptionPane.ERROR_MESSAGE);
						}
						else {
							getBtnGrabadDatos().setEnabled(true);
							JOptionPane.showMessageDialog(null, "Se han registrado las estadísticas");
							Jugador jugador = partidosService.getJugadorSeleccionado();
							jugador.setMinutos((int)getSpinnerMinutos().getValue());
							jugador.setGoles((int)getSpinnerGoles().getValue());
							jugador.setAsistencias((int)getSpinnerAsistencias().getValue());
							jugador.setAmarillas((int)getSpinnerAmarillas().getValue());
							jugador.setRojas((int)getSpinnerRojas().getValue());
							jugador.setFaltasProvocadas((int)getSpinnerFaltasProvocadas().getValue());
							jugador.setFaltasRecibidas((int)getSpinnerFaltasRecibidas().getValue());
							partidosService.jugadorRegistrado();
							getBtnConfirmar().setEnabled(false);
						}
						
					} else {
						int goles = (int)getSpinnerGoles().getValue() + partidosService.golesEquipo();
						JOptionPane.showMessageDialog(null, "No es posible que el resultado del partido sea " 
								+ partidosService.getPartidoSeleccionado().getResultado() +"\n"
								+ "y que el equipo local marcará "  +  goles, "error", JOptionPane.ERROR_MESSAGE);
					}
							
				}
			});
			btnConfirmar.setEnabled(false);
			btnConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnConfirmar;
	}
	
	public void inicializarSpinners() {
		getSpinnerLocal().setValue(0);
		getSpinnerVisitante().setValue(0);
		getSpinnerMinutos().setValue(0);
		getSpinnerGoles().setValue(0);
		getSpinnerAsistencias().setValue(0);
		getSpinnerAmarillas().setValue(0);
		getSpinnerRojas().setValue(0);
		getSpinnerFaltasProvocadas().setValue(0);
		getSpinnerFaltasRecibidas().setValue(0);
	}
	private JButton getBtnSalir_1() {
		if (btnSalir == null) {
			btnSalir = new JButton("Salir");
			btnSalir.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					int value = JOptionPane.showConfirmDialog(getPanel_1(), "¿Está seguro de salir?\nVolverá al menú principal");
					if(value==JOptionPane.OK_OPTION) {
						dispose();
					}
				}
			});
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
	private JSpinner getSpinnerFaltasProvocadas() {
		if (spinnerFaltasProvocadas == null) {
			spinnerFaltasProvocadas = new JSpinner();
		}
		return spinnerFaltasProvocadas;
	}
	private JLabel getLblFaltasRecibidas_1() {
		if (lblFaltasRecibidas == null) {
			lblFaltasRecibidas = new JLabel("Faltas recibidas:");
			lblFaltasRecibidas.setPreferredSize(new Dimension(90, 13));
			lblFaltasRecibidas.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblFaltasRecibidas;
	}
	private JSpinner getSpinnerFaltasRecibidas() {
		if (spinnerFaltasRecibidas == null) {
			spinnerFaltasRecibidas = new JSpinner();
		}
		return spinnerFaltasRecibidas;
	}
	private JLabel getLblRojas_1() {
		if (lblRojas == null) {
			lblRojas = new JLabel("Rojas:");
			lblRojas.setPreferredSize(new Dimension(50, 13));
			lblRojas.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblRojas;
	}
	private JSpinner getSpinnerRojas() {
		if (spinnerRojas == null) {
			spinnerRojas = new JSpinner();
		}
		return spinnerRojas;
	}
	private JLabel getLblAmarillas_1() {
		if (lblAmarillas == null) {
			lblAmarillas = new JLabel("Amarillas:");
			lblAmarillas.setPreferredSize(new Dimension(50, 13));
			lblAmarillas.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblAmarillas;
	}
	private JSpinner getSpinnerAmarillas() {
		if (spinnerAmarillas == null) {
			spinnerAmarillas = new JSpinner();
		}
		return spinnerAmarillas;
	}
	private JLabel getLblAmarillas_1_1() {
		if (lblAsistencias == null) {
			lblAsistencias = new JLabel("Asistencias:");
			lblAsistencias.setPreferredSize(new Dimension(65, 13));
			lblAsistencias.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblAsistencias;
	}
	private JSpinner getSpinnerAsistencias() {
		if (spinnerAsistencias == null) {
			spinnerAsistencias = new JSpinner();
			spinnerAsistencias.setModel(new SpinnerNumberModel(0, 0, 30, 1));
		}
		return spinnerAsistencias;
	}
	private JPanel getPanel_21() {
		if (panel_21 == null) {
			panel_21 = new JPanel();
			panel_21.add(getBtnSeleccionaJugador_1());
			panel_21.add(getBtnConfirmar());
		}
		return panel_21;
	}
	private JPanel getPanel_22() {
		if (panel_22 == null) {
			panel_22 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_22.getLayout();
			flowLayout.setAlignment(FlowLayout.LEFT);
			flowLayout.setVgap(10);
			panel_22.add(getLblJugador());
			panel_22.add(getLblJugadorReal());
		}
		return panel_22;
	}
	private JButton getBtnSeleccionaJugador_1() {
		if (btnSeleccionaJugador == null) {
			btnSeleccionaJugador = new JButton("Seleccionar Jugador");
			btnSeleccionaJugador.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					seleccionarJugador();
				}
			});
			btnSeleccionaJugador.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnSeleccionaJugador;
	}
	
	private void seleccionarJugador() {
		int filaSeleccionada = getTableJugadores().getSelectedRow(); 
		if (filaSeleccionada != -1) {		
			getBtnConfirmar().setEnabled(true);
			Jugador jugador = partidosService.jugadorSeleccionado(filaSeleccionada);
			getLblJugadorReal().setText(jugador.getNombre() + " " + jugador.getApellido());
			setSpinners();
		}
	}
	private void setSpinners() {
		Jugador jugador = partidosService.getJugadorSeleccionado();
		getSpinnerMinutos().setValue(jugador.getMinutos());
		getSpinnerGoles().setValue(jugador.getGoles());
		getSpinnerAsistencias().setValue(jugador.getAsistencias());
		getSpinnerAmarillas().setValue(jugador.getAmarillas());
		getSpinnerRojas().setValue(jugador.getRojas());
		getSpinnerFaltasProvocadas().setValue(jugador.getFaltasProvocadas());
		getSpinnerFaltasRecibidas().setValue(jugador.getFaltasRecibidas());
	}

	private JLabel getLblJugador() {
		if (lblJugador == null) {
			lblJugador = new JLabel("Jugador:");
			lblJugador.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblJugador;
	}
	private JLabel getLblJugadorReal() {
		if (lblJugadorReal == null) {
			lblJugadorReal = new JLabel("");
			lblJugadorReal.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblJugadorReal;
	}
	private JButton getBtnGrabadDatos() {
		if (btnGrabadDatos == null) {
			btnGrabadDatos = new JButton("Grabar");
			btnGrabadDatos.setEnabled(false);
			btnGrabadDatos.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					if (partidosService.golesEquipo() < (int)getSpinnerLocal().getValue()) {
							JOptionPane.showMessageDialog(null, "El equipo local ha metido " + (int)getSpinnerLocal().getValue()
									+ " goles.\nY solo se han registrado estos goles " + partidosService.golesEquipo()
									+ " de jugadores del equipo", "error", JOptionPane.ERROR_MESSAGE);
					} else {
						JOptionPane.showMessageDialog(null, "Se ha creado una crónica del partido");
						partidosService.grabarEstadisticas();
						noticiasService.addNoticia(partidosService.getPartidoSeleccionado().getEquipoLocal().getNombre() +
								 " vs " + partidosService.getPartidoSeleccionado().getEquipoVisitante().getNombre(), 
								 partidosService.getCronica(), "src/main/java/ips/img/logo.png");
						inicializarSpinners();
					}	
				}
			});
			btnGrabadDatos.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnGrabadDatos;
	}
}
