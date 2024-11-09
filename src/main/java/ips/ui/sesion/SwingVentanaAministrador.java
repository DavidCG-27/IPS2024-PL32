package ips.ui.sesion;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import ips.service.AccionesService;
import ips.service.CampañaService;
import ips.service.EmpleadosService;
import ips.service.EntradasService;
import ips.service.FacturaService;
import ips.service.NoticiasService;
import ips.service.TiendaService;
import ips.service.UsuariosService;
import ips.ui.SwingAnadirEquipos;
import ips.ui.SwingAnadirPartidos;
import ips.ui.SwingAniadirEmpleados;
import ips.ui.SwingAsignaFranjas;
import ips.ui.SwingCompraAbonos;
import ips.ui.SwingCompraEntradas;
import ips.ui.SwingComprarCampaña;
import ips.ui.SwingCreacionFranjas;
import ips.ui.SwingEditarEmpleados;
import ips.ui.SwingGestionarEntrenamientos;
import ips.ui.SwingGestionarInstalaciones;
import ips.ui.SwingHistorialVentas;
import ips.ui.SwingHorarioEmpleados;
import ips.ui.SwingJardineros;
import ips.ui.SwingLanzarCampañas;
import ips.ui.SwingLogin;
import ips.ui.SwingTienda;
import ips.ui.noticias.SwingCrearNoticias;
import ips.ui.noticias.SwingMostrarNoticias;

public class SwingVentanaAministrador extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel panelBotones;
	private EmpleadosService empleadosService;
	private TiendaService tiendaService;
	private FacturaService facturaService;
	private CampañaService campañaService;
	private NoticiasService noticiasService;
	private EntradasService entradasService;
	private JLabel lbTitulo;
	private AccionesService accionesService;
	private UsuariosService userService; 
	private JPanel panelBotonesMenu;
	private JButton btnSalirAInicio;
	



	/**
	 * Create the frame.
	 */
	public SwingVentanaAministrador() {
		empleadosService = new EmpleadosService();
		tiendaService = new TiendaService();
		facturaService = new FacturaService();
		campañaService = new CampañaService();
		noticiasService = new NoticiasService();
		entradasService = new EntradasService();
		accionesService = new AccionesService();
		userService = new UsuariosService();
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1200, 400);
		setIconImage(Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España");

		contentPane = new JPanel(new BorderLayout(10, 10));
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);

		contentPane.add(getLbTitulo(), BorderLayout.NORTH);
		contentPane.add(getPanelBotones(), BorderLayout.CENTER);
		contentPane.add(getPanelBotonesMenu(), BorderLayout.SOUTH);
		
		setLocationRelativeTo(null); 
	}

	public void run() {
		this.setVisible(true);
	}

	private JLabel getLbTitulo() {
		if (lbTitulo == null) {
			lbTitulo = new JLabel("IPS PL3 Equipo 2", SwingConstants.CENTER);
			lbTitulo.setFont(new Font("Arial", Font.BOLD, 24));
		}
		return lbTitulo;
	}
	
	private JPanel getPanelBotones() {
		if (panelBotones == null) {
			panelBotones = new JPanel(new GridLayout(4, 3, 10, 10));
			panelBotones.setBackground(Color.WHITE);
			panelBotones.setBorder(new EmptyBorder(10, 10, 10, 10));
			panelBotones.add(createButton("Añadir Empleados", e -> new SwingAniadirEmpleados(empleadosService).setVisible(true), Color.green));
			panelBotones.add(createButton("Añadir Equipos", e -> new SwingAnadirEquipos(empleadosService).setVisible(true), Color.BLUE));
			panelBotones.add(createButton("Añadir Horarios", e -> new SwingHorarioEmpleados(empleadosService).setVisible(true), Color.green));
			panelBotones.add(createButton("Añadir Partidos", e -> new SwingAnadirPartidos(empleadosService).setVisible(true), Color.BLUE));
			panelBotones.add(createButton("Asignar Entrenamientos", e -> new SwingGestionarEntrenamientos(empleadosService).setVisible(true), Color.BLUE));
			panelBotones.add(createButton("Asignar Entrevistas", e -> new SwingAsignaFranjas(empleadosService).setVisible(true), Color.red));
			panelBotones.add(createButton("Comprar Entradas", e -> new SwingCompraEntradas(entradasService).setVisible(true), Color.red));
			panelBotones.add(createButton("Crear Franjas Entrevista", e -> new SwingCreacionFranjas(empleadosService).setVisible(true), Color.red));
			panelBotones.add(createButton("Crear Noticias", e -> new SwingCrearNoticias(noticiasService).setVisible(true), Color.green));
			panelBotones.add(createButton("Gestionar reservas instalaciones", e -> new SwingGestionarInstalaciones(empleadosService).setVisible(true), Color.BLUE));
			panelBotones.add(createButton("Historial de Ventas", e -> new SwingHistorialVentas(facturaService).setVisible(true), Color.orange));
			panelBotones.add(createButton("Tareas Jardineros", e -> new SwingJardineros(empleadosService).setVisible(true), Color.green));
			panelBotones.add(createButton("Tienda", e -> new SwingTienda(tiendaService, facturaService).setVisible(true), Color.orange));
			panelBotones.add(createButton("Modificar Empleados", e -> new SwingEditarEmpleados(empleadosService).setVisible(true), Color.green));
			panelBotones.add(createButton("Lanzar Campañas", e -> new SwingLanzarCampañas(campañaService).setVisible(true), Color.green));
			panelBotones.add(createButton("Mis acciones", e -> new SwingLogin(userService, accionesService).setVisible(true), Color.blue));
			panelBotones.add(createButton("Acciones de Campañas", e -> new SwingComprarCampaña(userService, campañaService, accionesService, facturaService).setVisible(true), Color.blue));
			panelBotones.add(createButton("Mostrar noticias", e -> new SwingMostrarNoticias(noticiasService).setVisible(true), Color.green));
			panelBotones.add(createButton("Lanzar Campañas", e -> new SwingLanzarCampañas(campañaService).setVisible(true), Color.orange));
			panelBotones.add(createButton("Abonos", e -> new SwingCompraAbonos(entradasService).setVisible(true), Color.red));
		}
		return panelBotones;
	}
	
	private JButton createButton(String text, ActionListener action,Color color) {
		JButton button = new JButton(text);
		button.setFont(new Font("Arial Black", Font.BOLD, 12));
		button.setBorder(new LineBorder(color, 2));
		button.addActionListener(action);
		return button;
	}
	private JPanel getPanelBotonesMenu() {
		if (panelBotonesMenu == null) {
			panelBotonesMenu = new JPanel();
			panelBotonesMenu.setBackground(new Color(255, 255, 255));
			panelBotonesMenu.setLayout(new BoxLayout(panelBotonesMenu, BoxLayout.X_AXIS));
			panelBotonesMenu.add(getBtnSalirAInicio());
		}
		return panelBotonesMenu;
	}
	private JButton getBtnSalirAInicio() {
		if (btnSalirAInicio == null) {
			btnSalirAInicio = new JButton("Volver al inicio");
			btnSalirAInicio.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					new SwingInicio().run();
					dispose();
				}
			});
		}
		return btnSalirAInicio;
	}
}