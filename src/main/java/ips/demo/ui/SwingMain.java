package ips.demo.ui;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

/**
 * Punto de entrada principal que incluye botones para la ejecucion de las pantallas 
 * de las aplicaciones de ejemplo
 * y acciones de inicializacion de la base de datos.
 * No sigue MVC pues es solamente temporal para que durante el desarrollo se tenga posibilidad
 * de realizar acciones de inicializacion
 */
public class SwingMain {

	private JFrame frmIpspleq;
	private JButton btAniadirEmpleados;

	/**
	 * Create the application.
	 */
	public SwingMain() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmIpspleq = new JFrame();
		frmIpspleq.setTitle("IPS-PL3-EQ2");
		frmIpspleq.setBounds(0, 0, 287, 185);
		frmIpspleq.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
		frmIpspleq.getContentPane().setLayout(new BoxLayout(frmIpspleq.getContentPane(), BoxLayout.Y_AXIS));
		frmIpspleq.getContentPane().add(getBtAniadirEmpleados());
	}

	public JFrame getFrame() { return this.frmIpspleq; }
	
	private JButton getBtAniadirEmpleados() {
		if (btAniadirEmpleados == null) {
			btAniadirEmpleados = new JButton("Añadir empleados");
			btAniadirEmpleados.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					SwingAniadirEmpleados sw = new SwingAniadirEmpleados();
					sw.setVisible(true);
				}
			});
		}
		return btAniadirEmpleados;
	}
}
