
package ips.ui;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import ips.service.IPSPL3EQ2;
import javax.swing.JDialog;
import java.awt.CardLayout;
import java.util.Date;
import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Color;
import javax.swing.border.LineBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.awt.event.ActionEvent;
import javax.swing.BoxLayout;
import javax.swing.UIManager;
import com.toedter.calendar.JDateChooser;
import net.miginfocom.swing.MigLayout;
import com.jgoodies.forms.layout.FormLayout;
import com.jgoodies.forms.layout.ColumnSpec;
import com.jgoodies.forms.layout.FormSpecs;
import com.jgoodies.forms.layout.RowSpec;
import java.awt.GridLayout;
import javax.swing.JTextField;

public class SwingGestionarInstalaciones extends JDialog {

	/**
	 * 
	 */
	private IPSPL3EQ2 service;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private CardLayout layout;
	private JPanel panelPrincipal;
	private JScrollPane panelTabla;
	private JTable table;
	private JPanel panelDatos;
	private JPanel panelCabecera;
	private JLabel lblHorariosRegistrados;
	private JButton btnNewButton;
	private JPanel panelDatosReservante;
	private JButton btnNewButton_1;
	private JDateChooser dcFechaInicio;
	private JLabel lblSelecionarDiaReserva;
	private JTextField textField;

	/**
	 * Create the frame.
	 * 
	 * @param serviceManager
	 */
	public SwingGestionarInstalaciones(IPSPL3EQ2 serviceManager) {
		this.service = serviceManager;
		setBounds(100, 100, 1000, 350);
		setMinimumSize(new Dimension(1100, 300));
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		this.setModal(true);

		this.layout = new CardLayout(0, 0);
		contentPane.setLayout(layout);
		contentPane.add(getPanelPrincipal(), "panelPrincipal");
		mostrarHorarios();
	}

//	/**
//	 * Retorna true si esta vacio o blanco el string pasado como parámetro
//	 * 
//	 * @param value String a comprobar
//	 * @return true si lo cumple
//	 */
//	private boolean vacioOBlanco(String value) {
//		return value.isBlank() || value.isEmpty();
//	}
	
	private JPanel getPanelPrincipal() {
		if (panelPrincipal == null) {
			panelPrincipal = new JPanel();
			panelPrincipal.setBackground(Color.WHITE);
			panelPrincipal.setLayout(new BorderLayout(0, 0));
			panelPrincipal.add(getPanelTabla(), BorderLayout.WEST);
			panelPrincipal.add(getPanelDatos(), BorderLayout.CENTER);
			panelPrincipal.add(getPanelCabecera(), BorderLayout.NORTH);
			panelPrincipal.add(getPanelDatosReservante(), BorderLayout.EAST);
		}
		return panelPrincipal;
	}
	private JScrollPane getPanelTabla() {
		if (panelTabla == null) {
			panelTabla = new JScrollPane();
			panelTabla.setBorder(new LineBorder(new Color(0, 0, 0)));
			panelTabla.setViewportView(getTable());
		}
		return panelTabla;
	}
	private JTable getTable() {
		if (table == null) {
			table = new JTable();
			table.setBackground(Color.WHITE);
			table.getTableHeader().setReorderingAllowed(false);
			table.setDefaultEditor(Object.class, null);
		}
		return table;
	}
	
	private void mostrarHorarios() {
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] {"Hora inicio", "Hora final", "Dia","Equipo", "Instalacion"};
		for(String col : columnas) {
			model.addColumn(col);
		}		
		List<String[]> horarios = service.getHorariosInstalaciones();
		for(String[] horario : horarios)
			model.addRow(horario);
		getTable().setModel(model);	
	}
	private JPanel getPanelDatos() {
	    if (panelDatos == null) {
	        panelDatos = new JPanel();
	        panelDatos.setBorder(UIManager.getBorder("ScrollPane.border"));
	        panelDatos.setBackground(Color.WHITE);
	        // Modificando el layout para que ocupe todo el panel
	        panelDatos.setLayout(
					new MigLayout("", "[grow][][][grow]", "[][][grow][][][][][][][][][][][][][][][][][][][][][]"));
	         panelDatos.add(getLblSelecionarDiaReserva(), "cell 1 3");
	         panelDatos.add(getDcFechaInicio(), "cell 2 3,grow");
	         panelDatos.add(getTextField(), "cell 3 3,growx");
	         panelDatos.add(getBtnNewButton(), "cell 3 23");
	    }
	    return panelDatos;
	}

	private JPanel getPanelCabecera() {
		if (panelCabecera == null) {
			panelCabecera = new JPanel();
			panelCabecera.setBackground(Color.WHITE);
			panelCabecera.setLayout(new BorderLayout(0, 0));
			panelCabecera.add(getLblHorariosRegistrados(), BorderLayout.WEST);
		}
		return panelCabecera;
	}
	private JLabel getLblHorariosRegistrados() {
		if (lblHorariosRegistrados == null) {
			lblHorariosRegistrados = new JLabel("Horarios registrados:");
			lblHorariosRegistrados.setLabelFor(getTable());
			lblHorariosRegistrados.setFont(new Font("Arial Black", Font.BOLD, 12));
			lblHorariosRegistrados.setBackground(Color.WHITE);
		}
		return lblHorariosRegistrados;
	}
	private JButton getBtnNewButton() {
		if (btnNewButton == null) {
			btnNewButton = new JButton("Comprobar y añadir horario");
			btnNewButton.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					getPanelDatosReservante().setVisible(true);
				}
			});
		}
		return btnNewButton;
	}
	private JPanel getPanelDatosReservante() {
		if (panelDatosReservante == null) {
			panelDatosReservante = new JPanel();
			panelDatosReservante.setBackground(Color.WHITE);
			panelDatosReservante.setLayout(new BoxLayout(panelDatosReservante, BoxLayout.X_AXIS));
			panelDatosReservante.add(getBtnNewButton_1());
			panelDatosReservante.setVisible(false);
		}
		return panelDatosReservante;
	}
	private JButton getBtnNewButton_1() {
		if (btnNewButton_1 == null) {
			btnNewButton_1 = new JButton("New button");
		}
		return btnNewButton_1;
	}
	private JDateChooser getDcFechaInicio() {
		if (dcFechaInicio == null) {
			dcFechaInicio = new JDateChooser();
			dcFechaInicio.addPropertyChangeListener("date", evt -> {
	            Date selectedDate = dcFechaInicio.getDate();
	            if (selectedDate != null) {
	                String datosDelDia = obtenerDatosDelDia(selectedDate);
	                getTextField().setText(datosDelDia);
	            }
	        });

		}
		return dcFechaInicio;
	}
	
	private String obtenerDatosDelDia(Date fecha) {
	    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	    return sdf.format(fecha);
	}

	private JLabel getLblSelecionarDiaReserva() {
		if (lblSelecionarDiaReserva == null) {
			lblSelecionarDiaReserva = new JLabel("Seleciona el dia de la reserva");
			lblSelecionarDiaReserva.setLabelFor(getDcFechaInicio());
		}
		return lblSelecionarDiaReserva;
	}
	private JTextField getTextField() {
		if (textField == null) {
			textField = new JTextField();
			textField.setColumns(10);
		}
		return textField;
	}
}
