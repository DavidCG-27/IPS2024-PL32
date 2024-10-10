
package ips.ui;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import ips.service.IPSPL3EQ2;
import javax.swing.JDialog;
import java.awt.CardLayout;
import java.util.Date;
import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Color;
import javax.swing.border.LineBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.awt.event.ActionEvent;
import com.toedter.calendar.JDateChooser;
import net.miginfocom.swing.MigLayout;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.JSpinner;
import javax.swing.JComboBox;

public class SwingGestionarInstalaciones extends JDialog {

	/**
	 * 
	 */
	private IPSPL3EQ2 service;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private CardLayout layout;
	private JPanel panelPrincipal;
	private JScrollPane panelTabla;
	private JTable table;
	private JPanel panelDatos;
	private JPanel panelCabecera;
	private JLabel lblHorariosRegistrados;
	private JButton btnContinuar;
	private JPanel panelDatosReservante;
	private JButton btnAtras;
	private JDateChooser dcFechaInicio;
	private JLabel lblSelecionarDiaReserva;
	private JTextField textField;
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
	private JButton btnAnadirReserva;
	private JLabel lblSeleccionarInstalacion;
	private JComboBox<String> cbInstalaciones;
	private JTextField txtNombreReservante;
	private JLabel lblNombreReservante;
	private JTextField txtTarjeta;
	private JLabel lblTarjeta;
	private JLabel lblImporte;
	private JTextField txtImporte;

	/**
	 * Create the frame.
	 * 
	 * @param serviceManager
	 */
	public SwingGestionarInstalaciones(IPSPL3EQ2 serviceManager) {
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
		cargarInstalaciones();
	}

	/////////////////////////////////////////////////////////////////////////////

	private void cargarInstalaciones() {
		List<String> instalaciones = service.obtenerInstalaciones();
		cbInstalaciones.removeAllItems();

		for (String instalacion : instalaciones) {
			cbInstalaciones.addItem(instalacion);
		}
	}

	private void configurarSpinners() {
		spHoraIni.addChangeListener(e -> actualizarHoraFin());
		spMinIni.addChangeListener(e -> actualizarHoraFin());
	}

	private void actualizarHoraFin() {
		int horaIni = (Integer) spHoraIni.getValue();
		int minIni = (Integer) spMinIni.getValue();

		int nuevaHoraFin = horaIni;
		int nuevosMinFin = minIni + 60; // Al menos una hora después

		if (nuevosMinFin >= 60) {
			nuevaHoraFin++;
			nuevosMinFin -= 60;
		}

		spHoraFin.setModel(new SpinnerNumberModel(nuevaHoraFin, nuevaHoraFin, 21, 1));
		spMinFin.setModel(new SpinnerNumberModel(nuevosMinFin, nuevosMinFin, 59, 1));

		int horaFinActual = (Integer) spHoraFin.getValue();
		if (horaFinActual < nuevaHoraFin
				|| (horaFinActual == nuevaHoraFin && (Integer) spMinFin.getValue() < nuevosMinFin)) {
			spHoraFin.setValue(nuevaHoraFin);
			spMinFin.setValue(nuevosMinFin);
		}
	}

	private boolean comprobarCampos() {
		return true;
	}

	private void deshabilitarDatos() {
		getDcFechaInicio().setEnabled(false);
		getSpHoraIni().setEnabled(false);
		getSpMinIni().setEnabled(false);
		getSpHoraFin().setEnabled(false);
		getSpMinFin().setEnabled(false);
		getCbInstalaciones().setEnabled(false);
		getBtnContinuar().setEnabled(false);
	}

	private void habilitarDatos() {
		getDcFechaInicio().setEnabled(true);
		getSpHoraIni().setEnabled(true);
		getSpMinIni().setEnabled(true);
		getSpHoraFin().setEnabled(true);
		getSpMinFin().setEnabled(true);
		getCbInstalaciones().setEnabled(true);
		getBtnContinuar().setEnabled(true);
	}

