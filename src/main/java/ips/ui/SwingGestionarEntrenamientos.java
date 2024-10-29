
package ips.ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;

import ips.service.EmpleadosService;
import net.miginfocom.swing.MigLayout;

public class SwingGestionarEntrenamientos extends JDialog {

	/**
	 * 
	 */
	private EmpleadosService service;
	private boolean campoElegido;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private CardLayout layout;
	private JPanel panelPrincipal;
	private JPanel panelDatos;
	private JButton btnContinuar;
	private JPanel panelInstalacionesDisponiblesHorario;
	private JDateChooser dcFechaInicio;
	private JLabel lblSelecionarDiaReserva;
	private JPanel panelHoraInicioSpinner;
	private JSpinner spHoraIni;
	private JLabel lb1;
	private JSpinner spMinIni;
	private JLabel lblSeleccionarHoraInicio;
	private JLabel lblSeleccionarHoraFinal;
	private JPanel panelHoraFinSpinner;
	private JSpinner spHoraFin;
	private JLabel lb1_1;
	private JSpinner spMinFin;
	private JLabel lblDiaEntramiento;
	private JButton btnsalir;
	private JPanel panelEquipos;
	private JScrollPane panelTablaEquipos;
	private JTable tableEquipos;
	private JPanel panelEquipoElegido;
	private JLabel lblEquipoElegido;
	private JTextField txtEquipoElegido;
	private JScrollPane panelTablaInstalaciones;
	private JTable tableInstalaciones;
	private JLabel lblEquiposDisponibles;
	private JLabel lblInstalacionesDisponibles;

	/**
	 * Create the frame.
	 * 
	 * @param serviceManager
	 */
	public SwingGestionarEntrenamientos(EmpleadosService serviceManager) {
		this.service = serviceManager;
		setBounds(100, 100, 1000, 350);
		setMinimumSize(new Dimension(1100, 300));
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		this.setModal(true);

		this.layout = new CardLayout(0, 0);
		contentPane.setLayout(layout);
		contentPane.add(getPanelPrincipal(), "panelPrincipal");
		mostrarHorarios();
		configurarSpinners();
		this.rellenaEquiposDisponibles();
		campoElegido = false;
	}

	/////////////////////////////////////////////////////////////////////////////

