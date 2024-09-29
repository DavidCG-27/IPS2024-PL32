package ips.demo.ui;


import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import net.miginfocom.swing.MigLayout;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JButton;

public class SwingAniadirEmpleados extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lbNombre;
	private JTextField txNombre;
	private JLabel lbApellidos;
	private JTextField txApellidos;
	private JLabel lbDni;
	private JTextField txDni;
	private JLabel lbTlf;
	private JTextField txTlf;
	private JLabel lbDatosPersonales;
	private JLabel lbDatosProfesionales;
	private JLabel lbFecha;
	private JTextField txFechaNacimiento;
	private JLabel lbEmpleadoDeportivo;
	private JCheckBox cbEmpleadoDeportivo;
	private JButton btContinuar;

	/**
	 * Create the frame.
	 */
	public SwingAniadirEmpleados() {
		setBounds(100, 100, 724, 452);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		this.setModal(true);
		contentPane.setLayout(new MigLayout("", "[][grow]", "[][][][][][][][][][][][][][][][]"));
		contentPane.add(getLbDatosPersonales(), "cell 1 0,alignx center");
		contentPane.add(getLbNombre(), "cell 0 1,alignx trailing");
		contentPane.add(getTxNombre(), "cell 1 1");
		contentPane.add(getLbApellidos(), "cell 0 2,alignx trailing");
		contentPane.add(getTxApellidos(), "cell 1 2");
		contentPane.add(getLbDni(), "cell 0 3,alignx trailing");
		contentPane.add(getTxDni(), "cell 1 3");
		contentPane.add(getLbTlf(), "cell 0 4,alignx trailing");
		contentPane.add(getTxTlf(), "cell 1 4");
		contentPane.add(getLbFecha(), "cell 0 5,alignx trailing");
		contentPane.add(getTxFechaNacimiento(), "cell 1 5,alignx left");
		contentPane.add(getLbDatosProfesionales(), "cell 1 6,alignx center");
		contentPane.add(getLbEmpleadoDeportivo(), "cell 0 7");
		contentPane.add(getCbEmpleadoDeportivo(), "cell 1 7");
		contentPane.add(getBtContinuar(), "cell 1 15,alignx right");
	}

	private JLabel getLbNombre() {
		if (lbNombre == null) {
			lbNombre = new JLabel("Nombre: ");
		}
		return lbNombre;
	}
	private JTextField getTxNombre() {
		if (txNombre == null) {
			txNombre = new JTextField();
			txNombre.setColumns(10);
		}
		return txNombre;
	}
	private JLabel getLbApellidos() {
		if (lbApellidos == null) {
			lbApellidos = new JLabel("Apellidos:");
		}
		return lbApellidos;
	}
	private JTextField getTxApellidos() {
		if (txApellidos == null) {
			txApellidos = new JTextField();
			txApellidos.setColumns(10);
		}
		return txApellidos;
	}
	private JLabel getLbDni() {
		if (lbDni == null) {
			lbDni = new JLabel("DNI:");
		}
		return lbDni;
	}
	private JTextField getTxDni() {
		if (txDni == null) {
			txDni = new JTextField();
			txDni.setColumns(10);
		}
		return txDni;
	}
	private JLabel getLbTlf() {
		if (lbTlf == null) {
			lbTlf = new JLabel("Teléfono");
		}
		return lbTlf;
	}
	private JTextField getTxTlf() {
		if (txTlf == null) {
			txTlf = new JTextField();
			txTlf.setColumns(10);
		}
		return txTlf;
	}
	private JLabel getLbDatosPersonales() {
		if (lbDatosPersonales == null) {
			lbDatosPersonales = new JLabel("Datos Personales");
			lbDatosPersonales.setFont(new Font("Arial Black", Font.BOLD, 10));
		}
		return lbDatosPersonales;
	}
	private JLabel getLbDatosProfesionales() {
		if (lbDatosProfesionales == null) {
			lbDatosProfesionales = new JLabel("Datos Profesionales");
			lbDatosProfesionales.setFont(new Font("Arial Black", Font.BOLD, 10));
		}
		return lbDatosProfesionales;
	}
	private JLabel getLbFecha() {
		if (lbFecha == null) {
			lbFecha = new JLabel("Fecha Nacimiento");
		}
		return lbFecha;
	}
	private JTextField getTxFechaNacimiento() {
		if (txFechaNacimiento == null) {
			txFechaNacimiento = new JTextField();
			txFechaNacimiento.setColumns(10);
		}
		return txFechaNacimiento;
	}
	private JLabel getLbEmpleadoDeportivo() {
		if (lbEmpleadoDeportivo == null) {
			lbEmpleadoDeportivo = new JLabel("Empleado deportivo");
		}
		return lbEmpleadoDeportivo;
	}
	private JCheckBox getCbEmpleadoDeportivo() {
		if (cbEmpleadoDeportivo == null) {
			cbEmpleadoDeportivo = new JCheckBox("");
		}
		return cbEmpleadoDeportivo;
	}
	private JButton getBtContinuar() {
		if (btContinuar == null) {
			btContinuar = new JButton("Continuar");
		}
		return btContinuar;
	}
}
