package ips.ui;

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
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;

import ips.model.Accionista;
import ips.service.AccionesService;
import ips.service.CampañaService;
import ips.service.CredencialesService;
import ips.service.FacturaService;
import ips.service.UsuariosService;

public class SwingComprarCampaña extends JDialog {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel ventanaInicial;
	private JPanel panel;
	private JLabel lblTlVentanaInicial;
	private JPanel panelCentral;
	private JPanel panel_2;
	private JPanel panel_1;
	private JPanel panel_3;
	private JPanel panel_4;
	private JPanel ventanaRegistro;
	private JPanel panel_5;
	private JLabel lblTlVentanaRegistro;
	private JPanel panelCentral2;
	private JPanel panel_6;
	private JLabel lblNombre;
	private JTextField tfNombre;
	private JPanel panel_7;
	private JLabel lblApellido;
	private JTextField tfApellido;
	private JPanel panel_8;
	private JLabel lblDni;
	private JTextField tfDni;
	private JPanel panel_9;
	private JPanel panel_10;
	private JPanel panel_11;
	private JPanel panel_12;
	private JButton btnConfirmar;
	private JPanel ventanaCompra;
	private JPanel panelTl;
	private JLabel lblTitulo;
	private JPanel panelCompraCampaña;
	private JPanel panel_6_1;
	private JLabel lblFase;
	private JLabel lblFaseAct;
	private JPanel panel_7_1;
	private JLabel lblNumAcciones;
	private JSpinner spinner;
	private JPanel panel_3_1;
	private JLabel lblAccionesDisp;
	private JLabel lblAccionesDispReales;
	private JPanel panel_8_1;
	private JButton btnConfirmarCampaña;
	private JButton btnSalir2;
	private CampañaService campañaService;
	private AccionesService accionesService;
	private UsuariosService userService;
	private FacturaService facturaService;
	private JLabel lblAccionistaId;
	private JTextField tfAccionistaId;
	private JPanel panel_13;
	private JPanel panel_14;
	private JButton btnSalir;
	private JButton btnRegistrate;
	private JButton btnConfirmar2;
	private JPanel panel_15;
	private JPanel panel_16;
	private JPanel panel_17;
	private JPanel panel_18;
	private JLabel lblUsuario;
	private JLabel lblContraseña;
	private JTextField txtUsuario;
	private JPasswordField passwordField;
	CredencialesService service;

