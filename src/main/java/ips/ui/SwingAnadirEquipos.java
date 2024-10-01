package ips.ui;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import ips.service.IPSPL3EQ2;
import net.miginfocom.swing.MigLayout;
import javax.swing.JLabel;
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
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.AbstractListModel;

public class SwingAnadirEquipos extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblIDEquipo;
	private JTextField txtIDEquipo;
	private JLabel lblNombreEquipo;
	private JTextField txApellidos;
	private JLabel lblEsProfesional;
	private JLabel lblTipoDeEquipo;
	private JLabel lblDatosEquipo;
	private JLabel lblPrimerEntrenador;
	private JPanel panel1;
	private JPanel panel2;
	private JLabel lbDatosProfesionales_1;
	private JComboBox<String> cbPosicion;
	private JLabel lbPosicion;
	private JLabel lbSalario;
	private JTextField txSalario;
	private JButton btAtras1;
	private CardLayout layout;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private JPanel panelBotonesSINO;
	private JRadioButton rbEsProfesionalSi;
	private JRadioButton rbEsProfesionalNo;
	private JComboBox<String> cbCategoria;
	private String[] equiposProfesionales = new String[2];
	private String[] equiposFormacion = new String[6];
	private JLabel lblSegundoEntrenador;
	private JComboBox<String> cbPrimerEntrenador;
	private JComboBox<String> cbSegundoEntrenador;
	IPSPL3EQ2 serviceManager;
	private JScrollPane scrollPaneListaEntrenadores;
	private JList<String> listEntrenadores;
	/**
	 * Create the frame.
	 * 
	 * @param serviceManager
	 */
	public SwingAnadirEquipos(IPSPL3EQ2 serviceManager) {
		this.serviceManager = serviceManager;
		crearCategorias();
		setBounds(100, 100, 725, 331);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		this.setModal(true);
 
		this.layout = new CardLayout(0, 0);
		contentPane.setLayout(layout);
		contentPane.add(getPanel1(), "Panel1");
		contentPane.add(getPanel2(), "Panel2");
		
		cargarEntrenadores();
	}

	private void crearCategorias() {

		equiposProfesionales[0] = "Primer equipo";
		equiposProfesionales[1] = "Equipo Filial";
		
		equiposFormacion[0] = "Juvenil";
		equiposFormacion[1] = "Cadete";
		equiposFormacion[2] = "Infantil";
		equiposFormacion[3] = "Alevín";
		equiposFormacion[4] = "Benjamín";
		equiposFormacion[5] = "Pre-Benjamin";
	}
	
	private void cargarEntrenadores() {
		getListEntrenadores().setModel(new AbstractListModel<String>() {
			private static final long serialVersionUID = 1L;
			String[] values = serviceManager.getEntrenadores();
			public int getSize() {
				return values.length;
			}
			public String getElementAt(int index) {
				return values[index];
			}
		});
	}

	private JLabel getLblIDEquipo() {
		if (lblIDEquipo == null) {
			lblIDEquipo = new JLabel("ID Equipo:");
		}
		return lblIDEquipo;
	}

	private JTextField getTxtIDEquipo() {
		if (txtIDEquipo == null) {
			txtIDEquipo = new JTextField();
			txtIDEquipo.setColumns(10);
		}
		return txtIDEquipo;
	}

	private JLabel getLblNombreEquipo() {
		if (lblNombreEquipo == null) {
			lblNombreEquipo = new JLabel("Nombre Equipo:");
		}
		return lblNombreEquipo;
	}

	private JTextField getTxApellidos() {
		if (txApellidos == null) {
			txApellidos = new JTextField();
			txApellidos.setColumns(10);
		}
		return txApellidos;
	}

	private JLabel getLblEsProfesional() {
		if (lblEsProfesional == null) {
			lblEsProfesional = new JLabel("Es profesional:");
		}
		return lblEsProfesional;
	}

	private JLabel getLblTipoDeEquipo() {
		if (lblTipoDeEquipo == null) {
			lblTipoDeEquipo = new JLabel("Categoria:");
		}
		return lblTipoDeEquipo;
	}

	private JLabel getLblDatosEquipo() {
		if (lblDatosEquipo == null) {
			lblDatosEquipo = new JLabel("Datos del Equipo");
			lblDatosEquipo.setFont(new Font("Arial Black", Font.BOLD, 12));
		}
		return lblDatosEquipo;
	}

	private JLabel getLblPrimerEntrenador() {
		if (lblPrimerEntrenador == null) {
			lblPrimerEntrenador = new JLabel("Primer Entrenador:");
		}
		return lblPrimerEntrenador;
	}

	private JPanel getPanel1() {
		if (panel1 == null) {
			panel1 = new JPanel();
			panel1.setLayout(
					new MigLayout("", "[80,grow][80,grow][100,grow][grow]", "[][][grow][grow][][][][][][][][][][][][][][][][][][][][][]"));
			panel1.add(getLblDatosEquipo(), "cell 1 1,alignx center");
			panel1.add(getLblIDEquipo(), "cell 0 3,alignx trailing");
			panel1.add(getTxtIDEquipo(), "cell 1 3,growx");
			panel1.add(getScrollPaneListaEntrenadores(), "cell 2 3 1 6,grow");
			panel1.add(getLblNombreEquipo(), "cell 0 4,alignx trailing");
			panel1.add(getTxApellidos(), "cell 1 4,growx");
			panel1.add(getLblEsProfesional(), "cell 0 5,alignx trailing");
			panel1.add(getPanelBotonesSINO(), "flowx,cell 1 5,alignx left");
			panel1.add(getLblTipoDeEquipo(), "cell 0 6,alignx trailing");
			panel1.add(getCbCategoria(), "cell 1 6,growx");
			panel1.add(getLblPrimerEntrenador(), "cell 0 7,alignx trailing");
			panel1.add(getCbPrimerEntrenador(), "cell 1 7,growx");
			panel1.add(getLblSegundoEntrenador(), "cell 0 8,alignx trailing");
			panel1.add(getCbSegundoEntrenador(), "cell 1 8,growx");
		}
		return panel1;
	}

	private JPanel getPanel2() {
		if (panel2 == null) {
			panel2 = new JPanel();
			panel2.setLayout(
					new MigLayout("", "[][][][][][][grow][][][][][][][grow]", "[][][][][][][][][][][][][][][]"));
			panel2.add(getLbDatosProfesionales_1(), "cell 6 1,alignx center");
			panel2.add(getLbPosicion(), "cell 5 3,alignx trailing");
			panel2.add(getCbPosicion(), "cell 6 3,growx");
			panel2.add(getLbSalario(), "cell 5 4,alignx trailing");
			panel2.add(getTxSalario(), "cell 6 4,growx");
			panel2.add(getBtAtras1(), "cell 0 14,aligny bottom");
		}
		return panel2;
	}

	private JLabel getLbDatosProfesionales_1() {
		if (lbDatosProfesionales_1 == null) {
			lbDatosProfesionales_1 = new JLabel("Datos Profesionales");
			lbDatosProfesionales_1.setFont(new Font("Arial Black", Font.BOLD, 10));
		}
		return lbDatosProfesionales_1;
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
//	 * Comprueba que todos los campos de la seccion de datos personales están
//	 * rellenados, comprueba la que fecha es correcta y comprueba que esta
//	 * selecciondo si es deportivo o no.
//	 * 
//	 * @return true si lo cumple todo o false en caso contrario
//	 */
//	private boolean comprobarCampos() {
//		if (getRbSiEsDeportivo().isSelected() || getRbNoEsDeportivo().isSelected()) {
//			if (!(vacioOBlanco(getTxtIDEquipo().getText()) && vacioOBlanco(getTxApellidos().getText())
//					&& vacioOBlanco(getTxDni().getText()) && vacioOBlanco(getTxTlf().getText())
//					&& vacioOBlanco(getTxFechaNacimiento().getText()))) {
//				if (fechaCorrecta()) {
//					if(getRbNoEsDeportivo().isSelected() && !esMayorDeEdad()) {
//						JOptionPane.showMessageDialog(getPanel1(), "ERROR\nUn empleado no deportivo debe ser mayor de edad");
//						return false;
//					}
//					else {
//						return true;
//					}
//				} else {
//					JOptionPane.showMessageDialog(getPanel1(), "ERROR\nCompruebe el formato de fecha y que el año no supere al actual");
//					return false;
//				}
//			}
//		}
//		JOptionPane.showMessageDialog(getPanel1(), "ERROR\nRellene todos los datos correctamente");
//		return false;
//	}
	
	/**
	 * Retorna true si esta vacio o blanco el string pasado como parámetro
	 * 
	 * @param value String a comprobar
	 * @return true si lo cumple
	 */
	private boolean vacioOBlanco(String value) {
		return value.isBlank() || value.isEmpty();
	}
	
	private JPanel getPanelBotonesSINO() {
		if (panelBotonesSINO == null) {
			panelBotonesSINO = new JPanel();
			panelBotonesSINO.add(getRbEsProfesionalSi());
			panelBotonesSINO.add(getRbEsProfesionalNo());
		}
		return panelBotonesSINO;
	}
	private JRadioButton getRbEsProfesionalSi() {
		if (rbEsProfesionalSi == null) {
			rbEsProfesionalSi = new JRadioButton("Si");
			rbEsProfesionalSi.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					getCbCategoria().setModel(new DefaultComboBoxModel<String>(equiposProfesionales));
				}
			});
			buttonGroup.add(rbEsProfesionalSi);
			rbEsProfesionalSi.setSelected(true);
		}
		return rbEsProfesionalSi;
	}
	private JRadioButton getRbEsProfesionalNo() {
		if (rbEsProfesionalNo == null) {
			rbEsProfesionalNo = new JRadioButton("No");
			rbEsProfesionalNo.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					getCbCategoria().setModel(new DefaultComboBoxModel<String>(equiposFormacion));
				}
			});
			buttonGroup.add(rbEsProfesionalNo);
		}
		return rbEsProfesionalNo;
	}
	private JComboBox<String> getCbCategoria() {
		if (cbCategoria == null) {
			cbCategoria = new JComboBox<String>();
			cbCategoria.setModel(new DefaultComboBoxModel<String>(equiposProfesionales));
		}
		return cbCategoria;
	}
	private JLabel getLblSegundoEntrenador() {
		if (lblSegundoEntrenador == null) {
			lblSegundoEntrenador = new JLabel("Segundo Entrenador:");
		}
		return lblSegundoEntrenador;
	}
	private JComboBox<String> getCbPrimerEntrenador() {
		if (cbPrimerEntrenador == null) {
			cbPrimerEntrenador = new JComboBox<String>();
		}
		return cbPrimerEntrenador;
	}
	private JComboBox<String> getCbSegundoEntrenador() {
		if (cbSegundoEntrenador == null) {
			cbSegundoEntrenador = new JComboBox<String>();
		}
		return cbSegundoEntrenador;
	}
	private JScrollPane getScrollPaneListaEntrenadores() {
		if (scrollPaneListaEntrenadores == null) {
			scrollPaneListaEntrenadores = new JScrollPane();
			scrollPaneListaEntrenadores.setViewportView(getListEntrenadores());
		}
		return scrollPaneListaEntrenadores;
	}
	private JList<String> getListEntrenadores() {
		if (listEntrenadores == null) {
			listEntrenadores = new JList<String> ();
			
		}
		return listEntrenadores;
	}
}
