package ips.ui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.toedter.calendar.JCalendar;

import ips.service.IPSPL3EQ2;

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
import java.awt.event.ActionEvent;
import javax.swing.BoxLayout;
import java.awt.CardLayout;
import net.miginfocom.swing.MigLayout;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;
import java.util.Date;
import java.util.Calendar;
import javax.swing.SpinnerModel;
import javax.swing.event.ChangeListener;
import javax.swing.event.ChangeEvent;

public class SwingCreacionFranjas extends JFrame {
	
	private IPSPL3EQ2 serviceManager;
	
	private JPanel contentPane;
	private JPanel panel;
	private JButton btnCerrar;
	private JButton btnConfirmar;
	private JLabel lblEntrenador;
	private JTextField textFieldNombreEntrenador;
	private JButton btnSeleccionEntrenador;
	private JLabel lblTitulo;
	private JPanel panel_1;
	private JLabel lblHoraInicio;
	private JLabel lblDia;
	private JLabel lblHoraFin;
	private JCalendar calendario;
	private JSpinner spinnerInicio;
	private JSpinner spinnerFinal;

	

	/**
	 * Create the frame.
	 * @param serviceManager 
	 */
	public SwingCreacionFranjas(IPSPL3EQ2 serviceManager) {
		this.serviceManager = serviceManager;
		setTitle("Creacion de Franjas para Entrevistas");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 837, 565);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panelEntrenador = new JPanel();
		contentPane.add(panelEntrenador, BorderLayout.WEST);
		panelEntrenador.setLayout(new GridLayout(3, 3, 0, 0));
		panelEntrenador.add(getLblEntrenador());
		panelEntrenador.add(getTextFieldNombreEntrenador());
		panelEntrenador.add(getBtnSeleccionEntrenador());
		contentPane.add(getPanel(), BorderLayout.SOUTH);
		contentPane.add(getLblTitulo(), BorderLayout.NORTH);
		contentPane.add(getPanel_1(), BorderLayout.CENTER);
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
			btnConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 25));
		}
		return btnConfirmar;
	}
	private JLabel getLblEntrenador() {
		if (lblEntrenador == null) {
			lblEntrenador = new JLabel("Entrenador Seleccionado:");
			lblEntrenador.setVerticalAlignment(SwingConstants.BOTTOM);
			lblEntrenador.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lblEntrenador;
	}
	private JTextField getTextFieldNombreEntrenador() {
		if (textFieldNombreEntrenador == null) {
			textFieldNombreEntrenador = new JTextField();
			textFieldNombreEntrenador.setEditable(false);
			textFieldNombreEntrenador.setColumns(10);
		}
		return textFieldNombreEntrenador;
	}
	private JButton getBtnSeleccionEntrenador() {
		if (btnSeleccionEntrenador == null) {
			btnSeleccionEntrenador = new JButton("Selecciona Entrenador");
			btnSeleccionEntrenador.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					createVentanaEntrenador();
				}
			});
			
		}
		return btnSeleccionEntrenador;
	}
	
	private void createVentanaEntrenador() {
		SwingSeleccionEntrenador sw = new SwingSeleccionEntrenador(serviceManager,this);
		sw.setVisible(true);
		updateTextoEntrenador();
	}

	public void updateTextoEntrenador() {
		getTextFieldNombreEntrenador().setText(serviceManager.getEntrenadorSeleccionado());
		
		
	}
	private JLabel getLblTitulo() {
		if (lblTitulo == null) {
			lblTitulo = new JLabel("Creacion Franjas");
			lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
			lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));
		}
		return lblTitulo;
	}
	private JPanel getPanel_1() {
		if (panel_1 == null) {
			panel_1 = new JPanel();
			panel_1.add(getLblDia());
			panel_1.add(getCalendario());
			panel_1.add(getLblHoraInicio());
			panel_1.add(getSpinnerInicio());
			panel_1.add(getLblHoraFin());
			panel_1.add(getSpinnerFinal());
		}
		return panel_1;
	}
	private JLabel getLblHoraInicio() {
		if (lblHoraInicio == null) {
			lblHoraInicio = new JLabel("Hora Inicio: ");
		}
		return lblHoraInicio;
	}
	private JLabel getLblDia() {
		if (lblDia == null) {
			lblDia = new JLabel("Seleccione el dia de la franja: ");
		}
		return lblDia;
	}
	private JLabel getLblHoraFin() {
		if (lblHoraFin == null) {
			lblHoraFin = new JLabel("Hora Final: ");
		}
		return lblHoraFin;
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
			spinnerInicio = new JSpinner(timeModel);
			spinnerInicio.addChangeListener(new ChangeListener() {
				public void stateChanged(ChangeEvent e) {
					validarHoras();
				}
			});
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
			spinnerFinal = new JSpinner(timeModel);
			spinnerFinal.addChangeListener(new ChangeListener() {
				public void stateChanged(ChangeEvent e) {
					validarHoras();
				}
			});
			JSpinner.DateEditor timeEditor = new JSpinner.DateEditor(spinnerFinal, "HH:mm");
	        spinnerFinal.setEditor(timeEditor);
	        spinnerFinal.setValue(new Date());
			
		}
		return spinnerFinal;
	}
	
	private void validarHoras() {
        Date horaInicio = (Date) spinnerInicio.getValue();
        if(spinnerFinal != null) {
        	 Date horaFinal = (Date) spinnerFinal.getValue();
             if (horaFinal.before(horaInicio)) {
                 JOptionPane.showMessageDialog(this, "La hora final no puede ser antes que la hora inicial.");
                 spinnerFinal.setValue(horaInicio); 
             }
        }
       
        
       
    }
}
