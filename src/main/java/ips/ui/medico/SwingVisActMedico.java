
package ips.ui.medico;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

import ips.service.CredencialesService;
import ips.service.EmpleadosService;
import ips.service.UsuariosService;
import ips.ui.sesion.SwingVentanaAministrador;

public class SwingVisActMedico extends JDialog {

	/**
	 * 
	 */
	private EmpleadosService service;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private CardLayout layout;
	private JPanel panelPrincipal;
	private JScrollPane panelTablaJugadores;
	private JTable tableJugadoresLesionados;
	private JButton btnContinuar;
	private JPanel panelRegistroLesion;
	private JButton btnsalir;
	private CredencialesService credenciales;
	private JPanel panelJugadoresLesionados;
	private JLabel lblJugadoresLesionados;
	private JPanel panelDatosLesion;
	private JLabel lblDatosLesion;
	private JPanel panelDatos;
	private JPanel panelDatosPrefijos;
	private JLabel lblEstadoLesion;
	private JComboBox<String> cbEstado;
	private JLabel lblTiempoRecuperacion;
	private JPanel panelHoraFinSpinner;
	private JSpinner spMinFin;
	private JPanel panelAnotaciones;
	private JLabel lblAnotaciones;
	private JTextArea textArea;
	private UsuariosService usuarios;
	private JLabel lblRegistroLesion;
	private JScrollPane panelTablaRegistros;
	private JTable table;

	/**
	 * Create the frame.
	 * @param userService 
	 * 
	 * @param partidosService
	 */
	public SwingVisActMedico(UsuariosService userService, EmpleadosService empl, CredencialesService cred) {
		this.usuarios = userService;
		this.credenciales = cred;
		this.service = empl;
		setBounds(100, 100, 1000, 350);
		setMinimumSize(new Dimension(1100, 300));
		setIconImage(Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Menu "+credenciales.getUsuarioActual().getUsername()+" : Visualizar y actualizar estado de la lesion");
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		this.setModal(true);

		this.layout = new CardLayout(0, 0);
		contentPane.setLayout(layout);
		contentPane.add(getPanelPrincipal(), "panelPrincipal");
		mostrarJugadoresLesionados();
//		cargarLesionados();
	}

	/////////////////////////////////////////////////////////////////////////////
	
	private void mostrarJugadoresLesionados() {
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "DNI", "Nombre", "Apellidos"};
		for (String col : columnas) {
			model.addColumn(col);
		}
//		List<String[]> jugadores = service.getJugadoresLesionados();
//		for (String[] jugador : jugadores) {
//			model.addRow(jugador);
//		}
		getTableJugadoresLesionados().setModel(model);
	}

//	private void cargarInstalaciones() {
//		List<String> instalaciones = service.obtenerInstalaciones();
//
//		for (String instalacion : instalaciones) {
//			cbEstado.addItem(instalacion);
//		}
//	}
//
//	private void configurarSpinners() {
//	}
//
//	private void actualizarHoraFin() {
//
//		int nuevaHoraFin = horaIni;
//		int nuevosMinFin = minIni + 60;
//
//		if (nuevosMinFin >= 60) {
//			nuevaHoraFin++;
//			nuevosMinFin -= 60;
//		}
//        editor1.getTextField().setEditable(false);
//        editor2.getTextField().setEditable(false);
//		if (horaFinActual < nuevaHoraFin
//				|| (horaFinActual == nuevaHoraFin && (Integer) getSpMinFin().getValue() < nuevosMinFin)) {
//			getSpHoraFin().setValue(nuevaHoraFin);
//			getSpMinFin().setValue(nuevosMinFin);
//		}
//	}

//	/**
//	 * En caso de estar todos los datos bien introducidos, formaliza la reserva.
//	 */
//	public void finalizarReserva() {
//		String[] parts = getCbEstado().getSelectedItem().toString().split("\\[|\\]|,");
//		String idInstalacion = parts[1].trim();
//		if (service.registrarHorariorReserva(Integer.parseInt(idInstalacion), getTxtNombreReservante().getText(),
//				Integer.parseInt(getTxtTarjeta().getText()),
//				String.format("%02d:%02d", getSpHoraIni().getValue(), getSpMinIni().getValue()),
//				String.format("%02d:%02d", getSpHoraFin().getValue(), getSpMinFin().getValue()),
//				this.obtenerDatosDelDia(getDcFechaInicio().getDate()))) {
//			FacturaService fs = new FacturaService();
//			fs.finalizarReserva(importe);
//			JOptionPane.showMessageDialog(contentPane, "Se ha añadido la reserva con exito", "Información",
//					JOptionPane.INFORMATION_MESSAGE);
//			this.dispose();
//		}
//	}

