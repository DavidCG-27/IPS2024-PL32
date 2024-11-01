package ips.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import ips.service.EmpleadosService;
import ips.service.FacturaService;
import ips.service.NoticiasService;
import ips.service.TiendaService;
import ips.ui.noticias.SwingCrearNoticias;

public class SwingVentanaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel panelBotones;
	private EmpleadosService empleadosService;
	private TiendaService tiendaService;
	private FacturaService facturaService;
	private NoticiasService noticiasService;
	private JLabel lbTitulo;

	public SwingVentanaPrincipal() {
		empleadosService = new EmpleadosService();
		tiendaService = new TiendaService();
		facturaService = new FacturaService();
		noticiasService = new NoticiasService();

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1200, 400);
		setIconImage(Toolkit.getDefaultToolkit().getImage(SwingVentanaPrincipal.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España");

		contentPane = new JPanel(new BorderLayout(10, 10));
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);

		contentPane.add(getLbTitulo(), BorderLayout.NORTH);
		contentPane.add(getPanelBotones(), BorderLayout.CENTER);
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
			panelBotones.add(createButton("Añadir Empleados", e -> new SwingAniadirEmpleados(empleadosService).setVisible(true)));
			panelBotones.add(createButton("Añadir Equipos", e -> new SwingAnadirEquipos(empleadosService).setVisible(true)));
			panelBotones.add(createButton("Añadir Horarios", e -> new SwingHorarioEmpleados(empleadosService).setVisible(true)));
			panelBotones.add(createButton("Añadir Partidos", e -> new SwingAnadirPartidos(empleadosService).setVisible(true)));
			panelBotones.add(createButton("Asignar Entrenamientos", e -> new SwingGestionarEntrenamientos(empleadosService).setVisible(true)));
			panelBotones.add(createButton("Asignar Entrevistas", e -> new SwingAsignaFranjas(empleadosService).setVisible(true)));
			panelBotones.add(createButton("Comprar Entradas", e -> new SwingCompraEntradas(empleadosService).setVisible(true)));
			panelBotones.add(createButton("Crear Franjas Entrevista", e -> new SwingCreacionFranjas(empleadosService).setVisible(true)));
			panelBotones.add(createButton("Crear Noticias", e -> new SwingCrearNoticias(noticiasService).setVisible(true)));
			panelBotones.add(createButton("Gestionar reservas instalaciones", e -> new SwingGestionarInstalaciones(empleadosService).setVisible(true)));
			panelBotones.add(createButton("Historial de Ventas", e -> new SwingHistorialVentas(facturaService).setVisible(true)));
			panelBotones.add(createButton("Tienda", e -> new SwingTienda(tiendaService, facturaService).setVisible(true)));
			panelBotones.add(createButton("Modificar Empleados", e -> new SwingEditarEmpleados(empleadosService).setVisible(true)));
		}
		return panelBotones;
	}

	private JButton createButton(String text, ActionListener action) {
		JButton button = new JButton(text);
		button.setFont(new Font("Arial", Font.PLAIN, 14));
		button.addActionListener(action);
		return button;
	}
}