	/**
	 * Rellena para los datos de fecha elegidos, las instalacines deportivas disponibles
	 * para asignar al entrenamiento.
	 */
	private void rellenaInstalacionesDisponibles() {
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "ID", "Nombre" };
		for (String col : columnas) {
			model.addColumn(col);
		}
		List<String[]> instalaciones = service.obtenerInstalacionesTable();
		for (String[] instalacion : instalaciones) {
			model.addRow(instalacion);
		}
		getTableInstalaciones().setModel(model);
	}
	
	/**
	 * Rellena la tabla de equipos disponibles con todos los equipos disponibles a
	 * disposicion del entrenador para asignar los horarios.
	 */	
	private void rellenaEquiposDisponibles() {
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "ID", "Nombre", "Categoría" };
		for (String col : columnas) {
			model.addColumn(col);
		}
		List<String[]> equipos = service.getEquipos();
		for (String[] equipo : equipos) {
			model.addRow(equipo);
		}
		
		DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        
		getTableEquipos().getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
		getTableEquipos().getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
		getTableEquipos().getColumnModel().getColumn(2).setCellRenderer(centerRenderer);

		getTableEquipos().setModel(model);
	}

	private void configurarSpinners() {
		spHoraIni.addChangeListener(e -> actualizarHoraFin());
		spMinIni.addChangeListener(e -> actualizarHoraFin());
	}

	private void actualizarHoraFin() {
		int horaIni = (Integer) spHoraIni.getValue();
		int minIni = (Integer) spMinIni.getValue();

		int nuevaHoraFin = horaIni;
		int nuevosMinFin = minIni + 60;

		if (nuevosMinFin >= 60) {
			nuevaHoraFin++;
			nuevosMinFin -= 60;
		}

		getSpHoraFin().setModel(new SpinnerNumberModel(nuevaHoraFin, nuevaHoraFin, 21, 1));
		JSpinner.DefaultEditor editor1 = (JSpinner.DefaultEditor) getSpHoraFin().getEditor();
		editor1.getTextField().setEditable(false);
		getSpHoraFin().setEditor(editor1);
		/////////////////////////////////////////////////////////////////////////
		getSpMinFin().setModel(new SpinnerNumberModel(nuevosMinFin, nuevosMinFin, 59, 1));
		JSpinner.DefaultEditor editor2 = (JSpinner.DefaultEditor) getSpMinFin().getEditor();
		editor2.getTextField().setEditable(false);
		getSpMinFin().setEditor(editor2);

		int horaFinActual = (Integer) getSpHoraFin().getValue();
		if (horaFinActual < nuevaHoraFin
				|| (horaFinActual == nuevaHoraFin && (Integer) getSpMinFin().getValue() < nuevosMinFin)) {
			getSpHoraFin().setValue(nuevaHoraFin);
			getSpMinFin().setValue(nuevosMinFin);
		}
	}

	/**
	 * Comprueba que los campos esten correctos en la seccion de datos de la reserva
	 * 
	 * @return
	 */
	private boolean comprobarCampos() {
//		if (getDcFechaInicio().getDate() == null) {
//			JOptionPane.showMessageDialog(contentPane, "No se ha seleccionado la fecha de la reserva", "Error",
//					JOptionPane.ERROR_MESSAGE);
//			return false;
//		}
//		if (getCbInstalaciones().getSelectedItem() == null) {
//			JOptionPane.showMessageDialog(contentPane, "No se ha seleccionado una instalacion", "Error",
//					JOptionPane.ERROR_MESSAGE);
//		}
		return true;
	}

	/**
	 * Comprueba que el dia elegido y a la hora elegida no haya ningun compromiso
	 * con ningun equipo.
	 * 
	 * @return
	 */
	private boolean comprobarFecha() {
//		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
//		int horaIni = (Integer) getSpHoraIni().getValue();
//		int minIni = (Integer) getSpMinIni().getValue();
//		int horaFin = (Integer) getSpHoraFin().getValue();
//		int minFin = (Integer) getSpMinFin().getValue();
//
//		if (service.comprobarFecha(sdf.format(getDcFechaInicio().getDate()), horaIni, minIni, horaFin, minFin,
//				getCbInstalaciones().getSelectedItem().toString().split("[\\[\\]]")[1])) {
//			JOptionPane.showMessageDialog(contentPane, "Se puede reservar el dia y hora seleccionados.", "Información",
//					JOptionPane.INFORMATION_MESSAGE);
//			return true;
//		} else {
//			JOptionPane.showMessageDialog(contentPane,
//					"No se puede reservar el dia y hora elegidos puesto que esta ocupado.", "Error",
//					JOptionPane.ERROR_MESSAGE);
//			return false;
//		}
		return true;
	}

	//////////////////////////////////////////////////////////////////////////////

	private JPanel getPanelPrincipal() {
		if (panelPrincipal == null) {
			panelPrincipal = new JPanel();
			panelPrincipal.setBackground(Color.WHITE);
			panelPrincipal.setLayout(new BorderLayout(0, 0));
			panelPrincipal.add(getPanelDatos(), BorderLayout.CENTER);
			panelPrincipal.add(getPanelInstalacionesDisponiblesHorario(), BorderLayout.EAST);
			panelPrincipal.add(getPanelEquipos(), BorderLayout.WEST);
		}
		return panelPrincipal;
	}

	private void mostrarHorarios() {
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "Hora inicio", "Hora final", "Dia", "Propietario", "Instalacion", "ID" };
		for (String col : columnas) {
			model.addColumn(col);
		}
		List<String[]> horarios = service.getHorariosInstalaciones();
		for (String[] horario : horarios) {
			model.addRow(horario);
		}
	}

	private JPanel getPanelDatos() {
		if (panelDatos == null) {
			panelDatos = new JPanel();
			panelDatos.setBackground(Color.WHITE);
			panelDatos.setLayout(new MigLayout("", "[grow][][grow][grow]",
					"[][][grow][][grow][grow][][][][][][][][][][][][][][][][][][]"));
			panelDatos.add(getLblDiaEntramiento(), "cell 1 0");
			panelDatos.add(getLblSelecionarDiaReserva(), "cell 1 2,alignx trailing,growy");
			panelDatos.add(getDcFechaInicio(), "cell 1 3,grow");
			panelDatos.add(getLblSeleccionarHoraInicio(), "cell 1 4,alignx trailing,growy");
			panelDatos.add(getPanelHoraInicioSpinner(), "cell 1 5,growx,aligny center");
			panelDatos.add(getLblSeleccionarHoraFinal(), "cell 1 6,alignx trailing,growy");
			panelDatos.add(getPanelHoraFinSpinner(), "cell 1 7,growx,aligny center");
			panelDatos.add(getBtnContinuar(), "cell 1 9,grow");
			panelDatos.add(getBtnsalir(), "cell 1 10,grow");
		}
		return panelDatos;
	}

	private JButton getBtnContinuar() {
		if (btnContinuar == null) {
			btnContinuar = new JButton("Comprobar y añadir horario");
			btnContinuar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
//					if (comprobarCampos() && comprobarFecha()) {
//					}
					getPanelInstalacionesDisponiblesHorario().setVisible(true);
					setBounds(100, 100, 1400, 350);
				}
			});
		}
		return btnContinuar;
	}

	public JPanel getPanelInstalacionesDisponiblesHorario() {
        if (panelInstalacionesDisponiblesHorario == null) {
            panelInstalacionesDisponiblesHorario = new JPanel();
            panelInstalacionesDisponiblesHorario.setBorder(null);
            panelInstalacionesDisponiblesHorario.setBackground(Color.WHITE);
            panelInstalacionesDisponiblesHorario.setLayout(new BorderLayout(0, 0));
            panelInstalacionesDisponiblesHorario.add(getLblInstalacionesDisponibles(), BorderLayout.NORTH);
            panelInstalacionesDisponiblesHorario.add(getPanelTablaInstalaciones(), BorderLayout.CENTER); // Cambiado a CENTER
            panelInstalacionesDisponiblesHorario.setVisible(false);
        }
        return panelInstalacionesDisponiblesHorario;
    }

	private JDateChooser getDcFechaInicio() {
		if (dcFechaInicio == null) {
			dcFechaInicio = new JDateChooser();
			dcFechaInicio.setDateFormatString("dd/MM/yyyy");
			dcFechaInicio.setMinSelectableDate(new Date());

			dcFechaInicio.addPropertyChangeListener("date", evt -> {
				if (campoElegido) {
//	                actualizaListaHorariosMixta();
				} else {
//	                actualizaListaHorariosFecha();
				}
			});
		}
		return dcFechaInicio;
	}