	//////////////////////////////////////////////////////////////////////////////

	private JPanel getPanelPrincipal() {
		if (panelPrincipal == null) {
			panelPrincipal = new JPanel();
			panelPrincipal.setBackground(Color.WHITE);
			panelPrincipal.setLayout(new BorderLayout(0, 0));
			getPanelTablaJugadores().setPreferredSize(new Dimension(600, 100));
			panelPrincipal.add(getPanelRegistroLesion(), BorderLayout.EAST);
			panelPrincipal.add(getPanelJugadoresLesionados(), BorderLayout.WEST);
			panelPrincipal.add(getPanelDatosLesion(), BorderLayout.CENTER);
		}
		return panelPrincipal;
	}

	private JScrollPane getPanelTablaJugadores() {
		if (panelTablaJugadores == null) {
			panelTablaJugadores = new JScrollPane();
			panelTablaJugadores.setBorder(new LineBorder(new Color(0, 0, 0)));
			panelTablaJugadores.setViewportView(getTableJugadoresLesionados());
		}
		return panelTablaJugadores;
	}

	private JTable getTableJugadoresLesionados() {
		if (tableJugadoresLesionados == null) {
			tableJugadoresLesionados = new JTable();
			tableJugadoresLesionados.setEnabled(false);
			tableJugadoresLesionados.setBackground(Color.WHITE);
			tableJugadoresLesionados.getTableHeader().setReorderingAllowed(false);
			tableJugadoresLesionados.setDefaultEditor(Object.class, null);
		}
		return tableJugadoresLesionados;
	}

