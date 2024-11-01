package ips.ui;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import ips.service.CampañaService;
import ips.service.EmpleadosService;
import ips.service.FacturaService;
import ips.service.NoticiasService;
import ips.service.TiendaService;
import ips.ui.noticias.SwingCrearNoticias;

public class SwingVentanaPrincipal extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel panel;
	private JButton btModificarEmpleados;
	private JButton btAniadirEmpleados;
	private JButton btCompraEntradas;
	private JButton btAniadirEquipos;
	private EmpleadosService empleadosService;
	private JLabel lbTitulo;  
	private TiendaService tiendaService;
	private FacturaService facturaService;
	private CampañaService campañaService;
	private NoticiasService noticiasService;
	private JButton btTienda;
	private JButton btnFranjasEntrevistas;
	private JButton btnHorarios;
	private JButton btnGestInstalaciones;
	private JButton btHistorialVentas;
	private JButton btnEntrevista;
	private JButton btLanzarCampaña;
	private JButton btnEntrenamientos;
	private JButton btCrearNoticias;


	/**
	 * Create the frame.
	 */
	public SwingVentanaPrincipal() {
		empleadosService = new EmpleadosService();
		tiendaService = new TiendaService();
		facturaService = new FacturaService();
		campañaService = new CampañaService();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 563, 336);
		setIconImage(Toolkit.getDefaultToolkit().getImage(SwingVentanaPrincipal.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España");
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.add(getPanel(), BorderLayout.CENTER);
		contentPane.add(getLbTitulo_1(), BorderLayout.NORTH);
	}

	public void run() {
		this.setVisible(true);
	}

	private JPanel getPanel() {
		if (panel == null) {
			panel = new JPanel();
			panel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 20));
			panel.add(getBtAniadirEmpleados());
			panel.add(getBtModificarEmpleados());
			panel.add(getBtCompraEntradas());
			panel.add(getBtAniadirEquipos());
			panel.add(getBtTienda());
			panel.add(getBtnFranjasEntrevistas());
			panel.add(getBtHistorialVentas());
			panel.add(getBtnHorarios());
			panel.add(getBtnGestInstalaciones());
			panel.add(getBtnEntrevista());
			panel.add(getBtLanzarCampaña());
			panel.add(getBtnEntrenamientos());
			panel.add(getBtCrearNoticias());
		}
		return panel;
	}

	private JButton getBtModificarEmpleados() {
		if (btModificarEmpleados == null) {
			btModificarEmpleados = new JButton("Modificar Empleados");
			btModificarEmpleados.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					SwingEditarEmpleados sw = new SwingEditarEmpleados(empleadosService);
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
				@Override
				public void actionPerformed(ActionEvent e) {
					SwingAniadirEmpleados sw = new SwingAniadirEmpleados(empleadosService);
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
				@Override
				public void actionPerformed(ActionEvent e) {
					SwingCompraEntradas sw = new SwingCompraEntradas(empleadosService);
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
				@Override
				public void actionPerformed(ActionEvent e) {
					SwingAnadirEquipos sw = new SwingAnadirEquipos(empleadosService);
					sw.setVisible(true);
				}
			});
		}
		return btAniadirEquipos;
	}

	private JLabel getLbTitulo_1() {
		if (lbTitulo == null) {
			lbTitulo = new JLabel("IPS PL3 Equipo 2");
			lbTitulo.setHorizontalAlignment(SwingConstants.CENTER);
			lbTitulo.setFont(new Font("Arial", Font.BOLD, 18));
		}
		return lbTitulo;
	}
	private JButton getBtTienda() {
		if (btTienda == null) {
			btTienda = new JButton("Tienda");
			btTienda.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					SwingTienda st = new SwingTienda(tiendaService, facturaService);
					st.setVisible(true);
				}
			});
		}
		return btTienda;
	}
	private JButton getBtnHorarios() {
		if (btnHorarios == null) {
			btnHorarios = new JButton("Añadir Horarios");
			btnHorarios.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					SwingHorarioEmpleados sw = new SwingHorarioEmpleados(empleadosService);
					sw.setVisible(true);
				}
			});
		}
		return btnHorarios;
	}
	private JButton getBtHistorialVentas() {
		if (btHistorialVentas == null) {
			btHistorialVentas = new JButton("Historial de ventas");
			btHistorialVentas.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					SwingHistorialVentas sh = new SwingHistorialVentas(facturaService);
					sh.setVisible(true);
				}
			});
		}
		return btHistorialVentas;
	}
	
	private JButton getBtnGestInstalaciones() {
		if (btnGestInstalaciones == null) {
			btnGestInstalaciones = new JButton("Gestionar Reservas Instalaciones");
			btnGestInstalaciones.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					SwingGestionarInstalaciones sw = new SwingGestionarInstalaciones(empleadosService);
					sw.setVisible(true);
				}
			});
		}
		return btnGestInstalaciones;
	}
	
	
	
	private JButton getBtnFranjasEntrevistas() {
		if (btnFranjasEntrevistas == null) {
			btnFranjasEntrevistas = new JButton("Crear Franjas");
			btnFranjasEntrevistas.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					SwingCreacionFranjas sw = new SwingCreacionFranjas(empleadosService);
					sw.setVisible(true);
				}
			});
		}
		return btnFranjasEntrevistas;
	}
	private JButton getBtnEntrevista() {
		if (btnEntrevista == null) {
			btnEntrevista = new JButton("Asignar entrevistas");
			btnEntrevista.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					SwingAsignaFranjas sa = new SwingAsignaFranjas(empleadosService);
					sa.setVisible(true);
				}
			});
		}
		return btnEntrevista;
	}
	
	private JButton getBtLanzarCampaña() {
		if (btLanzarCampaña == null) {
			btLanzarCampaña = new JButton("Lanzar Campaña");
			btLanzarCampaña.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					SwingLanzarCampañas sl = new SwingLanzarCampañas(campañaService);
					sl.setVisible(true);
				}
			});
		}
		return btLanzarCampaña;
	}
	private JButton getBtnEntrenamientos() {
		if (btnEntrenamientos == null) {
			btnEntrenamientos = new JButton("Asignar horarios entrenamiento");
			btnEntrenamientos.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					SwingGestionarEntrenamientos sa = new SwingGestionarEntrenamientos(empleadosService);
					sa.setVisible(true);
				}
			});
		}
		return btnEntrenamientos;
	}
	private JButton getBtCrearNoticias() {
		if (btCrearNoticias == null) {
			btCrearNoticias = new JButton("Crear Noticias");
			btCrearNoticias.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					SwingCrearNoticias sc = new SwingCrearNoticias(noticiasService);
					sc.setVisible(true);
				}
			});
		}
		return btCrearNoticias;
	}
}
