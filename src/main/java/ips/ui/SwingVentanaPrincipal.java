package ips.ui;

import javax.swing.JFrame;

import ips.service.IPSPL3EQ2;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
<<<<<<< Upstream, based on origin/rama_david
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.BorderLayout;
import javax.swing.JPanel;
import java.awt.GridLayout;
import java.awt.Color;
=======
import net.miginfocom.swing.MigLayout;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
<<<<<<< Upstream, based on origin/rama_david
>>>>>>> fca27ba Avances en historia de usuario número 25532
=======
import java.awt.BorderLayout;
import javax.swing.JPanel;
import java.awt.GridLayout;
import javax.swing.UIManager;
import java.awt.Color;
>>>>>>> ade4781 Interfaz grafica miguel

/**
 * Punto de entrada principal que incluye botones para la ejecucion de las
 * pantallas de las aplicaciones de ejemplo y acciones de inicializacion de la
 * base de datos. No sigue MVC pues es solamente temporal para que durante el
 * desarrollo se tenga posibilidad de realizar acciones de inicializacion
 */
public class SwingVentanaPrincipal {

	private JFrame frmIpspleq;
	private JButton btAniadirEmpleados;
	private JButton btnCompraEntradas;
	JPanel panel;
	private IPSPL3EQ2 serviceManager; // Objeto que une la lógica con la UI

	/**
	 * Create the application.
	 */
	public SwingVentanaPrincipal() {
		this.serviceManager = new IPSPL3EQ2();
		initialize();
	}

	public void run() {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SwingVentanaPrincipal window = new SwingVentanaPrincipal();
					window.getFrame().setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmIpspleq = new JFrame();
		frmIpspleq.setTitle("IPS-PL3-EQ2");
<<<<<<< Upstream, based on origin/rama_david
<<<<<<< Upstream, based on origin/rama_david
		frmIpspleq.setBounds(0, 0, 466, 389);
=======
		frmIpspleq.setBounds(0, 0, 456, 258);
>>>>>>> fca27ba Avances en historia de usuario número 25532
=======
		frmIpspleq.setBounds(0, 0, 466, 389);
>>>>>>> ade4781 Interfaz grafica miguel
		frmIpspleq.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
<<<<<<< Upstream, based on origin/rama_david
<<<<<<< Upstream, based on origin/rama_david
		frmIpspleq.getContentPane().setLayout(new BorderLayout(0, 0));
=======
		frmIpspleq.getContentPane().setLayout(new MigLayout("", "[115px][][][][][][][][][][]", "[21px][21px][][]"));
=======
		frmIpspleq.getContentPane().setLayout(new BorderLayout(0, 0));
>>>>>>> ade4781 Interfaz grafica miguel
		
		JLabel lbTitulo = new JLabel("IPS PL3 Equipo 2");
		lbTitulo.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 35));
		lbTitulo.setHorizontalAlignment(SwingConstants.CENTER);
<<<<<<< Upstream, based on origin/rama_david
		frmIpspleq.getContentPane().add(lbTitulo, "cell 1 1,alignx center");
>>>>>>> fca27ba Avances en historia de usuario número 25532
=======
		frmIpspleq.getContentPane().add(lbTitulo, BorderLayout.NORTH);
>>>>>>> ade4781 Interfaz grafica miguel
		
<<<<<<< Upstream, based on origin/rama_david
		JLabel lbTitulo = new JLabel("IPS PL3 Equipo 2");
		lbTitulo.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 35));
		lbTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		frmIpspleq.getContentPane().add(lbTitulo, BorderLayout.NORTH);
		
		panel = new JPanel();
		frmIpspleq.getContentPane().add(panel, BorderLayout.CENTER);
		panel.setLayout(new GridLayout(0, 3, 10, 4));
		panel.add(getBtAniadirEmpleados());
		
		JButton btnAnadirEquipos = new JButton("Añadir equipos");
		btnAnadirEquipos.setBackground(Color.LIGHT_GRAY);
		btnAnadirEquipos.setForeground(Color.BLACK);
		panel.add(btnAnadirEquipos);
		
		JButton btModificarEmpleados = new JButton("Modificar empleados");
		btModificarEmpleados.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				SwingEditarEmpleados sw = new SwingEditarEmpleados(serviceManager);
				sw.setVisible(true);
			}
		});
		btModificarEmpleados.setBackground(Color.LIGHT_GRAY);
		btModificarEmpleados.setForeground(Color.BLACK);
		panel.add(btModificarEmpleados);
		
		JButton btCompraEntradas = new JButton("Compra Entradas");
		btCompraEntradas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				SwingCompraEntradas nce = new SwingCompraEntradas(serviceManager);
=======
		panel = new JPanel();
		frmIpspleq.getContentPane().add(panel, BorderLayout.CENTER);
		panel.setLayout(new GridLayout(0, 3, 10, 4));
		panel.add(getBtAniadirEmpleados());
		
		JButton btnAnadirEquipos = new JButton("Añadir equipos");
		btnAnadirEquipos.setBackground(Color.LIGHT_GRAY);
		btnAnadirEquipos.setForeground(Color.BLACK);
		panel.add(btnAnadirEquipos);
		
		JButton btModificarEmpleados = new JButton("Modificar empleados");
		btModificarEmpleados.setBackground(Color.LIGHT_GRAY);
		btModificarEmpleados.setForeground(Color.BLACK);
		panel.add(btModificarEmpleados);
		
		JButton btCompraEntradas = new JButton("Compra Entradas");
		btCompraEntradas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				SwingCompraEntradas nce = new SwingCompraEntradas();
>>>>>>> ade4781 Interfaz grafica miguel
				nce.setVisible(true);
			}
		});
		btCompraEntradas.setForeground(Color.BLACK);
		btCompraEntradas.setBackground(Color.LIGHT_GRAY);
		panel.add(btCompraEntradas);
	
		btnAnadirEquipos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				SwingAnadirEquipos sw = new SwingAnadirEquipos(serviceManager);
				sw.setVisible(true);
			}
		});
<<<<<<< Upstream, based on origin/rama_david
<<<<<<< Upstream, based on origin/rama_david
=======
		frmIpspleq.getContentPane().add(getBtAniadirEmpleados(), "cell 0 3,alignx center,aligny center");
		frmIpspleq.getContentPane().add(btnAnadirEquipos, "cell 1 3,alignx center,aligny center");
		
		JButton btModificarEmpleados = new JButton("Modificar empleados");
		btModificarEmpleados.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				SwingEditarEmpleados sw = new SwingEditarEmpleados(serviceManager);
				sw.setVisible(true);
			}
		});
		frmIpspleq.getContentPane().add(btModificarEmpleados, "cell 2 3");
>>>>>>> fca27ba Avances en historia de usuario número 25532
=======
>>>>>>> ade4781 Interfaz grafica miguel
	}

	public JFrame getFrame() {
		return this.frmIpspleq;
	}

	private JButton getBtAniadirEmpleados() {
		if (btAniadirEmpleados == null) {
			btAniadirEmpleados = new JButton("Añadir empleados");
			btAniadirEmpleados.setBackground(Color.LIGHT_GRAY);
			btAniadirEmpleados.setForeground(Color.BLACK);
			btAniadirEmpleados.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					SwingAniadirEmpleados sw = new SwingAniadirEmpleados(serviceManager);
					sw.setVisible(true);
				}
			});
		}
		return btAniadirEmpleados;
	}
	
	
	
	
	
}