	private JButton getBtnContinuar() {
		if (btnContinuar == null) {
			btnContinuar = new JButton("Actualizar estado lesionado");
			btnContinuar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
//					if (comprobarCampos() && comprobarFecha()) {
//						confirmarHorario();
//					}
				}
			});
		}
		return btnContinuar;
	}

	private JPanel getPanelRegistroLesion() {
		if (panelRegistroLesion == null) {
			panelRegistroLesion = new JPanel();
			panelRegistroLesion.setBorder(new LineBorder(new Color(0, 0, 0)));
			panelRegistroLesion.setBackground(Color.WHITE);
			panelRegistroLesion.setLayout(new BorderLayout(0, 0));
			panelRegistroLesion.add(getLblRegistroLesion(), BorderLayout.NORTH);
			panelRegistroLesion.add(getPanelTablaRegistros(), BorderLayout.CENTER);
			panelRegistroLesion.setVisible(false);
		}
		return panelRegistroLesion;
	}

	private String obtenerDatosDelDia(Date fecha) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		return sdf.format(fecha);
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
	private JPanel getPanelJugadoresLesionados() {
		if (panelJugadoresLesionados == null) {
			panelJugadoresLesionados = new JPanel();
			panelJugadoresLesionados.setBackground(Color.WHITE);
			panelJugadoresLesionados.setLayout(new BorderLayout(0, 0));
			panelJugadoresLesionados.add(getPanelTablaJugadores(), BorderLayout.CENTER);
			panelJugadoresLesionados.add(getLblJugadoresLesionados(), BorderLayout.NORTH);
		}
		return panelJugadoresLesionados;
	}
	private JLabel getLblJugadoresLesionados() {
		if (lblJugadoresLesionados == null) {
			lblJugadoresLesionados = new JLabel("Jugadores lesionados:");
			lblJugadoresLesionados.setFont(new Font("Arial Black", Font.BOLD, 12));
			lblJugadoresLesionados.setBackground(Color.WHITE);
		}
		return lblJugadoresLesionados;
	}
	private JPanel getPanelDatosLesion() {
		if (panelDatosLesion == null) {
			panelDatosLesion = new JPanel();
			panelDatosLesion.setBackground(Color.WHITE);
			panelDatosLesion.setLayout(new BorderLayout(0, 0));
			panelDatosLesion.add(getLblDatosDiaReserva_1(), BorderLayout.NORTH);
			panelDatosLesion.add(getPanelDatos(), BorderLayout.CENTER);
		}
		return panelDatosLesion;
	}
	private JLabel getLblDatosDiaReserva_1() {
		if (lblDatosLesion == null) {
			lblDatosLesion = new JLabel("Datos lesion:");
			lblDatosLesion.setFont(new Font("Arial Black", Font.BOLD, 12));
		}
		return lblDatosLesion;
	}
	private JPanel getPanelDatos() {
		if (panelDatos == null) {
			panelDatos = new JPanel();
			panelDatos.setBackground(Color.WHITE);
			panelDatos.setLayout(new BorderLayout(0, 0));
			panelDatos.add(getBtnsalir());
			panelDatos.add(getBtnContinuar(), BorderLayout.SOUTH);
			panelDatos.add(getPanelDatosPrefijos(), BorderLayout.NORTH);
			panelDatos.add(getPanelAnotaciones(), BorderLayout.CENTER);
			panelDatos.setBorder(new EmptyBorder(0, 10, 0, 0));
		}
		return panelDatos;
	}
	private JPanel getPanelDatosPrefijos() {
		if (panelDatosPrefijos == null) {
			panelDatosPrefijos = new JPanel();
			panelDatosPrefijos.setBackground(Color.WHITE);
			panelDatosPrefijos.setLayout(new GridLayout(2, 2, 0, 0));
			panelDatosPrefijos.add(getLblEstadoLesion_1());
			panelDatosPrefijos.add(getCbEstado_1());
			panelDatosPrefijos.add(getLblTiempoRecuperacion());
			panelDatosPrefijos.add(getPanelHoraFinSpinner_1());
		}
		return panelDatosPrefijos;
	}
	private JLabel getLblEstadoLesion_1() {
		if (lblEstadoLesion == null) {
			lblEstadoLesion = new JLabel("Estado de la lesion:");
		}
		return lblEstadoLesion;
	}
	private JComboBox<String> getCbEstado_1() {
		if (cbEstado == null) {
			cbEstado = new JComboBox<String>();
			cbEstado.setBackground(Color.WHITE);
		}
		return cbEstado;
	}
	private JLabel getLblTiempoRecuperacion() {
		if (lblTiempoRecuperacion == null) {
			lblTiempoRecuperacion = new JLabel("Tiempo de recuperacion en semanas:");
		}
		return lblTiempoRecuperacion;
	}
	private JPanel getPanelHoraFinSpinner_1() {
		if (panelHoraFinSpinner == null) {
			panelHoraFinSpinner = new JPanel();
			panelHoraFinSpinner.setBackground(Color.WHITE);
			panelHoraFinSpinner.add(getSpMinFin_1());
		}
		return panelHoraFinSpinner;
	}
	private JSpinner getSpMinFin_1() {
		if (spMinFin == null) {
			spMinFin = new JSpinner();
			spMinFin.setBackground(Color.WHITE);
		}
		return spMinFin;
	}
	private JPanel getPanelAnotaciones() {
		if (panelAnotaciones == null) {
			panelAnotaciones = new JPanel();
			panelAnotaciones.setBackground(Color.WHITE);
			panelAnotaciones.setLayout(new BorderLayout(0, 0));
			panelAnotaciones.add(getLblAnotaciones(), BorderLayout.NORTH);
			panelAnotaciones.add(getTextArea(), BorderLayout.CENTER);
		}
		return panelAnotaciones;
	}
	private JLabel getLblAnotaciones() {
		if (lblAnotaciones == null) {
			lblAnotaciones = new JLabel("Anotaciones:");
		}
		return lblAnotaciones;
	}
	private JTextArea getTextArea() {
		if (textArea == null) {
			textArea = new JTextArea();
			textArea.setBorder(new LineBorder(new Color(0, 0, 0)));
		}
		return textArea;
	}
	private JLabel getLblRegistroLesion() {
		if (lblRegistroLesion == null) {
			lblRegistroLesion = new JLabel("New label");
		}
		return lblRegistroLesion;
	}
	private JScrollPane getPanelTablaRegistros() {
		if (panelTablaRegistros == null) {
			panelTablaRegistros = new JScrollPane();
			panelTablaRegistros.setPreferredSize(new Dimension(600, 100));
			panelTablaRegistros.setBorder(new LineBorder(new Color(0, 0, 0)));
			panelTablaRegistros.setViewportView(getTable());
		}
		return panelTablaRegistros;
	}
	private JTable getTable() {
		if (table == null) {
			table = new JTable();
			table.setEnabled(false);
			table.setBackground(Color.WHITE);
		}
		return table;
	}
}
