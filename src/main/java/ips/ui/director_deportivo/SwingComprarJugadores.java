
package ips.ui.director_deportivo;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import ips.service.CredencialesService;
import ips.service.EmpleadosService;
import ips.service.FacturaService;
import ips.ui.sesion.SwingVentanaAministrador;
import net.miginfocom.swing.MigLayout;

public class SwingComprarJugadores extends JDialog {

	/**
	 * 
	 */
	private EmpleadosService service;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private CardLayout layout;
	private JPanel panelPrincipal;
	private JPanel panelJugadoresVenta;
	private JScrollPane panelTablaJugadoresVenta;
	private JTable tableJugadoresVenta;
	private JLabel lblEquipoElegido;
	private JTextField txtEquipoElegido;
	private JLabel lblJugadoresALaVentaDisponibles;
	private JPanel panelEquiposDisponibles;
	private JScrollPane panelEquipos;
	private JTable tableJugadores;
	private JLabel lblEquiposDisponibles;
	private JLabel lblJugadorElegido;
	private JTextField txtJugadorElegido;
	private JPanel panelDatosVenta;
	private JLabel lblDatos;
	private JPanel panelDatos;
	private JPanel panelBotones;
	private JButton btnAtras;
	private JLabel lblPrecio;
	private JSpinner spinner;
	private JButton btnVenta;
	private JTextField txtPrecioFinal;

	/**
	 * Create the frame.
	 * 
	 * @param entradasService
	 * 
	 * @param serviceManager
	 */
	public SwingComprarJugadores(CredencialesService service, EmpleadosService serviceManager) {
		this.service = serviceManager;
		setBounds(100, 100, 1400, 400);
		setMinimumSize(new Dimension(1400, 390));
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Menu "+service.getUsuarioActual().getUsername()+" : Comprar Jugadores");
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		this.setModal(true);

		this.layout = new CardLayout(0, 0);
		contentPane.setLayout(layout);
		contentPane.add(getPanelPrincipal(), "panelPrincipal");
		this.rellenaJugadoresALaVenta();

		getPanelJugadoresVenta().setPreferredSize(new Dimension(400, 0));
		getPanelDatos().setPreferredSize(new Dimension(400, 0));
        getTxtPrecioFinal().setText(getSpinner().getValue() + " €");

	}

	/////////////////////////////////////////////////////////////////////////////
	
	private void rellenaJugadoresALaVenta() {
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "NIF", "Nombre", "Apellido", "Fecha Nacimiento", "Telefono", "Sueldo Actual", "Precio", "Equipo Actual" };
		for (String col : columnas) {
			model.addColumn(col);
		}
		List<String[]> jugadores = service.getJugadoresALaVenta();
		for (String[] jugador : jugadores) {
			model.addRow(jugador);
		}

		getTableJugadoresVenta().setModel(model);

		DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
		centerRenderer.setHorizontalAlignment(JLabel.CENTER);
		getTableJugadoresVenta().getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
		getTableJugadoresVenta().getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
		getTableJugadoresVenta().getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
		getTableJugadoresVenta().getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
		getTableJugadoresVenta().getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
		getTableJugadoresVenta().getColumnModel().getColumn(5).setCellRenderer(centerRenderer);
		getTableJugadoresVenta().getColumnModel().getColumn(6).setCellRenderer(centerRenderer);
		getTableJugadoresVenta().getColumnModel().getColumn(7).setCellRenderer(centerRenderer);

	}

	private void rellenarEquipos() {
		getTxtJugadorElegido().setText("Ningun Jugador seleccionado");

		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "ID", "Nombre", "Categoria"};
		for (String col : columnas) {
			model.addColumn(col);
		}

		int selectedRow = tableJugadoresVenta.getSelectedRow();
		String id_equipo = (String) tableJugadoresVenta.getValueAt(selectedRow, 0);

		List<String[]> jugadores = service.getJugadoresParaEquipo(id_equipo);
		for (String[] jugador : jugadores) {
			model.addRow(jugador);
		}

		getTableJugadores().setModel(model);

		DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
		centerRenderer.setHorizontalAlignment(JLabel.CENTER);
		getTableJugadores().getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
		getTableJugadores().getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
		getTableJugadores().getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
		getTableJugadores().getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
		getTableJugadores().getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
		getTableJugadores().getColumnModel().getColumn(5).setCellRenderer(centerRenderer);
	}

	//////////////////////////////////////////////////////////////////////////////

	private JPanel getPanelPrincipal() {
		if (panelPrincipal == null) {
			panelPrincipal = new JPanel();
			panelPrincipal.setBackground(Color.WHITE);
			panelPrincipal.setLayout(new BorderLayout(0, 0));
			panelPrincipal.add(getPanelJugadoresVenta(), BorderLayout.WEST);
			panelPrincipal.add(getPanelEquiposDisponibles(), BorderLayout.CENTER);
			panelPrincipal.add(getPanelDatosVenta(), BorderLayout.EAST);
			panelPrincipal.add(getPanelBotones(), BorderLayout.SOUTH);
		}
		return panelPrincipal;
	}

	private JPanel getPanelJugadoresVenta() {
		if (panelJugadoresVenta == null) {
			panelJugadoresVenta = new JPanel();
			panelJugadoresVenta.setBackground(Color.WHITE);
			panelJugadoresVenta.setLayout(new BorderLayout(0, 0));
			panelJugadoresVenta.add(getPanelTabla_1());
			panelJugadoresVenta.add(getLblEquiposDisponibles_1(), BorderLayout.NORTH);
		}
		return panelJugadoresVenta;
	}

	private JScrollPane getPanelTabla_1() {
		if (panelTablaJugadoresVenta == null) {
			panelTablaJugadoresVenta = new JScrollPane();
			panelTablaJugadoresVenta.setBackground(Color.WHITE);
			panelTablaJugadoresVenta.setPreferredSize(new Dimension(600, 100));
			panelTablaJugadoresVenta.setBorder(new LineBorder(new Color(0, 0, 0)));
			panelTablaJugadoresVenta.setViewportView(getTableJugadoresVenta());
		}
		return panelTablaJugadoresVenta;
	}

	private JLabel getLblEquipoElegido() {
		if (lblEquipoElegido == null) {
			lblEquipoElegido = new JLabel("Equipo elegido:     ");
			lblEquipoElegido.setLabelFor(getTxtEquipoElegido());
		}
		return lblEquipoElegido;
	}

	private JTextField getTxtEquipoElegido() {
		if (txtEquipoElegido == null) {
			txtEquipoElegido = new JTextField();
			txtEquipoElegido.setFocusable(false);
			txtEquipoElegido.setBackground(new Color(255, 255, 255));
			txtEquipoElegido.setEditable(false);
			txtEquipoElegido.setText("Ningun equipo seleccionado");
			txtEquipoElegido.setColumns(20);
		}
		return txtEquipoElegido;
	}

	private JLabel getLblEquiposDisponibles_1() {
		if (lblJugadoresALaVentaDisponibles == null) {
			lblJugadoresALaVentaDisponibles = new JLabel("Jugadores a la venta disponibles:");
			lblJugadoresALaVentaDisponibles.setFont(new Font("Arial Black", Font.BOLD, 12));
			lblJugadoresALaVentaDisponibles.setBackground(Color.WHITE);
		}
		return lblJugadoresALaVentaDisponibles;
	}

	private JPanel getPanelEquiposDisponibles() {
		if (panelEquiposDisponibles == null) {
			panelEquiposDisponibles = new JPanel();
			panelEquiposDisponibles.setBackground(Color.WHITE);
			panelEquiposDisponibles.setLayout(new BorderLayout(0, 0));
			panelEquiposDisponibles.add(getPanelEquipos());
			panelEquiposDisponibles.add(getLblEquiposDisponibles_1_1(), BorderLayout.NORTH);
			panelEquiposDisponibles.setBorder(new EmptyBorder(0, 10, 0, 0));
		}
		return panelEquiposDisponibles;
	}

	private JScrollPane getPanelEquipos() {
		if (panelEquipos == null) {
			panelEquipos = new JScrollPane();
			panelEquipos.setBackground(Color.WHITE);
			panelEquipos.setViewportView(getTableJugadores());
		}
		return panelEquipos;
	}

	private JTable getTableJugadores() {
		if (tableJugadores == null) {
			tableJugadores = new JTable();
			tableJugadores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tableJugadores.setBackground(Color.WHITE);
			tableJugadores.getTableHeader().setReorderingAllowed(false);
			tableJugadores.setDefaultEditor(Object.class, null);
			tableJugadores.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
				@Override
				public void valueChanged(ListSelectionEvent event) {
					if (!event.getValueIsAdjusting()) {
						int selectedRow = tableJugadores.getSelectedRow();
						if (selectedRow != -1) {
							String nombre = (String) tableJugadores.getValueAt(selectedRow, 2);
							String apellido = (String) tableJugadores.getValueAt(selectedRow, 3);
							getTxtJugadorElegido().setText(nombre + " " + apellido);
							getBtnVenta().setEnabled(true);
						} else {
							getTxtJugadorElegido().setText("Ningun Jugador seleccionado");
						}
					}

					// comprobarBotonContinuar();
				}
			});
		}
		return tableJugadores;
	}

	private JTable getTableJugadoresVenta() {
		if (tableJugadoresVenta == null) {
			tableJugadoresVenta = new JTable();
			tableJugadoresVenta.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tableJugadoresVenta.setBackground(Color.WHITE);
			tableJugadoresVenta.getTableHeader().setReorderingAllowed(false);
			tableJugadoresVenta.setDefaultEditor(Object.class, null);
			tableJugadoresVenta.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
				@Override
				public void valueChanged(ListSelectionEvent event) {
					if (!event.getValueIsAdjusting()) {
						int selectedRow = tableJugadoresVenta.getSelectedRow();
						if (selectedRow != -1) {
							String nombreEquipo = (String) tableJugadoresVenta.getValueAt(selectedRow, 1);
							getTxtEquipoElegido().setText(nombreEquipo);
							rellenarEquipos();
							getBtnVenta().setEnabled(false);
						} else {
							getTxtEquipoElegido().setText("Ningun equipo seleccionado");
						}
					}
				}
			});
		}
		return tableJugadoresVenta;
	}

	private JLabel getLblEquiposDisponibles_1_1() {
		if (lblEquiposDisponibles == null) {
			lblEquiposDisponibles = new JLabel("Equipos disponibles para el jugador:");
			lblEquiposDisponibles.setFont(new Font("Arial Black", Font.BOLD, 12));
			lblEquiposDisponibles.setBackground(Color.WHITE);
		}
		return lblEquiposDisponibles;
	}

	private JLabel getLblJugadorElegido() {
		if (lblJugadorElegido == null) {
			lblJugadorElegido = new JLabel("Jugador elegido:     ");
		}
		return lblJugadorElegido;
	}

	private JTextField getTxtJugadorElegido() {
		if (txtJugadorElegido == null) {
			txtJugadorElegido = new JTextField();
			txtJugadorElegido.setText("Ningun Jugador seleccionado");
			txtJugadorElegido.setFocusable(false);
			txtJugadorElegido.setEditable(false);
			txtJugadorElegido.setColumns(20);
			txtJugadorElegido.setBackground(Color.WHITE);
		}
		return txtJugadorElegido;
	}

	private JPanel getPanelDatosVenta() {
		if (panelDatosVenta == null) {
			panelDatosVenta = new JPanel();
			panelDatosVenta.setBackground(Color.WHITE);
			panelDatosVenta.setLayout(new BorderLayout(0, 0));
			panelDatosVenta.add(getLblDatos(), BorderLayout.NORTH);
			panelDatosVenta.add(getPanelDatos(), BorderLayout.CENTER);
			panelDatosVenta.setBorder(new EmptyBorder(0, 10, 0, 0));
		}
		return panelDatosVenta;
	}

	private JLabel getLblDatos() {
		if (lblDatos == null) {
			lblDatos = new JLabel("Datos de la compra");
			lblDatos.setFont(new Font("Arial Black", Font.BOLD, 12));
		}
		return lblDatos;
	}

	private JPanel getPanelDatos() {
		if (panelDatos == null) {
			panelDatos = new JPanel();
			panelDatos.setBackground(Color.WHITE);
			panelDatos.setLayout(new MigLayout("", "[grow][grow][grow][grow][grow]",
					"[][][grow][][][][grow][][grow][][][][][][][][][][grow][grow][][][][][][][][][][][][]"));
			panelDatos.add(getLblEquipoElegido(), "cell 2 1,aligny center");
			panelDatos.add(getTxtEquipoElegido(), "cell 3 1");
			panelDatos.add(getLblJugadorElegido(), "cell 2 3,aligny center");
			panelDatos.add(getTxtJugadorElegido(), "cell 3 3");
			panelDatos.add(getLblPrecio(), "cell 2 7,growx,aligny center");
			panelDatos.add(getSpinner(), "cell 3 7,growx");
			panelDatos.add(getTxtPrecioFinal(), "cell 2 12,growx");
			panelDatos.add(getBtnVenta(), "cell 3 12,growx");
		}
		return panelDatos;
	}

	private JPanel getPanelBotones() {
		if (panelBotones == null) {
			panelBotones = new JPanel();
			panelBotones.setBackground(Color.WHITE);
			panelBotones.setLayout(new BoxLayout(panelBotones, BoxLayout.X_AXIS));
			panelBotones.add(getBtnAtras());
			panelBotones.setBorder(new EmptyBorder(10, 0, 0, 0));
		}
		return panelBotones;
	}

	private JButton getBtnAtras() {
		if (btnAtras == null) {
			btnAtras = new JButton("Volver");
			btnAtras.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					dispose();
				}
			});
		}
		return btnAtras;
	}

	private JLabel getLblPrecio() {
		if (lblPrecio == null) {
			lblPrecio = new JLabel("Introduzca precio de venta:");
		}
		return lblPrecio;
	}

	private JSpinner getSpinner() {
	    if (spinner == null) {
	        spinner = new JSpinner();
	        spinner.setModel(new SpinnerNumberModel(Double.valueOf(10000), Double.valueOf(0), null, Double.valueOf(1)));
	        spinner.addChangeListener(e -> {
	            Double valor = (Double) spinner.getValue();
	            getTxtPrecioFinal().setText(valor + " €");
	        });
	    }
	    return spinner;
	}

	private JButton getBtnVenta() {
		if (btnVenta == null) {
			btnVenta = new JButton("Vender Jugador");
			btnVenta.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					int selectedRow = getTableJugadores().getSelectedRow();
					String id_jugador = (String) getTableJugadores().getValueAt(selectedRow, 0);
					System.out.println(id_jugador);
					boolean result = service.venderJugador(id_jugador);
					if(result) {
					    JOptionPane.showMessageDialog(null, "La venta se ha efectuado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
					    FacturaService fs = new FacturaService();
					    double importe = (Double) spinner.getValue();
						fs.finalizarVentaJugador(importe);
						rellenarEquipos();
						btnVenta.setEnabled(false);
					}else{
					    JOptionPane.showMessageDialog(null, "Error: No se ha podido efectuar la venta.", "Error", JOptionPane.ERROR_MESSAGE);
					}
					
				}
			});
			btnVenta.setEnabled(false);
		}
		return btnVenta;
	}

	private JTextField getTxtPrecioFinal() {
		if (txtPrecioFinal == null) {
			txtPrecioFinal = new JTextField();
			txtPrecioFinal.setBackground(Color.WHITE);
			txtPrecioFinal.setHorizontalAlignment(SwingConstants.CENTER);
			txtPrecioFinal.setEditable(false);
			txtPrecioFinal.setColumns(10);
		}
		return txtPrecioFinal;
	}
}
