

package ips.ui;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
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
import javax.swing.DefaultListModel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;

public class SwingAnadirEquipos extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblIDEquipo;
	private JTextField txtIDEquipo;
	private JLabel lblNombreEquipo;
	private JTextField txtNombreEquipo;
	private JLabel lblEsProfesional;
	private JLabel lblTipoDeEquipo;
	private JLabel lblDatosEquipo;
	private JLabel lblPrimerEntrenador;
	private JPanel panelDatosEquipo;
	private JPanel panelJugadoresEquipo;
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
	IPSPL3EQ2 serviceManager;
	private JScrollPane scrollPaneListaEntrenadores;
	private JList<String> listEntrenadores;
	private JPanel panelTecnicosEquipo;
	private JButton btnAñadirJugador;
	private JButton btnContinuarDatos;
	private JButton btnContinuar;
	private JScrollPane scrollPaneJugadoresAElegir;
	private JScrollPane scrollPaneJugadoresElegidos;
	private JList listJugadoresAElegir;
	private JList listJugadoresElegidos;
	private JTextField txtPrimerEntrenador;
	private JTextField txtSegundoEntrenador;
	private JButton btnAñadirPrimerEntrenador;
	private JButton btnAñadirSegundoEntrenador;
	private DefaultListModel<String> modeloEntrenadores;
	private String IDEquipo;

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
		contentPane.add(getPanelDatosEquipo(), "panelDatosEquipo");
		contentPane.add(getPanelJugadoresEquipo(), "panelJugadoresEquipo");
		contentPane.add(getPanelTecnicosEquipo(), "panelTecnicosEquipo");

		IDEquipo= serviceManager.generarIDEquipo();
		getTxtIDEquipo().setText(IDEquipo);
	}

	/**
	 * Genera las categorias a elegir en el combobox de categoria
	 */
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

	/**
	 * Genera los strings de los entrenadores para ser escogidos en la tabla como
	 * opcion a primer o segundo entrenador
	 */
	private void cargarEntrenadores() {
		String[] values = serviceManager.getEntrenadores();
		if (values != null) {
			for (String entrenador : values) {
				modeloEntrenadores.addElement(entrenador);
			}
		} else {
			JOptionPane.showMessageDialog(contentPane, "No hay entrenadores disponibles", "Error",
					JOptionPane.ERROR_MESSAGE);
		}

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
			txtIDEquipo.setEditable(false);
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

	private JTextField getTxtNombreEquipo() {
		if (txtNombreEquipo == null) {
			txtNombreEquipo = new JTextField();
			txtNombreEquipo.setColumns(10);
		}
		return txtNombreEquipo;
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

	private JPanel getPanelDatosEquipo() {
		if (panelDatosEquipo == null) {
			panelDatosEquipo = new JPanel();
			panelDatosEquipo.setLayout(new MigLayout("", "[80,grow][130,grow][100,grow][grow]", "[][][grow][grow][][][][][][][][][][][][][][][][][][][][][]"));
			panelDatosEquipo.add(getLblDatosEquipo(), "cell 1 1,alignx center");
			panelDatosEquipo.add(getLblIDEquipo(), "cell 0 3,alignx trailing");
			panelDatosEquipo.add(getTxtIDEquipo(), "cell 1 3,growx");
			panelDatosEquipo.add(getScrollPaneListaEntrenadores(), "cell 2 3 1 6,grow");
			panelDatosEquipo.add(getLblNombreEquipo(), "cell 0 4,alignx trailing");
			panelDatosEquipo.add(getTxtNombreEquipo(), "cell 1 4,growx");
			panelDatosEquipo.add(getLblEsProfesional(), "cell 0 5,alignx trailing");
			panelDatosEquipo.add(getPanelBotonesSINO(), "flowx,cell 1 5,alignx left");
			panelDatosEquipo.add(getLblTipoDeEquipo(), "cell 0 6,alignx trailing");
			panelDatosEquipo.add(getCbCategoria(), "cell 1 6,growx");
			panelDatosEquipo.add(getLblPrimerEntrenador(), "cell 0 7,alignx trailing");
			panelDatosEquipo.add(getTxtPrimerEntrenador(), "cell 1 7,growx");
			panelDatosEquipo.add(getLblSegundoEntrenador(), "cell 0 8,alignx trailing");
			panelDatosEquipo.add(getTxtSegundoEntrenador(), "cell 1 8,growx");
			panelDatosEquipo.add(getBtnAñadirPrimerEntrenador(), "flowx,cell 2 9,grow");
			panelDatosEquipo.add(getBtnAñadirSegundoEntrenador(), "cell 2 9,grow");
			panelDatosEquipo.add(getBtnContinuarDatos(), "cell 2 15,grow");
		}
		return panelDatosEquipo;
	}

	private JPanel getPanelJugadoresEquipo() {
		if (panelJugadoresEquipo == null) {
			panelJugadoresEquipo = new JPanel();
			panelJugadoresEquipo
					.setLayout(new MigLayout("", "[][grow][][][][100px][100px][grow][grow][][][][grow][grow]",
							"[][grow][grow][][][][][][][][][][][][]"));
			panelJugadoresEquipo.add(getScrollPaneJugadoresAElegir(), "cell 1 2 3 1,grow");
			panelJugadoresEquipo.add(getScrollPane_1(), "cell 8 2 3 1,grow");
			panelJugadoresEquipo.add(getBtnAñadirJugador(), "flowx,cell 5 3,grow");
			panelJugadoresEquipo.add(getBtnContinuar(), "cell 6 3,growx,aligny center");
			panelJugadoresEquipo.add(getBtAtras1(), "cell 0 14,aligny bottom");
		}
		return panelJugadoresEquipo;
	}

	private JButton getBtAtras1() {
		if (btAtras1 == null) {
			btAtras1 = new JButton("Atrás");
			btAtras1.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					layout.show(contentPane, "panelDatosEquipo");
				}
			});
		}
		return btAtras1;
	}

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

	private JScrollPane getScrollPaneListaEntrenadores() {
		if (scrollPaneListaEntrenadores == null) {
			scrollPaneListaEntrenadores = new JScrollPane();
			scrollPaneListaEntrenadores.setViewportView(getListEntrenadores());
		}
		return scrollPaneListaEntrenadores;
	}

	private JList<String> getListEntrenadores() {
		if (listEntrenadores == null) {
			modeloEntrenadores = new DefaultListModel<String>();
			listEntrenadores = new JList<String>(modeloEntrenadores);
			cargarEntrenadores();
		}
		return listEntrenadores;
	}

	private JPanel getPanelTecnicosEquipo() {
		if (panelTecnicosEquipo == null) {
			panelTecnicosEquipo = new JPanel();
		}
		return panelTecnicosEquipo;
	}

	private JButton getBtnAñadirJugador() {
		if (btnAñadirJugador == null) {
			btnAñadirJugador = new JButton("Añadir Jugador");
		}
		return btnAñadirJugador;
	}

	private JButton getBtnContinuarDatos() {
		if (btnContinuarDatos == null) {
			btnContinuarDatos = new JButton("Continuar");
			btnContinuarDatos.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					if (comprobarDatosEquipo()) {
						layout.show(contentPane, "panelJugadoresEquipo");
						generarJugadoresParaCategoria();
					}
				}
			});
		}
		return btnContinuarDatos;
	}

	/**
	 * Rellena la lista de jugadores con los posibles para la categoría elegida.
	 */
	protected void generarJugadoresParaCategoria() {
		// pendiente

	}

	/**
	 * Comprueba que ha introducido bien los datos el usuario
	 * 
	 * @return
	 */
	protected boolean comprobarDatosEquipo() {
		if (!vacioOBlanco(getTxtNombreEquipo().getText())) {
			if (!vacioOBlanco(getTxtPrimerEntrenador().getText())) {
				if (!vacioOBlanco(getTxtSegundoEntrenador().getText())) {
					if (!getTxtPrimerEntrenador().getText().equals(getTxtSegundoEntrenador().getText())) {
						return true;
					} else {
						JOptionPane.showMessageDialog(contentPane,
								"El mismo entrenador no puede ejercer de primero y segundo entrenador", "Error",
								JOptionPane.ERROR_MESSAGE);
						return false;
					}
				} else {
					JOptionPane.showMessageDialog(contentPane, "El Equipo debe tener Segundo entrenador", "Error",
							JOptionPane.ERROR_MESSAGE);
					return false;

				}
			} else {
				JOptionPane.showMessageDialog(contentPane, "El Equipo debe tener primer entrenador", "Error",
						JOptionPane.ERROR_MESSAGE);
				return false;
			}
		} else {
			JOptionPane.showMessageDialog(contentPane, "El Equipo debe tener un nombre", "Error",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}

	}

	private JButton getBtnContinuar() {
		if (btnContinuar == null) {
			btnContinuar = new JButton("Continuar");
			btnContinuar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					if (condicionJugadores()) {
						layout.show(contentPane, "panelTecnicosEquipo");
					}
				}
			});
		}
		return btnContinuar;
	}

	protected boolean condicionJugadores() {
		if (getListEntrenadores().getModel().getSize() < 7) {
			JOptionPane.showMessageDialog(contentPane, "No cuentas con los suficientes jugadores para formar el equipo",
					"Error", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		return true;
	}

	private JScrollPane getScrollPaneJugadoresAElegir() {
		if (scrollPaneJugadoresAElegir == null) {
			scrollPaneJugadoresAElegir = new JScrollPane();
			scrollPaneJugadoresAElegir.setViewportView(getListJugadoresAElegir());
		}
		return scrollPaneJugadoresAElegir;
	}

	private JScrollPane getScrollPane_1() {
		if (scrollPaneJugadoresElegidos == null) {
			scrollPaneJugadoresElegidos = new JScrollPane();
			scrollPaneJugadoresElegidos.setViewportView(getListJugadoresElegidos());
		}
		return scrollPaneJugadoresElegidos;
	}

	private JList getListJugadoresAElegir() {
		if (listJugadoresAElegir == null) {
			listJugadoresAElegir = new JList();
		}
		return listJugadoresAElegir;
	}

	private JList getListJugadoresElegidos() {
		if (listJugadoresElegidos == null) {
			listJugadoresElegidos = new JList();
		}
		return listJugadoresElegidos;
	}

	private JTextField getTxtPrimerEntrenador() {
		if (txtPrimerEntrenador == null) {
			txtPrimerEntrenador = new JTextField();
			txtPrimerEntrenador.setEditable(false);
			txtPrimerEntrenador.setColumns(10);
		}
		return txtPrimerEntrenador;
	}

	private JTextField getTxtSegundoEntrenador() {
		if (txtSegundoEntrenador == null) {
			txtSegundoEntrenador = new JTextField();
			txtSegundoEntrenador.setEditable(false);
			txtSegundoEntrenador.setColumns(10);
		}
		return txtSegundoEntrenador;
	}

	private JButton getBtnAñadirPrimerEntrenador() {
		if (btnAñadirPrimerEntrenador == null) {
			btnAñadirPrimerEntrenador = new JButton("Añadir 1er Entrenador");
			btnAñadirPrimerEntrenador.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					getTxtPrimerEntrenador().setText(getListEntrenadores().getSelectedValue());
				}
			});
		}
		return btnAñadirPrimerEntrenador;
	}

	private JButton getBtnAñadirSegundoEntrenador() {
		if (btnAñadirSegundoEntrenador == null) {
			btnAñadirSegundoEntrenador = new JButton("Añadir 2do Entrenador");
			btnAñadirSegundoEntrenador.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					getTxtSegundoEntrenador().setText(getListEntrenadores().getSelectedValue());
				}
			});
		}
		return btnAñadirSegundoEntrenador;
	}
}