	/**
	 * Create the frame.
	 * @param service 
	 */
	public SwingComprarCampaña(CredencialesService service, UsuariosService loginService, CampañaService campañaService, AccionesService accionesService,
			FacturaService facturaService) {
		this.facturaService = facturaService;
		this.userService = loginService;
		this.accionesService = accionesService;
		this.campañaService = campañaService;
		this.service = service;
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 400);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setLocationRelativeTo(null);
		setModal(true);
		setContentPane(contentPane);
		contentPane.setLayout(new CardLayout(0, 0));
		contentPane.add(getVentanaInicial(), "ventanaInicial");
		contentPane.add(getVentanaCompra(), "ventanaCompra");
		contentPane.add(getVentanaRegistro(), "ventanaRegistro");
	}

	private JPanel getVentanaInicial() {
		if (ventanaInicial == null) {
			ventanaInicial = new JPanel();
			ventanaInicial.setLayout(new BorderLayout(0, 0));
			ventanaInicial.add(getPanel(), BorderLayout.NORTH);
			ventanaInicial.add(getPanelCentral(), BorderLayout.CENTER);
			ventanaInicial.add(getPanel_4(), BorderLayout.SOUTH);
		}
		return ventanaInicial;
	}
	private JPanel getPanel() {
		if (panel == null) {
			panel = new JPanel();
			panel.add(getLblTlVentanaInicial());
		}
		return panel;
	}
	private JLabel getLblTlVentanaInicial() {
		if (lblTlVentanaInicial == null) {
			lblTlVentanaInicial = new JLabel("Identifícate");
			lblTlVentanaInicial.setFont(new Font("Tahoma", Font.PLAIN, 24));
		}
		return lblTlVentanaInicial;
	}
	private JPanel getPanelCentral() {
		if (panelCentral == null) {
			panelCentral = new JPanel();
			panelCentral.setLayout(new GridLayout(2, 1, 0, 0));
			panelCentral.add(getPanel_2());
			panelCentral.add(getPanel_1());
		}
		return panelCentral;
	}
	private JPanel getPanel_2() {
		if (panel_2 == null) {
			panel_2 = new JPanel();
			panel_2.setLayout(new BorderLayout(0, 0));
			panel_2.add(getPanel_3(), BorderLayout.SOUTH);
		}
		return panel_2;
	}
	private JPanel getPanel_1() {
		if (panel_1 == null) {
			panel_1 = new JPanel();
		}
		return panel_1;
	}
	
	public void cambioComprar() {
		if (existeCampaña()) {
			CardLayout cl = (CardLayout) (contentPane.getLayout());
	        cl.show(contentPane, "ventanaCompra");
	        actualizarVista();
	        precampaña();
		}
		else {
			JOptionPane.showMessageDialog(null, "No hay ninguna campaña activa", "Info", JOptionPane.INFORMATION_MESSAGE);
		}
	}
	
	protected void precampaña() {
		int idPrecampaña = campañaService.crearPrecampaña(accionesService.getAccionistaId(),
				accionesService.getTotal());
		accionesService.setPrecampaña(idPrecampaña);
	}
	
	private void actualizarVista() {
		getLblFaseAct().setText(""+campañaService.getFase());
		getLblAccionesDispReales().setText(""+campañaService.getAccionesDisponibles());
	}
	 
	
	private boolean existeCampaña() {
		return campañaService.existeCampaña();
	}
	private JPanel getPanel_3() {
		if (panel_3 == null) {
			panel_3 = new JPanel();
			panel_3.add(getLblAccionistaId());
			panel_3.add(getTfAccionistaId());
		}
		return panel_3;
	}
	
	
	private JPanel getPanel_4() {
		if (panel_4 == null) {
			panel_4 = new JPanel();
			panel_4.setLayout(new GridLayout(0, 2, 0, 0));
			panel_4.add(getPanel_13());
			panel_4.add(getPanel_14());
		}
		return panel_4;
	}
	private JPanel getVentanaRegistro() {
		if (ventanaRegistro == null) {
			ventanaRegistro = new JPanel();
			ventanaRegistro.setLayout(new BorderLayout(0, 0));
			ventanaRegistro.add(getPanel_5(), BorderLayout.NORTH);
			ventanaRegistro.add(getPanelCentral2(), BorderLayout.CENTER);
			ventanaRegistro.add(getPanel_12(), BorderLayout.SOUTH);
		}
		return ventanaRegistro;
	}
	private JPanel getPanel_5() {
		if (panel_5 == null) {
			panel_5 = new JPanel();
			panel_5.add(getLblTlVentanaRegistro());
		}
		return panel_5;
	}
	private JLabel getLblTlVentanaRegistro() {
		if (lblTlVentanaRegistro == null) {
			lblTlVentanaRegistro = new JLabel("Registro de usuarios");
			lblTlVentanaRegistro.setFont(new Font("Tahoma", Font.PLAIN, 24));
		}
		return lblTlVentanaRegistro;
	}
	private JPanel getPanelCentral2() {
		if (panelCentral2 == null) {
			panelCentral2 = new JPanel();
			panelCentral2.setLayout(new GridLayout(6, 2, 0, 0));
			panelCentral2.add(getPanel_6());
			panelCentral2.add(getPanel_7());
			panelCentral2.add(getPanel_8());
			panelCentral2.add(getPanel_9());
			panelCentral2.add(getPanel_10());
			panelCentral2.add(getPanel_11());
			panelCentral2.add(getPanel_15());
			panelCentral2.add(getPanel_16());
			panelCentral2.add(getPanel_17());
			panelCentral2.add(getPanel_18());
		}
		return panelCentral2;
	}
	private JPanel getPanel_6() {
		if (panel_6 == null) {
			panel_6 = new JPanel();
			panel_6.setLayout(new FlowLayout(FlowLayout.RIGHT, 5, 20));
			panel_6.add(getLblNombre());
		}
		return panel_6;
	}
	private JLabel getLblNombre() {
		if (lblNombre == null) {
			lblNombre = new JLabel("Nombre:");
			lblNombre.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblNombre;
	}
	private JTextField getTfNombre() {
		if (tfNombre == null) {
			tfNombre = new JTextField();
			tfNombre.setColumns(10);
		}
		return tfNombre;
	}
	private JPanel getPanel_7() {
		if (panel_7 == null) {
			panel_7 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_7.getLayout();
			flowLayout.setAlignment(FlowLayout.LEFT);
			flowLayout.setVgap(20);
			panel_7.add(getTfNombre());
		}
		return panel_7;
	}
	private JLabel getLblApellido() {
		if (lblApellido == null) {
			lblApellido = new JLabel("Apellido:");
			lblApellido.setPreferredSize(new Dimension(49, 13));
			lblApellido.setSize(new Dimension(49, 40));
			lblApellido.setMaximumSize(new Dimension(49, 13));
			lblApellido.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblApellido;
	}
	private JTextField getTfApellido() {
		if (tfApellido == null) {
			tfApellido = new JTextField();
			tfApellido.setColumns(10);
		}
		return tfApellido;
	}
	private JPanel getPanel_8() {
		if (panel_8 == null) {
			panel_8 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_8.getLayout();
			flowLayout.setVgap(20);
			flowLayout.setAlignment(FlowLayout.RIGHT);
			panel_8.add(getLblApellido());
		}
		return panel_8;
	}
	private JLabel getLblDni() {
		if (lblDni == null) {
			lblDni = new JLabel("Dni:");
			lblDni.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblDni;
	}
	private JTextField getTfDni() {
		if (tfDni == null) {
			tfDni = new JTextField();
			tfDni.setColumns(10);
		}
		return tfDni;
	}
	private JPanel getPanel_9() {
		if (panel_9 == null) {
			panel_9 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_9.getLayout();
			flowLayout.setVgap(20);
			flowLayout.setAlignment(FlowLayout.LEFT);
			panel_9.add(getTfApellido());
		}
		return panel_9;
	}
	private JPanel getPanel_10() {
		if (panel_10 == null) {
			panel_10 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_10.getLayout();
			flowLayout.setVgap(20);
			flowLayout.setAlignment(FlowLayout.RIGHT);
			panel_10.add(getLblDni());
		}
		return panel_10;
	}
	private JPanel getPanel_11() {
		if (panel_11 == null) {
			panel_11 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_11.getLayout();
			flowLayout.setVgap(20);
			flowLayout.setAlignment(FlowLayout.LEFT);
			panel_11.add(getTfDni());
		}
		return panel_11;
	}
	private JPanel getPanel_12() {
		if (panel_12 == null) {
			panel_12 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_12.getLayout();
			flowLayout.setAlignment(FlowLayout.RIGHT);
			panel_12.add(getBtnConfirmar());
		}
		return panel_12;
	}
	private JButton getBtnConfirmar() {
		if (btnConfirmar == null) {
			btnConfirmar = new JButton("Confirmar");
			btnConfirmar.addActionListener(new ActionListener() {
				@Override 
				public void actionPerformed(ActionEvent e) {
					registro();
				}
			});
			btnConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnConfirmar;
	}
	
	private void registro() {
		if (camposCorrectos()) {
			userService.insertarUsuario(getTfDni().getText(), getTfNombre().getText(),
					getTfApellido().getText());
			int id = accionesService.registrarAccionista(userService.getId());
			accionesService.setAccionista(new Accionista(id));
			JOptionPane.showMessageDialog(null, "Se ha registrado con éxito \n"
					+ " Tu id de accionista es este: " + id , "info", JOptionPane.INFORMATION_MESSAGE);
			//service.registro(getTxtUsuario().getText().trim(),new String(this.getPasswordField_1().getPassword()).trim(),"Accionista");
			cambioComprar();
			if (existeCampaña() && campañaService.getFase() != 3) {
				JOptionPane.showMessageDialog(null, "Tienes que esperar a la fase 3 \n" +
						 "para poder comprar acciones", "info", JOptionPane.INFORMATION_MESSAGE);
			}
		}
	}
	
	private boolean camposCorrectos() {
		if (getTfNombre().getText().isBlank() || getTfApellido().getText().isBlank() || 
				getTfDni().getText().isBlank() || getTxtUsuario().getText().isBlank() 
				|| new String(this.getPasswordField_1().getPassword()).trim().isBlank()) {
			JOptionPane.showMessageDialog(null, "Alguno de los campos está vacío", "error", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if (userService.existeUsuario(getTfDni().getText())) {
			JOptionPane.showMessageDialog(null, "Hay otro usuario con ese dni.", "error", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if(service.verificar(getTxtUsuario().getText())) {
			JOptionPane.showMessageDialog(null, "El usuario ya esta en uso.", "error", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		return true;
	}
	private JPanel getVentanaCompra() {
		if (ventanaCompra == null) {
			ventanaCompra = new JPanel();
			ventanaCompra.setLayout(new BorderLayout(0, 0));
			ventanaCompra.add(getPanelTl(), BorderLayout.NORTH);
			ventanaCompra.add(getPanelCompraCampaña(), BorderLayout.CENTER);
			ventanaCompra.add(getPanel_8_1(), BorderLayout.SOUTH);
		}
		return ventanaCompra;
	}
	private JPanel getPanelTl() {
		if (panelTl == null) {
			panelTl = new JPanel();
			panelTl.add(getLblTitulo());
		}
		return panelTl;
	}
	private JLabel getLblTitulo() {
		if (lblTitulo == null) {
			lblTitulo = new JLabel("Campaña");
			lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 24));
		}
		return lblTitulo;
	}
	private JPanel getPanelCompraCampaña() {
		if (panelCompraCampaña == null) {
			panelCompraCampaña = new JPanel();
			panelCompraCampaña.setLayout(new GridLayout(3, 1, 0, 0));
			panelCompraCampaña.add(getPanel_6_1());
			panelCompraCampaña.add(getPanel_7_1());
			panelCompraCampaña.add(getPanel_3_1());
		}
		return panelCompraCampaña;
	}
	private JPanel getPanel_6_1() {
		if (panel_6_1 == null) {
			panel_6_1 = new JPanel();
			panel_6_1.add(getLblFase());
			panel_6_1.add(getLblFaseAct());
		}
		return panel_6_1;
	}
	private JLabel getLblFase() {
		if (lblFase == null) {
			lblFase = new JLabel("Fase:");
			lblFase.setFont(new Font("Tahoma", Font.PLAIN, 16));
		}
		return lblFase;
	}
	private JLabel getLblFaseAct() {
		if (lblFaseAct == null) {
			lblFaseAct = new JLabel("1");
			lblFaseAct.setFont(new Font("Tahoma", Font.PLAIN, 16));
		}
		return lblFaseAct;
	}
	private JPanel getPanel_7_1() {
		if (panel_7_1 == null) {
			panel_7_1 = new JPanel();
			panel_7_1.add(getLblNumAcciones());
			panel_7_1.add(getSpinner());
		}
		return panel_7_1;
	}
	private JLabel getLblNumAcciones() {
		if (lblNumAcciones == null) {
			lblNumAcciones = new JLabel("Número de acciones");
			lblNumAcciones.setFont(new Font("Tahoma", Font.PLAIN, 16));
		}
		return lblNumAcciones;
	}
	private JSpinner getSpinner() {
		if (spinner == null) {
			spinner = new JSpinner();
			spinner.setModel(new SpinnerNumberModel(Integer.valueOf(1), Integer.valueOf(1), null, Integer.valueOf(1)));
			spinner.setPreferredSize(new Dimension(50, 20));
		}
		return spinner;
	}
	private JPanel getPanel_3_1() {
		if (panel_3_1 == null) {
			panel_3_1 = new JPanel();
			panel_3_1.add(getLblAccionesDisp());
			panel_3_1.add(getLblAccionesDispReales());
		}
		return panel_3_1;
	}
	private JLabel getLblAccionesDisp() {
		if (lblAccionesDisp == null) {
			lblAccionesDisp = new JLabel("Acciones Disponibles:");
			lblAccionesDisp.setFont(new Font("Tahoma", Font.PLAIN, 16));
		}
		return lblAccionesDisp;
	}
	private JLabel getLblAccionesDispReales() {
		if (lblAccionesDispReales == null) {
			lblAccionesDispReales = new JLabel("0");
			lblAccionesDispReales.setFont(new Font("Tahoma", Font.PLAIN, 16));
		}
		return lblAccionesDispReales;
	}
	private JPanel getPanel_8_1() {
		if (panel_8_1 == null) {
			panel_8_1 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_8_1.getLayout();
			flowLayout.setAlignment(FlowLayout.RIGHT);
			panel_8_1.add(getBtnConfirmarCampaña());
			panel_8_1.add(getBtnSalir2());
		}
		return panel_8_1;
	}
	private JButton getBtnConfirmarCampaña() {
		if (btnConfirmarCampaña == null) {
			btnConfirmarCampaña = new JButton("Comprar");
			btnConfirmarCampaña.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					comprar();
				}
			});
			btnConfirmarCampaña.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnConfirmarCampaña;
	}
	
	
	private boolean puedesComprar() {
		if (campañaService.getFase() != 3 && accionesService.getTotalAcciones() == 0) {
			JOptionPane.showMessageDialog(null, "Tienes  \n" +
					 "para poder comprar acciones", "info", JOptionPane.INFORMATION_MESSAGE);
			return false;
		}
		return true;
	}
	
	private void comprarAcciones() {
		int total = (int)spinner.getValue();
		accionesService.comprarAccionesCampaña(campañaService.getCampañaId(),
				accionesService.getAccionistaId(), total);
		campañaService.restarAcciones(accionesService.getPrecampañaId(), total);
	}
	
	private boolean suficientesAccionesDisponibles() {
		if (campañaService.suficientesAccionesDisponibles(
				(int) spinner.getValue())) {
			return true;
		}
		JOptionPane.showMessageDialog(null, "No hay disponibles tantas acciones", "Error", JOptionPane.ERROR_MESSAGE);
		return false;
	}
	
	private boolean tengoSuficienteAcciones() {
		if (campañaService.suficientesAcciones(accionesService.getPrecampañaId(),
				accionesService.getAccionistaId(), (int) spinner.getValue())) {
			return true;
		}
		else {
			JOptionPane.showMessageDialog(null, "No puedes comprar más acciones "
					+ "de las que tenias en \n propiedad antes de comenzar la campaña", "Error", JOptionPane.ERROR_MESSAGE);
			return false;
		}
	}
	
	private JButton getBtnSalir2() {
		if (btnSalir2 == null) {
			btnSalir2 = new JButton("Salir");
			btnSalir2.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					spinner.setValue(1);
					dispose();
				}
			});
			btnSalir2.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnSalir2;
	}
	private JLabel getLblAccionistaId() {
		if (lblAccionistaId == null) {
			lblAccionistaId = new JLabel("ID:");
			lblAccionistaId.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblAccionistaId;
	}
	private JTextField getTfAccionistaId() {
		if (tfAccionistaId == null) {
			tfAccionistaId = new JTextField();
			tfAccionistaId.setColumns(10);
		}
		return tfAccionistaId;
	}
	private JPanel getPanel_13() {
		if (panel_13 == null) {
			panel_13 = new JPanel();
			panel_13.add(getBtnSalir_1_1());
		}
		return panel_13;
	}
	private JPanel getPanel_14() {
		if (panel_14 == null) {
			panel_14 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_14.getLayout();
			flowLayout.setAlignment(FlowLayout.RIGHT);
			panel_14.add(getBtnConfirmar2());
			panel_14.add(getBtnSalir_1());
		}
		return panel_14;
	}
	private JButton getBtnSalir_1() {
		if (btnSalir == null) {
			btnSalir = new JButton("Salir");
			btnSalir.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnSalir;
	}
	private JButton getBtnSalir_1_1() {
		if (btnRegistrate == null) {
			btnRegistrate = new JButton("Registrate");
			btnRegistrate.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					if (existeCampaña()) {
						if (campañaService.getFase() == 3) {
							CardLayout cl = (CardLayout) (contentPane.getLayout());
					        cl.show(contentPane, "ventanaRegistro");
						}
						else {
							JOptionPane.showMessageDialog(null, "Hasta que comience la fase 3"
									+ " no puedes comprar acciones de campañas. \n"
									+ "La fase actual es: " + campañaService.getFase() , "Info", JOptionPane.INFORMATION_MESSAGE);
						}
					}
					else {
						JOptionPane.showMessageDialog(null, "No hay ninguna campaña activa", "Info", JOptionPane.INFORMATION_MESSAGE);
					}
				}
			});
			btnRegistrate.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnRegistrate;
	}
	private JButton getBtnConfirmar2() {
		if (btnConfirmar2 == null) {
			btnConfirmar2 = new JButton("Confirmar");
			btnConfirmar2.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					String id = getTfAccionistaId().getText(); 
					if (comprobarCampo(id)) {
						iniciarSesion(id);
					} else {
						JOptionPane.showMessageDialog(null, "Introduzca correctamente el campo", "Error", JOptionPane.ERROR_MESSAGE);
					}
				}
			});
			btnConfirmar2.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnConfirmar2;
	}
	

	private void iniciarSesion(String id) {
		Accionista accionista = userService.logIn(Integer.parseInt(id));
		if (accionista.getId() != -1) {
			if (accionista.getEstado() == 0 || 
					(existeCampaña() && campañaService.getFase() == 3)) {
				accionesService.setAccionista(accionista);
				cambioComprar();
			} else {
				JOptionPane.showMessageDialog(null, "Han comprado tus acciones. "
						+ "No formas parte de los accionistas \n"
						+ "espera hasta la siguiente campaña para comprar acciones", "Error", JOptionPane.ERROR_MESSAGE);
			}
		} else {
			JOptionPane.showMessageDialog(null, "Usuario no encontrado", "Error", JOptionPane.ERROR_MESSAGE);
		}
	}
	
	private void comprar() {
		if (puedesComprar()) {
			if (suficientesAccionesDisponibles() && tengoSuficienteAcciones()) {
				comprarAcciones();
				facturaService.finalizarCompraAcciones((int)spinner.getValue() * 100);
				getLblAccionesDispReales().setText(""+campañaService.getAccionesDisponibles());
				spinner.setValue(1);
				JOptionPane.showMessageDialog(null, "La compra se ha realizado con éxito", "info", JOptionPane.INFORMATION_MESSAGE);
			}
		}
	}
	
	public boolean comprobarCampo(String cadena) {
		return !cadena.isBlank() && cadena.matches("\\d+");
	}
	
	private JPanel getPanel_15() {
		if (panel_15 == null) {
			panel_15 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_15.getLayout();
			flowLayout.setVgap(20);
			flowLayout.setAlignment(FlowLayout.RIGHT);
			panel_15.add(getLblUsuario());
		}
		return panel_15;
		
		
	}
	private JPanel getPanel_16() {
		if (panel_16 == null) {
			panel_16 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_16.getLayout();
			flowLayout.setVgap(20);
			flowLayout.setAlignment(FlowLayout.LEFT);
			panel_16.add(getTxtUsuario());
		}
		return panel_16;
	}
	private JPanel getPanel_17() {
		if (panel_17 == null) {
			panel_17 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_17.getLayout();
			flowLayout.setVgap(20);
			flowLayout.setAlignment(FlowLayout.RIGHT);
			panel_17.add(getLblContraseña());
		}
		return panel_17;
	}
	private JPanel getPanel_18() {
		if (panel_18 == null) {
			panel_18 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_18.getLayout();
			flowLayout.setVgap(20);
			flowLayout.setAlignment(FlowLayout.LEFT);
			panel_18.add(getPasswordField_1());
		}
		return panel_18;
	}
	private JLabel getLblUsuario() {
		if (lblUsuario == null) {
			lblUsuario = new JLabel("Usuario:");
			lblUsuario.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblUsuario;
	}
	private JLabel getLblContraseña() {
		if (lblContraseña == null) {
			lblContraseña = new JLabel("Contraseña");
			lblContraseña.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblContraseña;
	}
	private JTextField getTxtUsuario() {
		if (txtUsuario == null) {
			txtUsuario = new JTextField();
			txtUsuario.setColumns(10);
		}
		return txtUsuario;
	}
	private JPasswordField getPasswordField_1() {
		if (passwordField == null) {
			passwordField = new JPasswordField();
			passwordField.setPreferredSize(new Dimension(100, 20)); 
		}
		return passwordField;
	}
}
