package ips.ui;

import javax.swing.JFrame;

import ips.service.IPSPL3EQ2;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.BorderLayout;
import javax.swing.JPanel;
import java.awt.GridLayout;
import java.awt.Color;
import java.awt.BorderLayout;
import javax.swing.JPanel;
import java.awt.GridLayout;
import javax.swing.UIManager;
import java.awt.Color;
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
	private JPanel panel;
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
		frmIpspleq.setBounds(0, 0, 466, 389);
		frmIpspleq.setBounds(0, 0, 466, 389);
		frmIpspleq.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
		frmIpspleq.getContentPane().setLayout(new BorderLayout(0, 0));
		
		JLabel lbTitulo = new JLabel("IPS PL3 Equipo 2");
		lbTitulo.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 35));
		lbTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		frmIpspleq.getContentPane().add(lbTitulo, "cell 1 1,alignx center");
		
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
		frmIpspleq.getContentPane().add(getBtAniadirEmpleados(), "cell 0 3,alignx center,aligny center");
		frmIpspleq.getContentPane().add(btnAnadirEquipos, "cell 1 3,alignx center,aligny center");
		frmIpspleq.getContentPane().add(btModificarEmpleados, "cell 2 3");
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