//	private void actualizaListaHorariosFecha() {
//		Date selectedDate = dcFechaInicio.getDate();
//		if (selectedDate != null) {
//			String datosDelDia = obtenerDatosDelDia(selectedDate);
//
//			DefaultTableModel model = new DefaultTableModel();
//			String[] columnas = new String[] { "Hora inicio", "Hora final", "Dia", "Equipo", "Instalacion" };
//			for (String col : columnas) {
//				model.addColumn(col);
//			}
//			List<String[]> horarios = service.getHorariosInstalacionesFecha(datosDelDia);
//			for (String[] horario : horarios) {
//				model.addRow(horario);
//			}
//			getTableEquipos().setModel(model);
//		}
//	}

//	private void actualizaListaHorariosMixta() {
//		Date selectedDate = dcFechaInicio.getDate();
//		if (selectedDate != null) {
//			String datosDelDia = obtenerDatosDelDia(selectedDate);
//			String datosInstalacion = getCbInstalaciones().getSelectedItem().toString().split("[\\[\\]]")[1];
//			DefaultTableModel model = new DefaultTableModel();
//			String[] columnas = new String[] { "Hora inicio", "Hora final", "Dia", "Equipo", "Instalacion" };
//			for (String col : columnas) {
//				model.addColumn(col);
//			}
//			List<String[]> horarios = service.getHorariosInstalacionesMixta(datosDelDia, datosInstalacion);
//			for (String[] horario : horarios) {
//				model.addRow(horario);
//			}
//			getTableEquipos().setModel(model);
//		}
//	}

	private String obtenerDatosDelDia(Date fecha) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		return sdf.format(fecha);
	}

	private JLabel getLblSelecionarDiaReserva() {
		if (lblSelecionarDiaReserva == null) {
			lblSelecionarDiaReserva = new JLabel("Seleccione el dia del entrenamiento: ");
			lblSelecionarDiaReserva.setLabelFor(getDcFechaInicio());
		}
		return lblSelecionarDiaReserva;
	}

	private JPanel getPanelHoraInicioSpinner() {
		if (panelHoraInicioSpinner == null) {
			panelHoraInicioSpinner = new JPanel();
			panelHoraInicioSpinner.setBackground(Color.WHITE);
			panelHoraInicioSpinner.add(getSpHoraIni());
			panelHoraInicioSpinner.add(getLb1());
			panelHoraInicioSpinner.add(getSpMinIni());
		}
		return panelHoraInicioSpinner;
	}

	private JSpinner getSpHoraIni() {
		if (spHoraIni == null) {
			spHoraIni = new JSpinner();
			spHoraIni.setModel(new SpinnerNumberModel(8, 8, 21, 1));
			JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spHoraIni.getEditor();
			editor.getTextField().setEditable(false);
			spHoraIni.setEditor(editor);
		}
		return spHoraIni;
	}

	private JLabel getLb1() {
		if (lb1 == null) {
			lb1 = new JLabel(":");
		}
		return lb1;
	}

	private JSpinner getSpMinIni() {
		if (spMinIni == null) {
			spMinIni = new JSpinner();
			spMinIni.setModel(new SpinnerNumberModel(0, 0, 59, 1));
			JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spMinIni.getEditor();
			editor.getTextField().setEditable(false);
			spMinIni.setEditor(editor);
		}
		return spMinIni;
	}

	private JLabel getLblSeleccionarHoraInicio() {
		if (lblSeleccionarHoraInicio == null) {
			lblSeleccionarHoraInicio = new JLabel("Selecciona la hora de inicio:");
			lblSeleccionarHoraInicio.setLabelFor(getPanelHoraInicioSpinner());
		}
		return lblSeleccionarHoraInicio;
	}

	private JLabel getLblSeleccionarHoraFinal() {
		if (lblSeleccionarHoraFinal == null) {
			lblSeleccionarHoraFinal = new JLabel("Selecciona la hora de fin:");
			lblSeleccionarHoraFinal.setLabelFor(getPanelHoraFinSpinner());
		}
		return lblSeleccionarHoraFinal;
	}

	private JPanel getPanelHoraFinSpinner() {
		if (panelHoraFinSpinner == null) {
			panelHoraFinSpinner = new JPanel();
			panelHoraFinSpinner.setBackground(Color.WHITE);
			panelHoraFinSpinner.add(getSpHoraFin());
			panelHoraFinSpinner.add(getLb1_1());
			panelHoraFinSpinner.add(getSpMinFin());
		}
		return panelHoraFinSpinner;
	}

	private JSpinner getSpHoraFin() {
		if (spHoraFin == null) {
			spHoraFin = new JSpinner();
			spHoraFin.setModel(new SpinnerNumberModel(9, 9, 21, 1));
			JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spHoraFin.getEditor();
			editor.getTextField().setEditable(false);
			spHoraFin.setEditor(editor);
		}
		return spHoraFin;
	}

	private JLabel getLb1_1() {
		if (lb1_1 == null) {
			lb1_1 = new JLabel(":");
		}
		return lb1_1;
	}

	private JSpinner getSpMinFin() {
		if (spMinFin == null) {
			spMinFin = new JSpinner();
			spMinFin.setModel(new SpinnerNumberModel(0, 0, 59, 1));
			JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spMinFin.getEditor();
			editor.getTextField().setEditable(false);
			spMinFin.setEditor(editor);
		}
		return spMinFin;
	}

	private JLabel getLblDiaEntramiento() {
		if (lblDiaEntramiento == null) {
			lblDiaEntramiento = new JLabel("Horario del entrenamiento:");
			lblDiaEntramiento.setFont(new Font("Arial Black", Font.BOLD, 12));
		}
		return lblDiaEntramiento;
	}

	private JButton getBtnsalir() {
		if (btnsalir == null) {
			btnsalir = new JButton("Salir");
			btnsalir.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					cerrarVentana();
				}
			});
		}
		return btnsalir;
	}

	private void cerrarVentana() {
		this.dispose();
	}

	private JPanel getPanelEquipos() {
		if (panelEquipos == null) {
			panelEquipos = new JPanel();
			panelEquipos.setBackground(Color.WHITE);
			panelEquipos.setLayout(new BorderLayout(0, 0));
			panelEquipos.add(getPanelTabla_1());
			panelEquipos.add(getPanelEquipoElegido(), BorderLayout.SOUTH);
			panelEquipos.add(getLblEquiposDisponibles_1(), BorderLayout.NORTH);
		}
		return panelEquipos;
	}

	private JScrollPane getPanelTabla_1() {
		if (panelTablaEquipos == null) {
			panelTablaEquipos = new JScrollPane();
			panelTablaEquipos.setPreferredSize(new Dimension(600, 100));
			panelTablaEquipos.setBorder(new LineBorder(new Color(0, 0, 0)));
			panelTablaEquipos.setViewportView(getTableEquipos());
		}
		return panelTablaEquipos;
	}

	private JTable getTableEquipos() {
		if (tableEquipos == null) { 
			tableEquipos = new JTable();
			tableEquipos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tableEquipos.setBackground(Color.WHITE);
			tableEquipos.getTableHeader().setReorderingAllowed(false);
			tableEquipos.setDefaultEditor(Object.class, null);
			 tableEquipos.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
	                @Override
	                public void valueChanged(ListSelectionEvent event) {
	                    if (!event.getValueIsAdjusting()) {
	                        int selectedRow = tableEquipos.getSelectedRow();
	                        if (selectedRow != -1) {
	                            String nombreEquipo = (String) tableEquipos.getValueAt(selectedRow, 1);
	                            
	                            getTxtEquipoElegido().setText(nombreEquipo);
	                        }
	                    }
	                }
	            });
		}
		return tableEquipos;
	}

	private JPanel getPanelEquipoElegido() {
		if (panelEquipoElegido == null) {
			panelEquipoElegido = new JPanel();
			panelEquipoElegido.setBackground(new Color(255, 255, 255));
			panelEquipoElegido.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panelEquipoElegido.add(getLblEquipoElegido());
			panelEquipoElegido.add(getTxtEquipoElegido());
		}
		return panelEquipoElegido;
	}

	private JLabel getLblEquipoElegido() {
		if (lblEquipoElegido == null) {
			lblEquipoElegido = new JLabel("Equipo elegido:     ");
			lblEquipoElegido.setLabelFor(getTxtEquipoElegido());
		}
		return lblEquipoElegido;
	}

	private JTextField getTxtEquipoElegido() {
		if (txtEquipoElegido == null) {
			txtEquipoElegido = new JTextField();
			txtEquipoElegido.setBackground(new Color(255, 255, 255));
			txtEquipoElegido.setEditable(false);
			txtEquipoElegido.setText("Ninguno");
			txtEquipoElegido.setColumns(20);
		}
		return txtEquipoElegido;
	}
	private JScrollPane getPanelTablaInstalaciones() {
        if (panelTablaInstalaciones == null) {
            panelTablaInstalaciones = new JScrollPane(getTableInstalaciones());
            panelTablaInstalaciones.setBorder(new LineBorder(new Color(0, 0, 0)));
            panelTablaInstalaciones.setPreferredSize(new Dimension(282, 100)); 
        }
        return panelTablaInstalaciones;
    }
	
	private JTable getTableInstalaciones() {
        if (tableInstalaciones == null) {
            tableInstalaciones = new JTable();
            tableInstalaciones.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            tableInstalaciones.setBackground(Color.WHITE);
            tableInstalaciones.getTableHeader().setReorderingAllowed(false);
            tableInstalaciones.setDefaultEditor(Object.class, null);
            this.rellenaInstalacionesDisponibles();
            tableInstalaciones.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); 

            tableInstalaciones.getColumnModel().getColumn(0).setPreferredWidth(80);  
            tableInstalaciones.getColumnModel().getColumn(1).setPreferredWidth(200); 
            
            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(JLabel.CENTER);
            
            tableInstalaciones.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
            tableInstalaciones.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
       
        }
        return tableInstalaciones;
    }
	private JLabel getLblEquiposDisponibles_1() {
		if (lblEquiposDisponibles == null) {
			lblEquiposDisponibles = new JLabel("Equipos disponibles:");
			lblEquiposDisponibles.setFont(new Font("Arial Black", Font.BOLD, 12));
			lblEquiposDisponibles.setBackground(Color.WHITE);
		}
		return lblEquiposDisponibles;
	} 
	private JLabel getLblInstalacionesDisponibles() {
		if (lblInstalacionesDisponibles == null) {
			lblInstalacionesDisponibles = new JLabel("Instalaciones Disponibles:");
			lblInstalacionesDisponibles.setFont(new Font("Arial Black", Font.BOLD, 12));
			lblInstalacionesDisponibles.setBackground(new Color(255, 255, 255));
		}
		return lblInstalacionesDisponibles;
	}
}
