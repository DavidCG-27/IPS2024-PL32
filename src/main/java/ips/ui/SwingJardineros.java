package ips.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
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
	private JTextField txHorario;
	private JDateChooser calendar;
	private EmpleadosService service;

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
		configurarTabla();
	}

	private void inicializar() {
		getCalendar().setEnabled(false);
		getBtConfirmar().setEnabled(false);
		getTxHorario().setText("<Sin horario>");
		getCalendar().setDate(null);
		getTablaInstalaciones().setModel(new DefaultTableModel());
		getTablaInstalaciones().setRowSorter(new TableRowSorter<TableModel>());
	}
	
	private void configurarTabla() {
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
	                comprobarFilaSeleccionada(event);
	            }
	        });
		}
		return tablaJardineros;
	}
	
	private void comprobarFilaSeleccionada(ListSelectionEvent event) {
		if (!event.getValueIsAdjusting()) {
            int filaSeleccionada = getTablaJardineros().getSelectedRow();
            if (filaSeleccionada != -1) { 
                int id = Integer.parseInt((String) getTablaJardineros().getValueAt(filaSeleccionada, 0)); 
                this.jardinero_id = id;
                getCalendar().setEnabled(true);
            }
        }
	}
	
	private void mostrarInstalacionesDisponibles() {
		
	}

	private JTable getTablaInstalaciones() {
		if (tablaInstalaciones == null) {
			tablaInstalaciones = new JTable();
			tablaInstalaciones.setBorder(new LineBorder(new Color(0, 0, 0)));
			tablaInstalaciones.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tablaInstalaciones.setDefaultEditor(Object.class, null);
		}
		return tablaInstalaciones;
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
			pnDia2.add(getTxHorario());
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
		}
		return btConfirmar;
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
	private JTextField getTxHorario() {
		if (txHorario == null) {
			txHorario = new JTextField();
			txHorario.setFont(new Font("Arial", Font.ITALIC, 13));
			txHorario.setHorizontalAlignment(SwingConstants.CENTER);
			txHorario.setText("<Sin horario>");
			txHorario.setEditable(false);
			txHorario.setColumns(10);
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
		String horario = service.getHorarioDiario(jardinero_id, Util.deFechaAString(getCalendar().getDate()));
		
	}
}