	private boolean comprobarFinalizacion() {
		if (getTxtNombreReservante().getText().isBlank()) {
			JOptionPane.showMessageDialog(contentPane, "Debe añadirse un nombre para la reserva", "Error",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if (getTxtTarjeta().getText().isBlank()) {
			JOptionPane.showMessageDialog(contentPane, "Debe añadirse un numero de tarjeta para la reserva", "Error",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
		return true;

	}

	public void finalizarReserva() {
		
		
		JOptionPane.showMessageDialog(contentPane, "Se ha añadido la reserva con exito", "Información",
		        JOptionPane.INFORMATION_MESSAGE);
		this.dispose();
	}

	private boolean diferenciaTiempoValida() {
		int horaIni = (Integer) spHoraIni.getValue();
		int minIni = (Integer) spMinIni.getValue();
		int horaFin = (Integer) spHoraFin.getValue();
		int minFin = (Integer) spMinFin.getValue();

		int totalMinIni = horaIni * 60 + minIni;
		int totalMinFin = horaFin * 60 + minFin;

		int diferenciaMinutos = Math.abs(totalMinFin - totalMinIni);
		return diferenciaMinutos >= 60;
	}

	//////////////////////////////////////////////////////////////////////////////

	private JPanel getPanelPrincipal() {
		if (panelPrincipal == null) {
			panelPrincipal = new JPanel();
			panelPrincipal.setBackground(Color.WHITE);
			panelPrincipal.setLayout(new BorderLayout(0, 0));
			panelPrincipal.add(getPanelTabla(), BorderLayout.WEST);
			panelPrincipal.add(getPanelDatos(), BorderLayout.CENTER);
			panelPrincipal.add(getPanelCabecera(), BorderLayout.NORTH);
			panelPrincipal.add(getPanelDatosReservante(), BorderLayout.EAST);
		}
		return panelPrincipal;
	}

	private JScrollPane getPanelTabla() {
		if (panelTabla == null) {
			panelTabla = new JScrollPane();
			panelTabla.setBorder(new LineBorder(new Color(0, 0, 0)));
			panelTabla.setViewportView(getTable());
		}
		return panelTabla;
	}

	private JTable getTable() {
		if (table == null) {
			table = new JTable();
			table.setBackground(Color.WHITE);
			table.getTableHeader().setReorderingAllowed(false);
			table.setDefaultEditor(Object.class, null);
		}
		return table;
	}

	private void mostrarHorarios() {
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "Hora inicio", "Hora final", "Dia", "Equipo", "Instalacion" };
		for (String col : columnas) {
			model.addColumn(col);
		}
		List<String[]> horarios = service.getHorariosInstalaciones();
		for (String[] horario : horarios)
			model.addRow(horario);
		getTable().setModel(model);
	}

	private JPanel getPanelDatos() {
		if (panelDatos == null) {
			panelDatos = new JPanel();
			panelDatos.setBackground(Color.WHITE);
			panelDatos.setLayout(new MigLayout("", "[grow][][grow][grow]",
					"[][][grow][][grow][grow][][][][][][][][][][][][][][][][][][]"));
			panelDatos.add(getLblSelecionarDiaReserva(), "cell 1 3,alignx trailing,growy");
			panelDatos.add(getDcFechaInicio(), "cell 2 3,grow");
			panelDatos.add(getTextField(), "cell 3 3,growx");
			panelDatos.add(getLblSeleccionarHoraInicio(), "cell 1 4,alignx trailing,growy");
			panelDatos.add(getPanelHoraInicioSpinner(), "cell 2 4,growx,aligny center");
			panelDatos.add(getLblSeleccionarHoraFinal(), "cell 1 5,alignx trailing,growy");
			panelDatos.add(getPanelHoraFinSpinner(), "cell 2 5,growx,aligny center");
			panelDatos.add(getLblSeleccionarInstalacion(), "cell 1 6,alignx trailing,growy");
			panelDatos.add(getCbInstalaciones(), "cell 2 6,growx");
			panelDatos.add(getBtnContinuar(), "cell 2 23");
		}
		return panelDatos;
	}

	private JPanel getPanelCabecera() {
		if (panelCabecera == null) {
			panelCabecera = new JPanel();
			panelCabecera.setBackground(Color.WHITE);
			panelCabecera.setLayout(new BorderLayout(0, 0));
			panelCabecera.add(getLblHorariosRegistrados(), BorderLayout.WEST);
		}
		return panelCabecera;
	}

	private JLabel getLblHorariosRegistrados() {
		if (lblHorariosRegistrados == null) {
			lblHorariosRegistrados = new JLabel("Horarios registrados:");
			lblHorariosRegistrados.setLabelFor(getTable());
			lblHorariosRegistrados.setFont(new Font("Arial Black", Font.BOLD, 12));
			lblHorariosRegistrados.setBackground(Color.WHITE);
		}
		return lblHorariosRegistrados;
	}

	private JButton getBtnContinuar() {
		if (btnContinuar == null) {
			btnContinuar = new JButton("Comprobar y añadir horario");
			btnContinuar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					if (diferenciaTiempoValida() && comprobarCampos()) {
						getPanelDatosReservante().setVisible(true);
						setBounds(100, 100, 1200, 350);
						deshabilitarDatos();
					}
				}
			});
		}
		return btnContinuar;
	}

