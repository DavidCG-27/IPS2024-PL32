
package ips.ui;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import ips.service.EmpleadosService;
import ips.util.Util;
import net.miginfocom.swing.MigLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JDialog;
import javax.swing.JButton;
import java.awt.CardLayout;
import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;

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
	private JButton btContinuar;
	private JPanel panel1;
	private JPanel panel2;
	private JLabel lbDatosProfesionales2;
	private JComboBox<String> cbPosicion;
	private JLabel lbPosicion;
	private JLabel lbSalario;
	private JTextField txSalario;
	private JButton btAniadir;
	private JButton btAtras1;
	private CardLayout layout;
	private JRadioButton rbSiEsDeportivo;
	private JRadioButton rbNoEsDeportivo;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private EmpleadosService serviceManager;

	/**
	 * Create the frame.
	 * 
	 * @param serviceManager
	 */
	public SwingAniadirEmpleados(EmpleadosService serviceManager) {
		this.serviceManager = serviceManager;
		setBounds(100, 100, 725, 331);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		this.setModal(true);

		this.layout = new CardLayout(0, 0);
		contentPane.setLayout(layout);
		contentPane.add(getPanel1(), "Panel1");
		contentPane.add(getPanel2(), "Panel2");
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
			txFechaNacimiento.setToolTipText("dd/MM/yyyy");
			txFechaNacimiento.setColumns(10);
		}
		return txFechaNacimiento;
	}

	private JLabel getLbEmpleadoDeportivo() {
		if (lbEmpleadoDeportivo == null) {
			lbEmpleadoDeportivo = new JLabel("Es empleado deportivo");
		}
		return lbEmpleadoDeportivo;
	}

	private JButton getBtContinuar() {
		if (btContinuar == null) {
			btContinuar = new JButton("Continuar");
			btContinuar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					continuar();
				}

				
			});
		}
		return btContinuar;
	}
	
	private void continuar() {
		if (comprobarCampos()) {
			if(serviceManager.compruebaDni(getTxDni().getText())) {
				activarPuestosTrabajo(getRbSiEsDeportivo().isSelected());
				layout.show(contentPane, "Panel2");
			}
			else
				JOptionPane.showMessageDialog(contentPane, "El DNI ya esta asociado a otro empleado", "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	/**
	 * Después de que el usuario haya rellenado el primer formulario, añade al combo box de puestos de trabajo los puestos disponibles, dependiendo de si el usuario haya selecciona la opcion deportivo o no.
	 */
	private void activarPuestosTrabajo(boolean esDeportivo) {
		getCbPosicion().removeAllItems();
		getCbPosicion().setModel(new DefaultComboBoxModel<>(serviceManager.getPuestosTrabajo(esDeportivo)));		
	}

	private JPanel getPanel1() {
		if (panel1 == null) {
			panel1 = new JPanel();
			panel1.setLayout(
					new MigLayout("", "[grow][][][grow]", "[][][grow][][][][][][][][][][][][][][][][][][][][][]"));
			panel1.add(getLbDatosPersonales(), "cell 1 1,alignx center");
			panel1.add(getLbNombre(), "cell 0 3,alignx trailing");
			panel1.add(getTxNombre(), "cell 1 3");
			panel1.add(getLbApellidos(), "cell 0 4,alignx trailing");
			panel1.add(getTxApellidos(), "cell 1 4");
			panel1.add(getLbDni(), "cell 0 5,alignx trailing");
			panel1.add(getTxDni(), "cell 1 5");
			panel1.add(getLbTlf(), "cell 0 6,alignx trailing");
			panel1.add(getTxTlf(), "cell 1 6");
			panel1.add(getLbFecha(), "cell 0 7,alignx trailing");
			panel1.add(getTxFechaNacimiento(), "cell 1 7,alignx left");
			panel1.add(getLbDatosProfesionales(), "cell 1 9,alignx center");
			panel1.add(getLbEmpleadoDeportivo(), "cell 0 11,alignx right");
			panel1.add(getRbSiEsDeportivo(), "flowx,cell 1 11");
			panel1.add(getBtContinuar(), "cell 3 22,alignx right");
			panel1.add(getRbNoEsDeportivo(), "cell 1 11");
		}
		return panel1;
	}

	private JPanel getPanel2() {
		if (panel2 == null) {
			panel2 = new JPanel();
			panel2.setLayout(
					new MigLayout("", "[][][][][][][grow][][][][][][][grow]", "[][][][][][][][][][][][][][][]"));
			panel2.add(getLbDatosProfesionales2(), "cell 6 1,alignx center");
			panel2.add(getLbPosicion(), "cell 5 3,alignx trailing");
			panel2.add(getCbPosicion(), "cell 6 3,growx");
			panel2.add(getLbSalario(), "cell 5 4,alignx trailing");
			panel2.add(getTxSalario(), "cell 6 4,growx");
			panel2.add(getBtAtras1(), "cell 0 14,aligny bottom");
			panel2.add(getBtAniadir(), "cell 13 14,alignx right");
		}
		return panel2;
	}

	private JLabel getLbDatosProfesionales2() {
		if (lbDatosProfesionales2 == null) {
			lbDatosProfesionales2 = new JLabel("Datos Profesionales");
			lbDatosProfesionales2.setFont(new Font("Arial Black", Font.BOLD, 10));
		}
		return lbDatosProfesionales2;
	}

	private JComboBox<String> getCbPosicion() {
		if (cbPosicion == null) {
			cbPosicion = new JComboBox<String>();
		}
		return cbPosicion;
	}

	private JLabel getLbPosicion() {
		if (lbPosicion == null) {
			lbPosicion = new JLabel("Posicion");
		}
		return lbPosicion;
	}

	private JLabel getLbSalario() {
		if (lbSalario == null) {
			lbSalario = new JLabel("Salario bruto anual (€)");
		}
		return lbSalario;
	}

	private JTextField getTxSalario() {
		if (txSalario == null) {
			txSalario = new JTextField();
			txSalario.setColumns(10);
		}
		return txSalario;
	}

	private JButton getBtAniadir() {
		if (btAniadir == null) {
			btAniadir = new JButton("Añadir");
			btAniadir.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					if(salarioCorrecto()) {
						if(serviceManager.crearYAniadirEmpleado(getTxDni().getText(), getTxNombre().getText(), getTxApellidos().getText(), getTxTlf().getText(), getTxFechaNacimiento().getText(), (String)getCbPosicion().getSelectedItem(), Integer.parseInt(getTxSalario().getText()), getRbSiEsDeportivo().isSelected())) {
							JOptionPane.showMessageDialog(contentPane, "AÑADIDO CON EXITO");
							dispose();
						}
						else {
							JOptionPane.showMessageDialog(contentPane, "ERROR\n");
						}
					}
					else {
						JOptionPane.showMessageDialog(contentPane, "ERROR\nSalario incorrecto. Introduzca un número en formato correcto (si contiene decimales, usar el punto)");
					}
				}
			});
		}
		return btAniadir;
	}
	
	/**
	 * Comprueba que el salario es correcto (es un numero)
	 * @return
	 */
	private boolean salarioCorrecto() {
		try {
			Double.parseDouble(getTxSalario().getText());
			return true;
		} catch(NumberFormatException e) {
			return false;
		}
	}

	private JButton getBtAtras1() {
		if (btAtras1 == null) {
			btAtras1 = new JButton("Atrás");
			btAtras1.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					layout.show(contentPane, "Panel1");
				}
			});
		}
		return btAtras1;
	}

	/**
	 * Comprueba que todos los campos de la seccion de datos personales están
	 * rellenados, comprueba la que fecha es correcta y comprueba que esta
	 * selecciondo si es deportivo o no.
	 * 
	 * @return true si lo cumple todo o false en caso contrario
	 */
	private boolean comprobarCampos() {
		if (getRbSiEsDeportivo().isSelected() || getRbNoEsDeportivo().isSelected()) {
			if (!camposBlancos()) {
				if(!telefonoEsNumero()) {
					JOptionPane.showMessageDialog(contentPane, "Error\nEl teléfono debe ser un número", "Error",
							JOptionPane.ERROR_MESSAGE);
					return false;
				}
				if(Util.vacioOBlanco(getTxDni().getText())) {
					if(Util.compruebaFechaYDni(getTxFechaNacimiento().getText())) {
						JOptionPane.showMessageDialog(getPanel1(), "ERROR\nUn empleado mayor de 14 años ha de tener DNI asignado", "ERROR", JOptionPane.ERROR_MESSAGE);
						return false;
					}
				}
				if (Util.fechaCorrecta(getTxFechaNacimiento().getText())) {
					if(getRbNoEsDeportivo().isSelected() && !Util.esMayorDeEdad(Util.deStringAFecha(getTxFechaNacimiento().getText()))) {
						JOptionPane.showMessageDialog(getPanel1(), "ERROR\nUn empleado no deportivo debe ser mayor de edad", "ERROR", JOptionPane.ERROR_MESSAGE);
						return false;
					}
					else {
						return true;
					}
				} else {
					JOptionPane.showMessageDialog(getPanel1(), "ERROR\nCompruebe el formato de fecha y que el año no supere al actual");
					return false;
				}
			}
		}
		JOptionPane.showMessageDialog(getPanel1(), "ERROR\nRellene todos los datos correctamente");
		return false;
	}

	private boolean telefonoEsNumero() {
		try {
			Integer.parseInt(getTxTlf().getText());
			return true;
		} catch (NumberFormatException e) {
			return false;
		}
	}

	private boolean camposBlancos() {
		return (Util.vacioOBlanco(getTxNombre().getText()) && Util.vacioOBlanco(getTxApellidos().getText())
				&& Util.vacioOBlanco(getTxTlf().getText())
				&& Util.vacioOBlanco(getTxFechaNacimiento().getText()));
	}
	


	private JRadioButton getRbSiEsDeportivo() {
		if (rbSiEsDeportivo == null) {
			rbSiEsDeportivo = new JRadioButton("Si");
			buttonGroup.add(rbSiEsDeportivo);
		}
		return rbSiEsDeportivo;
	}

	private JRadioButton getRbNoEsDeportivo() {
		if (rbNoEsDeportivo == null) {
			rbNoEsDeportivo = new JRadioButton("No");
			buttonGroup.add(rbNoEsDeportivo);
		}
		return rbNoEsDeportivo;
	}
}
