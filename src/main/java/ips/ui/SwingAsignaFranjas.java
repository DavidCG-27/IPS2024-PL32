package ips.ui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.toedter.calendar.JCalendar;

import ips.service.EmpleadosService;

import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.SpinnerDateModel;
import java.util.Date;
import java.util.List;
import java.util.Calendar;
import javax.swing.event.ChangeListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.ChangeEvent;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;

public class SwingAsignaFranjas extends JFrame {
	
	private static final long serialVersionUID = 1L;

	private EmpleadosService serviceManager;
	
	private JPanel contentPane;
	private JPanel panel;
	private JButton btnCerrar;
	private JButton btnConfirmar;
	private JLabel lblTitulo;
	private JCalendar calendario;
	private JSpinner spinnerInicio;
	private JSpinner spinnerFinal;

	private SpinnerListener spinnerListener =  new SpinnerListener();
	private JScrollPane scrollPaneJugadores;

	private JTable table;
	private JPanel panel_3;
	private JLabel lblNewLabel;
	private JLabel lblJugador;
	private JScrollPane scrollFranjas;

	

	/**
	 * Create the frame.
	 * @param serviceManager 
	 */
	public SwingAsignaFranjas(EmpleadosService serviceManager) {
		this.serviceManager = serviceManager;
		setTitle("Asignacion de Franjas para Entrevistas");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 972, 681);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panelEntrenador = new JPanel();
		contentPane.add(panelEntrenador, BorderLayout.CENTER);
		panelEntrenador.setLayout(new BorderLayout(0, 0));
		panelEntrenador.add(getScrollPaneJugadores_1(), BorderLayout.NORTH);
		panelEntrenador.add(getPanel_3_1(), BorderLayout.CENTER);
		panelEntrenador.add(getScrollPaneFranjas(), BorderLayout.SOUTH);
		contentPane.add(getPanel(), BorderLayout.SOUTH);
		contentPane.add(getLblTitulo(), BorderLayout.NORTH);
		getSpinnerInicio();
		getSpinnerFinal();
	}

	private JPanel getPanel() {
		if (panel == null) {
			panel = new JPanel();
			panel.setLayout(new GridLayout(0, 2, 0, 0));
			panel.add(getBtnCerrar());
			panel.add(getBtnConfirmar());
		}
		return panel;
	}
	private JButton getBtnCerrar() {
		if (btnCerrar == null) {
			btnCerrar = new JButton("Cancelar");
			btnCerrar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					dispose();
				}
			});
			btnCerrar.setFont(new Font("Tahoma", Font.PLAIN, 25));
		}
		return btnCerrar;
	}
	private JButton getBtnConfirmar() {
		if (btnConfirmar == null) {
			btnConfirmar = new JButton("Confirmar");
			btnConfirmar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					seleccionarFranja();
				}

			});
			btnConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 25));
		}
		return btnConfirmar;
	}

	private void seleccionarFranja() {
		
	}

	private void agregarFranja() {
		serviceManager.agregarFranjaEntrevistas(getCalendario().getDate(),(Date)getSpinnerInicio().getValue(),(Date)getSpinnerInicio().getValue());
		
	}

	private boolean checkData(Date dia, Date horaInicio, Date horaFinal) {
		return serviceManager.checkDataFranjas(dia,horaInicio,horaFinal);
	}

	
	private JLabel getLblTitulo() {
		if (lblTitulo == null) {
			lblTitulo = new JLabel("Asignacion de franjas");
			lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
			lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));
		}
		return lblTitulo;
	}
	
	private JCalendar getCalendario() {
		if (calendario == null) {
			calendario = new JCalendar();
		}
		return calendario;
	}
	private JSpinner getSpinnerInicio() {
		if (spinnerInicio == null) {
			SpinnerDateModel timeModel = new SpinnerDateModel();
	        timeModel.setCalendarField(Calendar.MINUTE); 
	        timeModel.setValue(new Date());
			spinnerInicio = new JSpinner(timeModel);
			spinnerInicio.addChangeListener(spinnerListener);
			JSpinner.DateEditor timeEditor = new JSpinner.DateEditor(spinnerInicio, "HH:mm");
	        spinnerInicio.setEditor(timeEditor);
	        spinnerInicio.setValue(new Date());
			
		}
		return spinnerInicio;
	}
	private JSpinner getSpinnerFinal() {
		if (spinnerFinal == null) {
			SpinnerDateModel timeModel = new SpinnerDateModel();
	        timeModel.setCalendarField(Calendar.MINUTE); 
	        timeModel.setValue(new Date());
			spinnerFinal = new JSpinner(timeModel);
			spinnerFinal.addChangeListener(spinnerListener);
			JSpinner.DateEditor timeEditor = new JSpinner.DateEditor(spinnerFinal, "HH:mm");
	        spinnerFinal.setEditor(timeEditor);
	        spinnerFinal.setValue(new Date());
			
		}
		return spinnerFinal;
	}
	
	private class SpinnerListener implements ChangeListener{

		@Override
		public void stateChanged(ChangeEvent e) {
			validarHoras();
		}
		
	}
	
	private void validarHoras() {
		getSpinnerInicio();
		getSpinnerFinal();
		Date horaInicio = (Date) spinnerInicio.getValue();
		Date horaFinal = (Date) spinnerFinal.getValue();
		if (horaFinal.before(horaInicio)) {
			JOptionPane.showMessageDialog(this, "La hora final no puede ser antes que la hora inicial.");
	 	    spinnerFinal.setValue(horaInicio);  
	 	}
	    
	   
	}
	
	void cargarJugadores() {
			DefaultTableModel model = new DefaultTableModel();
			String[] columnas = new String[] { "DNI", "Nombre", "Apellido", "Fecha Nacimiento", "Salario" };
			for (String col : columnas) {
				model.addColumn(col);
			}
			List<String[]> jugadores = serviceManager.getEntrevistasNoAsignadas();
			if (jugadores.isEmpty()) {
				JOptionPane.showMessageDialog(this, "No se encontraron jugadores para el entrenador seleccionado.");
			} else {
			for (String[] jugador : jugadores)
				model.addRow(jugador);
				getTable().setModel(model);
			}
		}
	
	
	private JScrollPane getScrollPaneJugadores_1() {
		if (scrollPaneJugadores == null) {
			scrollPaneJugadores = new JScrollPane();
			scrollPaneJugadores.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
			scrollPaneJugadores.setViewportView(getTable());
		}
		return scrollPaneJugadores;
	}
	
	private JTable getTable() {
		if (table == null) {
			table = new JTable();
			table.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					int selectedRow = table.getSelectedRow();
					updateSelectedJugador((String)table.getValueAt(selectedRow, 0), (String)table.getValueAt(selectedRow, 1), (String)table.getValueAt(selectedRow, 2));
				}
			});
		}
		return table;
	}
	
	private void updateSelectedJugador(String dni,String nombre, String apellido) {
		serviceManager.setSelectedPlayer(dni,nombre,apellido);
		getLblJugador_1().setText(nombre + " " + apellido + " - DNI: " + dni);
		
	}
	private JPanel getPanel_3_1() {
		if (panel_3 == null) {
			panel_3 = new JPanel();
			panel_3.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panel_3.add(getLblNewLabel_1());
			panel_3.add(getLblJugador_1());
		}
		return panel_3;
	}
	private JLabel getLblNewLabel_1() {
		if (lblNewLabel == null) {
			lblNewLabel = new JLabel("Jugador Seleccionado: ");
		}
		return lblNewLabel;
	}
	private JLabel getLblJugador_1() {
		if (lblJugador == null) {
			lblJugador = new JLabel("-");
		}
		return lblJugador;
	}
	private JScrollPane getScrollPaneFranjas() {
		if (scrollFranjas == null) {
			scrollFranjas = new JScrollPane();
			scrollFranjas.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		}
		return scrollFranjas;
	}
	
	private JTable getTableFranjas() {
		if (table == null) {
			table = new JTable();
			
		}
		return table;
	}
	
	void cargarFranjas() {
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "DNI", "Nombre", "Apellido", "Fecha Nacimiento", "Salario" };
		for (String col : columnas) {
			model.addColumn(col);
		}
		List<String[]> jugadores = serviceManager.getEntrevistasNoAsignadas();
		if (jugadores.isEmpty()) {
			JOptionPane.showMessageDialog(this, "No se encontraron jugadores para el entrenador seleccionado.");
		} else {
		for (String[] jugador : jugadores)
			model.addRow(jugador);
			getTableFranjas().setModel(model);
		}
	}
}