	private JPanel getPanelDatosReservante() {
		if (panelDatosReservante == null) {
			panelDatosReservante = new JPanel();
			panelDatosReservante.setBorder(new LineBorder(new Color(0, 0, 0)));
			panelDatosReservante.setBackground(Color.WHITE);
			panelDatosReservante.setLayout(new MigLayout("", "[grow][grow][grow]",
					"[][][grow][][grow][grow][][][][][][][][][][][][][][][][][][]"));
			panelDatosReservante.add(getLblNombreReservante(), "cell 0 3,alignx trailing,growy");
			panelDatosReservante.add(getTxtNombreReservante(), "cell 1 3,growx,aligny center");
			panelDatosReservante.add(getLblTarjeta(), "cell 0 4,alignx trailing,aligny baseline");
			panelDatosReservante.add(getTxtTarjeta(), "cell 1 4,growx,aligny center");
			panelDatosReservante.add(getLblImporte(), "cell 0 5,alignx trailing,aligny baseline");
			panelDatosReservante.add(getTxtImporte(), "cell 1 5,growx,aligny center");
			panelDatosReservante.add(getBtnAtras(), "cell 0 23");
			panelDatosReservante.add(getBtnAnadirReserva(), "cell 1 23");
			panelDatosReservante.setVisible(false);
		}
		return panelDatosReservante;
	}

	private JButton getBtnAtras() {
		if (btnAtras == null) {
			btnAtras = new JButton("Atras");
			btnAtras.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					habilitarDatos();
					getPanelDatosReservante().setVisible(false);
					setBounds(100, 100, 1000, 350);
				}
			});
		}
		return btnAtras;
	}

	private JDateChooser getDcFechaInicio() {
		if (dcFechaInicio == null) {
			dcFechaInicio = new JDateChooser();
			dcFechaInicio.addPropertyChangeListener("date", evt -> {
				Date selectedDate = dcFechaInicio.getDate();
				if (selectedDate != null) {
					String datosDelDia = obtenerDatosDelDia(selectedDate);
					getTextField().setText(datosDelDia);
				}
			});

		}
		return dcFechaInicio;
	}

	private String obtenerDatosDelDia(Date fecha) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		return sdf.format(fecha);
	}

	private JLabel getLblSelecionarDiaReserva() {
		if (lblSelecionarDiaReserva == null) {
			lblSelecionarDiaReserva = new JLabel("Seleciona el dia de la reserva:");
			lblSelecionarDiaReserva.setLabelFor(getDcFechaInicio());
		}
		return lblSelecionarDiaReserva;
	}

	private JTextField getTextField() {
		if (textField == null) {
			textField = new JTextField();
			textField.setColumns(10);
		}
		return textField;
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
		}
		return spMinFin;
	}

	private JButton getBtnAnadirReserva() {
		if (btnAnadirReserva == null) {
			btnAnadirReserva = new JButton("Añadir Reserva");
			btnAnadirReserva.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					if (comprobarFinalizacion()) {
						finalizarReserva();
					}
				}
			});
		}
		return btnAnadirReserva;
	}

	private JLabel getLblSeleccionarInstalacion() {
		if (lblSeleccionarInstalacion == null) {
			lblSeleccionarInstalacion = new JLabel("Seleccionar Instalacion:");
		}
		return lblSeleccionarInstalacion;
	}

	private JComboBox<String> getCbInstalaciones() {
		if (cbInstalaciones == null) {
			cbInstalaciones = new JComboBox<String>();
		}
		return cbInstalaciones;
	}

	private JTextField getTxtNombreReservante() {
		if (txtNombreReservante == null) {
			txtNombreReservante = new JTextField();
			txtNombreReservante.setColumns(10);
		}
		return txtNombreReservante;
	}

	private JLabel getLblNombreReservante() {
		if (lblNombreReservante == null) {
			lblNombreReservante = new JLabel("Nombre del usuario: ");
			lblNombreReservante.setLabelFor(getTxtNombreReservante());
		}
		return lblNombreReservante;
	}

	private JTextField getTxtTarjeta() {
		if (txtTarjeta == null) {
			txtTarjeta = new JTextField();
			txtTarjeta.setColumns(10);
		}
		return txtTarjeta;
	}

	private JLabel getLblTarjeta() {
		if (lblTarjeta == null) {
			lblTarjeta = new JLabel("Numero de tarjeta:");
			lblTarjeta.setLabelFor(getTxtTarjeta());
		}
		return lblTarjeta;
	}

	private JLabel getLblImporte() {
		if (lblImporte == null) {
			lblImporte = new JLabel("Importe a pagar:");
		}
		return lblImporte;
	}

	private JTextField getTxtImporte() {
		if (txtImporte == null) {
			txtImporte = new JTextField();
			txtImporte.setFocusable(false);
			txtImporte.setFocusTraversalKeysEnabled(false);
			txtImporte.setBackground(Color.WHITE);
			txtImporte.setEditable(false);
			txtImporte.setColumns(10);
		}
		return txtImporte;
	}
}
