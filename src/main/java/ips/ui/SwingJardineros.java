package ips.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.Calendar;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

import com.toedter.calendar.JDateChooser;

import ips.service.EmpleadosService;
import ips.util.Util;

public class SwingJardineros extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private int jardinero_id;
	private int horario_id;
	private int instalacion_id;
	
	private String dniYNombreEmpleado;
	private String horaIniYFin;
	private String nombreInstalacion;
	
	private JPanel contentPane;
	private JPanel pnIzquierdo;
	private JPanel pnCentral;
	private JPanel pnDerecho;
	private JLabel lbJardineros;
	private JLabel lbInstalaciones;
	private JScrollPane scrollPane;
	private JScrollPane scrollPane2;
	private JTable tablaJardineros;
	private JTable tablaInstalaciones;
	private JPanel pnDia;
	private JPanel pnDia2;
	private JPanel pnBotones;
	private JLabel lbDia;
	private JLabel lbHorarioSeleccionado;
	private JButton btConfirmar;
	private JButton btSalir;
	private JTextArea txHorario;
	private JDateChooser calendar;
	private EmpleadosService service;
	private JScrollPane scrollPane_1;

	/**
	 * Create the frame.
	 */
	public SwingJardineros(EmpleadosService empleadosService) {
		this.service=empleadosService;
		setIconImage(Toolkit.getDefaultToolkit().getImage(SwingJardineros.class.getResource("/ips/img/logo.png")));
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 1218, 629);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(0, 3, 20, 10));
		contentPane.add(getPnIzquierdo());
		contentPane.add(getPnCentral());
		contentPane.add(getPnDerecho());
		
		inicializar();
		configurarTablaJardineros();
	}

	private void inicializar() {
		instalacion_id = -1;
		jardinero_id = -1;
		horario_id = -1;
		dniYNombreEmpleado = null;
		horaIniYFin = null;
		nombreInstalacion = null;
		
		getCalendar().setEnabled(false);
		getBtConfirmar().setEnabled(false);
		getTxHorario().setText("<Sin horario>");
		getCalendar().setDate(null);
		getTablaInstalaciones().setModel(new DefaultTableModel());
		getTablaInstalaciones().setRowSorter(new TableRowSorter<TableModel>());
	}
	
	private void configurarTablaJardineros() {
		String[] columnas = new String[] {"ID", "DNI", "Nombre", "Apellido", "Tel\u00E9fono", "Fecha Nacimiento", "Salario"};
		
		List<String[]> noticias = service.getJardineros();
		
		String[][] datos = new String[noticias.size()][];
		
		for (int i = 0; i < noticias.size(); i++) {
            datos[i] = noticias.get(i); 
        }
		
		DefaultTableModel model = new DefaultTableModel(datos, columnas);
		TableRowSorter<TableModel> sorter = new TableRowSorter<>(model);
		sorter.setComparator(0, (String s1, String s2) -> {
		    int num1 = Integer.parseInt(s1);
		    int num2 = Integer.parseInt(s2);
		    return Integer.compare(num1, num2);
		}); 
		
		getTablaJardineros().setModel(model);
		getTablaJardineros().setRowSorter(sorter);
	}

	private JPanel getPnIzquierdo() {
		if (pnIzquierdo == null) {
			pnIzquierdo = new JPanel();
			pnIzquierdo.setBackground(Color.LIGHT_GRAY);
			pnIzquierdo.setLayout(new BorderLayout(20, 0));
			pnIzquierdo.add(getLbJardineros(), BorderLayout.NORTH);
			pnIzquierdo.add(getScrollPane(), BorderLayout.CENTER);
		}
		return pnIzquierdo;
	}
	private JPanel getPnCentral() {
		if (pnCentral == null) {
			pnCentral = new JPanel();
			pnCentral.setBackground(Color.WHITE);
			pnCentral.setLayout(new GridLayout(3, 0, 5, 5));
			pnCentral.add(getPnDia());
			pnCentral.add(getPnDia2());
			pnCentral.add(getPnBotones());
		}
		return pnCentral;
	}
	private JPanel getPnDerecho() {
		if (pnDerecho == null) {
			pnDerecho = new JPanel();
			pnDerecho.setBackground(Color.LIGHT_GRAY);
			pnDerecho.setLayout(new BorderLayout(20, 0));
			pnDerecho.add(getLbInstalaciones(), BorderLayout.NORTH);
			pnDerecho.add(getScrollPane2(), BorderLayout.CENTER);
		}
		return pnDerecho;
	}
	private JLabel getLbJardineros() {
		if (lbJardineros == null) {
			lbJardineros = new JLabel("Jardineros:");
			lbJardineros.setFont(new Font("Arial Black", Font.PLAIN, 20));
		}
		return lbJardineros;
	}
	private JLabel getLbInstalaciones() {
		if (lbInstalaciones == null) {
			lbInstalaciones = new JLabel("Instalaciones disponibles:");
			lbInstalaciones.setFont(new Font("Arial Black", Font.PLAIN, 16));
		}
		return lbInstalaciones;
	}
	private JScrollPane getScrollPane() {
		if (scrollPane == null) {
			scrollPane = new JScrollPane();
			scrollPane.setViewportView(getTablaJardineros());
		}
		return scrollPane;
	}
	private JScrollPane getScrollPane2() {
		if (scrollPane2 == null) {
			scrollPane2 = new JScrollPane();
			scrollPane2.setViewportView(getTablaInstalaciones());
		}
		return scrollPane2;
	}
	private JTable getTablaJardineros() {
		if (tablaJardineros == null) {
			tablaJardineros = new JTable();
			tablaJardineros.setBorder(new LineBorder(new Color(0, 0, 0)));
			tablaJardineros.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tablaJardineros.setDefaultEditor(Object.class, null);
			tablaJardineros.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
	            @Override
	            public void valueChanged(ListSelectionEvent event) {
	                comprobarFilaJardineros(event);
	            }
	        });
		}
		return tablaJardineros;
	}
	
	private void comprobarFilaJardineros(ListSelectionEvent event) {
		if (!event.getValueIsAdjusting()) {
            int filaSeleccionada = getTablaJardineros().getSelectedRow();
            if (filaSeleccionada != -1) {
            	inicializar();
                int id = Integer.parseInt((String) getTablaJardineros().getValueAt(filaSeleccionada, 0)); 
                this.dniYNombreEmpleado = ((String) getTablaJardineros().getValueAt(filaSeleccionada, 1)) 
                		+ " " +((String) getTablaJardineros().getValueAt(filaSeleccionada, 2));
                this.jardinero_id = id;
                getCalendar().setEnabled(true);
            }
        }
	}
	
	private void configurarTablaInstalaciones() {
		if(jardinero_id < 0 || horario_id < 0) return;
		String[] columnas = new String[] {"ID", "Nombre"};
		
		List<String[]> instalaciones = service.getInstalacionesDisponiblesJardineros(jardinero_id, horario_id);
		
		String[][] datos = new String[instalaciones.size()][];
		
		for (int i = 0; i < instalaciones.size(); i++) {
            datos[i] = instalaciones.get(i); 
        }
		
		DefaultTableModel model = new DefaultTableModel(datos, columnas);
		TableRowSorter<TableModel> sorter = new TableRowSorter<>(model);
		sorter.setComparator(0, (String s1, String s2) -> {
		    int num1 = Integer.parseInt(s1);
		    int num2 = Integer.parseInt(s2);
		    return Integer.compare(num1, num2);
		}); 
		
		getTablaInstalaciones().setModel(model);
		getTablaInstalaciones().setRowSorter(sorter);
	}

	private JTable getTablaInstalaciones() {
		if (tablaInstalaciones == null) {
			tablaInstalaciones = new JTable();
			tablaInstalaciones.setBorder(new LineBorder(new Color(0, 0, 0)));
			tablaInstalaciones.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tablaInstalaciones.setDefaultEditor(Object.class, null);
			tablaInstalaciones.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
	            @Override
	            public void valueChanged(ListSelectionEvent event) {
	            	comprobarFilaInstalaciones(event);
	            }
	        });
		}
		return tablaInstalaciones;
	}
	private void comprobarFilaInstalaciones(ListSelectionEvent event) {
		if (!event.getValueIsAdjusting()) {
            int filaSeleccionada = getTablaInstalaciones().getSelectedRow();
            if (filaSeleccionada != -1) {
                int id = Integer.parseInt((String) getTablaInstalaciones().getValueAt(filaSeleccionada, 0)); 
                this.nombreInstalacion = ((String) getTablaInstalaciones().getValueAt(filaSeleccionada, 1));
                this.instalacion_id = id;
                getBtConfirmar().setEnabled(true);
            }
        }		
	}
	
	private JPanel getPnDia() {
		if (pnDia == null) {
			pnDia = new JPanel();
			pnDia.setBackground(Color.WHITE);
			pnDia.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 50));
			pnDia.add(getLbDia());
			pnDia.add(getCalendar());
		}
		return pnDia;
	}
	private JPanel getPnDia2() {
		if (pnDia2 == null) {
			pnDia2 = new JPanel();
			pnDia2.setBackground(Color.WHITE);
			pnDia2.setLayout(new GridLayout(2, 1, 0, 0));
			pnDia2.add(getLbHorarioSeleccionado());
			pnDia2.add(getScrollPane_1());
		}
		return pnDia2;
	}
	private JPanel getPnBotones() {
		if (pnBotones == null) {
			pnBotones = new JPanel();
			FlowLayout flowLayout = (FlowLayout) pnBotones.getLayout();
			flowLayout.setVgap(50);
			pnBotones.setBackground(Color.WHITE);
			pnBotones.add(getBtConfirmar());
			pnBotones.add(getBtSalir());
		}
		return pnBotones;
	}
	private JLabel getLbDia() {
		if (lbDia == null) {
			lbDia = new JLabel("Dia:");
			lbDia.setHorizontalAlignment(SwingConstants.CENTER);
			lbDia.setFont(new Font("Arial", Font.BOLD, 15));
		}
		return lbDia;
	}
	private JLabel getLbHorarioSeleccionado() {
		if (lbHorarioSeleccionado == null) {
			lbHorarioSeleccionado = new JLabel("Horario seleccionado:");
			lbHorarioSeleccionado.setHorizontalAlignment(SwingConstants.CENTER);
			lbHorarioSeleccionado.setFont(new Font("Arial", Font.BOLD, 15));
		}
		return lbHorarioSeleccionado;
	}
	private JButton getBtConfirmar() {
		if (btConfirmar == null) {
			btConfirmar = new JButton("Confirmar");
			btConfirmar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					confirmar();
				}
			});
		}
		return btConfirmar;
	}
	
	private void confirmar() {
		if(horario_id < 0 || instalacion_id < 0 || jardinero_id < 0) return;
		if(service.aniadirTareaAJardinero(jardinero_id, horario_id, instalacion_id))
		{
			JOptionPane.showMessageDialog(contentPane, "Se le ha realizado la siguiente asignación:\nJardinero: "
					+dniYNombreEmpleado+"\nHorario: "
					+horaIniYFin+"\nInstalacion: "
					+nombreInstalacion);
			inicializar();
		}
		else {
			JOptionPane.showMessageDialog(contentPane, "Ha ocurrido un error", "Error", JOptionPane.ERROR_MESSAGE);
		}
	}
	
	private JButton getBtSalir() {
		if (btSalir == null) {
			btSalir = new JButton("Salir");
			btSalir.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					salir();
				}
			});
		}
		return btSalir;
	}

	private void salir() {
		int value = JOptionPane.showConfirmDialog(contentPane, "¿Está seguro de salir?\nVolverá al menú principal");
		if(value==JOptionPane.OK_OPTION)
			dispose();
	}
	private JTextArea getTxHorario() {
		if (txHorario == null) {
			txHorario = new JTextArea();
			txHorario.setFont(new Font("Arial", Font.ITALIC, 13));
			txHorario.setMargin(new Insets(20, 150, 0, 0));
			txHorario.setToolTipText("Horario disponible según la fecha seleccionada.");
			txHorario.setText("<Sin horario>");
			txHorario.setEditable(false);
		}
		return txHorario;
	}
	
	private JDateChooser getCalendar() {
		if(calendar == null) {
			calendar = new JDateChooser();
			calendar.setDateFormatString("yyyy-MM-dd");
			calendar.addPropertyChangeListener(new PropertyChangeListener() {
				@Override
				public void propertyChange(PropertyChangeEvent evt) {
					pintarHorario();
				}
			});
		}
		return calendar;
	}
	
	private void pintarHorario() {
		if(getCalendar().getDate() == null) {return;}
		String horario = cambiarFormato(service.getHorarioDiario(jardinero_id, Util.deFechaAString(getCalendar().getDate())));
		if(horario==null) {
	        String diaSemana = Util.getDiaSemana(getCalendar().getCalendar().get(Calendar.DAY_OF_WEEK));
			String horarioSemanal = cambiarFormato(service.getHorarioSemanal(jardinero_id, diaSemana));
			getTxHorario().setText(horarioSemanal == null ? "<Sin horario>" : horarioSemanal);
			configurarTablaInstalaciones();
		}
		else {
			getTxHorario().setText(horario);
			configurarTablaInstalaciones();
		}
	}
	
	private String cambiarFormato(String h) {
		if(h==null) return null;
		StringBuilder str = new StringBuilder();
		String[] horario = h.split(";");
		str.append("ID Horario: ");
		str.append(horario[0]);
		str.append("\n");
		str.append("Hora de inicio: ");
		str.append(horario[1]);
		str.append("\n");
		str.append("Hora de fin: ");
		str.append(horario[2]);
		 
		this.horario_id = Integer.parseInt(horario[0]);
		this.horaIniYFin = horario[1] + " - " + horario[2];
		return str.toString();
	}


	private JScrollPane getScrollPane_1() {
		if (scrollPane_1 == null) {
			scrollPane_1 = new JScrollPane();
			scrollPane_1.setViewportView(getTxHorario());
		}
		return scrollPane_1;
	}
}
