package ips.ui.medico;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import ips.model.Jugador;
import ips.service.EmpleadosService;

public class SwingRegistrarLesion extends JDialog {

	private static final long serialVersionUID = 1L;
	private JPanel panel;
	private JLabel lblTitulo;
	private JPanel panel_1;
	private JPanel ventana1;
	private JPanel panel_2;
	private JScrollPane scrollPane;
	private JTable tableJugadores;
	private JPanel panel_3;
	private JPanel panel_4;
	private JButton btnSeleccionarJugador;
	private JPanel panel_5;
	private JLabel lblTitulo2;
	private JPanel panel_6;
	private JPanel panel_7;
	private JPanel panel_8;
	private JLabel lblLesion;
	private JPanel panel_9;
	private JTextField textField;
	private JPanel panel_10;
	private JLabel lblTiempo;
	private JSpinner spinnerTiempo;
	private JPanel panel_11;
	private JLabel lblJugador;
	private JLabel lblJugadorAct;
	private JPanel panel_12;
	private JLabel lblLugar;
	private JPanel panel_13;
	private JScrollPane scrollPane_1;
	private JTable tableLugar;
	private EmpleadosService empleadoService;
	private JComboBox<String> comboBox;


	/**
	 * Create the dialog.
	 */
	public SwingRegistrarLesion(EmpleadosService empleadoService) {
		this.empleadoService = empleadoService;
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 947, 405);
		setMinimumSize(new Dimension(400, 300));
		setLocationRelativeTo(null);
		getContentPane().add(getPanel(), BorderLayout.NORTH);
		getContentPane().add(getPanel_1(), BorderLayout.CENTER);
		rellenarJugadoresLesionados();
	}

	private void rellenarJugadoresLesionados() {
		DefaultTableModel tableModel = (DefaultTableModel) getTableJugadores().getModel();
		tableModel.setRowCount(0);
		for (Jugador jugador: empleadoService.getJugadoresLesionados()) {
			Object[] rowData = {
	                jugador.getDni(), 
	                jugador.getNombre(),  
	                jugador.getApellido()
	            };
	            tableModel.addRow(rowData);  
		}
	}
	
	private JPanel getPanel() {
		if (panel == null) {
			panel = new JPanel();
			panel.add(getLblTitulo());
		}
		return panel;
	}
	private JLabel getLblTitulo() {
		if (lblTitulo == null) {
			lblTitulo = new JLabel("Lesiones");
			lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 24));
		}
		return lblTitulo;
	}
	private JPanel getPanel_1() {
		if (panel_1 == null) {
			panel_1 = new JPanel();
			panel_1.setLayout(new CardLayout(0, 0));
			panel_1.add(getVentana1(), "ventana1");
		}
		return panel_1;
	}
	private JPanel getVentana1() {
		if (ventana1 == null) {
			ventana1 = new JPanel();
			ventana1.setLayout(new BorderLayout(0, 0));
			ventana1.add(getPanel_2(), BorderLayout.WEST);
			ventana1.add(getPanel_3(), BorderLayout.CENTER);
			ventana1.add(getPanel_11(), BorderLayout.EAST);
		}
		return ventana1;
	}
	private JPanel getPanel_2() {
		if (panel_2 == null) {
			panel_2 = new JPanel();
			panel_2.setLayout(new BorderLayout(0, 0));
			panel_2.add(getScrollPane());
			panel_2.add(getPanel_4(), BorderLayout.SOUTH);
			panel_2.add(getPanel_5(), BorderLayout.NORTH);
		}
		return panel_2;
	}
	private JScrollPane getScrollPane() {
		if (scrollPane == null) {
			scrollPane = new JScrollPane();
			scrollPane.setPreferredSize(new Dimension(300, 200));
			scrollPane.setViewportView(getTableJugadores());
		}
		return scrollPane;
	}
	private JTable getTableJugadores() {
		if (tableJugadores == null) {
			tableJugadores = new JTable();
			tableJugadores.getTableHeader().setReorderingAllowed(false);
			tableJugadores.setPreferredScrollableViewportSize(new Dimension(600, 400));
			tableJugadores.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"DNI", "Nombre", "Apellido"
				}
			){
				 /**
				 * 
				 */
				private static final long serialVersionUID = 1L;

				@Override
				    public boolean isCellEditable(int row, int column) {
				        return false;  // Ninguna celda es editable
				    }
			});
		}
		return tableJugadores;
	}
	private JPanel getPanel_3() {
		if (panel_3 == null) {
			panel_3 = new JPanel();
			panel_3.setLayout(new GridLayout(5, 1, 0, 0));
			panel_3.add(getPanel_6());
			panel_3.add(getPanel_7());
			panel_3.add(getPanel_8());
			panel_3.add(getPanel_9());
			panel_3.add(getPanel_10());
		}
		return panel_3;
	}
	private JPanel getPanel_4() {
		if (panel_4 == null) {
			panel_4 = new JPanel();
			panel_4.add(getBtnSeleccionarJugador());
		}
		return panel_4;
	}
	private JButton getBtnSeleccionarJugador() {
		if (btnSeleccionarJugador == null) {
			btnSeleccionarJugador = new JButton("Selecionar Jugador");
			btnSeleccionarJugador.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
				}
			});
			btnSeleccionarJugador.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnSeleccionarJugador;
	}
	
	
	private JPanel getPanel_5() {
		if (panel_5 == null) {
			panel_5 = new JPanel();
			panel_5.add(getLblTitulo2());
		}
		return panel_5;
	}
	private JLabel getLblTitulo2() {
		if (lblTitulo2 == null) {
			lblTitulo2 = new JLabel("Jugadores Lesionados");
			lblTitulo2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		}
		return lblTitulo2;
	}
	private JPanel getPanel_6() {
		if (panel_6 == null) {
			panel_6 = new JPanel();
		}
		return panel_6;
	}
	private JPanel getPanel_7() {
		if (panel_7 == null) {
			panel_7 = new JPanel();
			panel_7.setPreferredSize(new Dimension(80, 15));
			panel_7.add(getLblJugador_1());
			panel_7.add(getLblJugadorAct());
		}
		return panel_7;
	}
	private JPanel getPanel_8() {
		if (panel_8 == null) {
			panel_8 = new JPanel();
			panel_8.add(getLblLesion());
			panel_8.add(getTextField());
		}
		return panel_8;
	}
	private JLabel getLblLesion() {
		if (lblLesion == null) {
			lblLesion = new JLabel("Lesión:");
			lblLesion.setPreferredSize(new Dimension(60, 13));
			lblLesion.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblLesion;
	}
	private JPanel getPanel_9() {
		if (panel_9 == null) {
			panel_9 = new JPanel();
			panel_9.add(getLabel_2());
			panel_9.add(getSpinnerTiempo());
		}
		return panel_9;
	}
	
	private JTextField getTextField() {
		if (textField == null) {
			textField = new JTextField();
			textField.setPreferredSize(new Dimension(200, 20));
			textField.setColumns(30);
		}
		return textField;
	}
	private JPanel getPanel_10() {
		if (panel_10 == null) {
			panel_10 = new JPanel();
		}
		return panel_10;
	}
	private JLabel getLabel_2() {
		if (lblTiempo == null) {
			lblTiempo = new JLabel("Tiempo en semanas:");
			lblTiempo.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblTiempo;
	}
	private JSpinner getSpinnerTiempo() {
		if (spinnerTiempo == null) {
			spinnerTiempo = new JSpinner();
		}
		return spinnerTiempo;
	}
	private JPanel getPanel_11() {
		if (panel_11 == null) {
			panel_11 = new JPanel();
			panel_11.setLayout(new BorderLayout(0, 0));
			panel_11.add(getPanel_12(), BorderLayout.NORTH);
			panel_11.add(getPanel_13(), BorderLayout.CENTER);
		}
		return panel_11;
	}
	private JLabel getLblJugador_1() {
		if (lblJugador == null) {
			lblJugador = new JLabel("Jugador:");
			lblJugador.setPreferredSize(new Dimension(50, 13));
			lblJugador.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblJugador;
	}
	private JLabel getLblJugadorAct() {
		if (lblJugadorAct == null) {
			lblJugadorAct = new JLabel("");
			lblJugadorAct.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblJugadorAct;
	}
	private JPanel getPanel_12() {
		if (panel_12 == null) {
			panel_12 = new JPanel();
			panel_12.add(getLblLugar());
			panel_12.add(getComboBox_1());
		}
		return panel_12;
	}
	private JLabel getLblLugar() {
		if (lblLugar == null) {
			lblLugar = new JLabel("Lugar:");
			lblLugar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblLugar;
	}
	private JComboBox<String> getComboBox_1() {
		if (comboBox == null) {
			comboBox = new JComboBox<String>();
			comboBox.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					String item = (String) comboBox.getSelectedItem();
					if (item.equals("Partido")) {
						formatoTablaPartidos();
					}else {
						formatoTablaEntrenamientos();
					}
				}
			});
			comboBox.setModel(new DefaultComboBoxModel<String>(new String[] {"Partido", "Entrenamiento"}));
		}
		return comboBox;
	}
	
	private void formatoTablaEntrenamientos() {
		JTable table = getTableLugar();
		table = new JTable();
		table.getTableHeader().setReorderingAllowed(false);
		table.setPreferredScrollableViewportSize(new Dimension(600, 400));
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Equipo", "Instalación", "Fecha", "Hora"
			}
		){
			 /**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			    public boolean isCellEditable(int row, int column) {
			        return false;  // Ninguna celda es editable
			    }
		});
	}
	private void formatoTablaPartidos() {
		JTable table = getTableLugar();
		table = new JTable();
		table.getTableHeader().setReorderingAllowed(false);
		table.setPreferredScrollableViewportSize(new Dimension(600, 400));
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Equipo local", "Equipo visitante", "Fecha", "Hora"
			}
		){
			 /**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			    public boolean isCellEditable(int row, int column) {
			        return false;  // Ninguna celda es editable
			    }
		});
	}
	
	private JPanel getPanel_13() {
		if (panel_13 == null) {
			panel_13 = new JPanel();
			panel_13.add(getScrollPane_1());
		}
		return panel_13;
	}
	private JScrollPane getScrollPane_1() {
		if (scrollPane_1 == null) {
			scrollPane_1 = new JScrollPane();
			scrollPane_1.setPreferredSize(new Dimension(300, 265));
			scrollPane_1.setViewportView(getTableLugar());
		}
		return scrollPane_1;
	}
	private JTable getTableLugar() {
		if (tableLugar == null) {
			tableLugar = new JTable();
		}
		return tableLugar;
	}
}
