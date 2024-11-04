package ips.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import ips.model.Accionista;
import ips.service.AccionesService;
import ips.service.UsuariosService;

public class SwingLogin extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel panel;
	private JLabel lblActivistas;
	private JPanel panelCentral;
	private JPanel panel_1;
	private JPanel panel_2;
	private JPanel panel_4;
	private JButton btAceptar;
	private JButton btnCancelar;
	private JPanel panel_3;
	private JPanel panel_5;
	private JPanel panel_6;
	private JPanel panel_7;
	private JLabel lblId;
	private JTextField tfId;
	private AccionesService service;
	private UsuariosService login;



	/**
	 * Create the frame.
	 * @param contentPane2 
	 */
	public SwingLogin(UsuariosService login, AccionesService accionesService) {
		this.login = login;
		this.service = accionesService;
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 327, 256);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setLocationRelativeTo(null);
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.add(getPanel(), BorderLayout.NORTH);
		contentPane.add(getPanelCentral(), BorderLayout.CENTER);
		contentPane.add(getPanel_2(), BorderLayout.SOUTH);
	}
	
	private JPanel getPanel() {
		if (panel == null) {
			panel = new JPanel();
			panel.add(getLblActivistas());
		}
		return panel;
	}
	private JLabel getLblActivistas() {
		if (lblActivistas == null) {
			lblActivistas = new JLabel("Accionistas");
			lblActivistas.setFont(new Font("Tahoma", Font.PLAIN, 18));
		}
		return lblActivistas;
	}
	private JPanel getPanelCentral() {
		if (panelCentral == null) {
			panelCentral = new JPanel();
			panelCentral.setLayout(new GridLayout(0, 3, 0, 0));
			panelCentral.add(getPanel_1());
			panelCentral.add(getPanel_4());
		}
		return panelCentral;
	}
	private JPanel getPanel_1() {
		if (panel_1 == null) {
			panel_1 = new JPanel();
			panel_1.setLayout(new GridLayout(3, 1, 0, 0));
			panel_1.add(getPanel_3());
			panel_1.add(getPanel_7());
		}
		return panel_1;
	}
	private JPanel getPanel_2() {
		if (panel_2 == null) {
			panel_2 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_2.getLayout();
			flowLayout.setHgap(10);
			flowLayout.setAlignment(FlowLayout.RIGHT);
			panel_2.add(getBtAceptar());
			panel_2.add(getBtnCancelar());
		}
		return panel_2;
	}
	private JPanel getPanel_4() {
		if (panel_4 == null) {
			panel_4 = new JPanel();
			panel_4.setLayout(new GridLayout(3, 1, 0, 0));
			panel_4.add(getPanel_5());
			panel_4.add(getPanel_6());
		}
		return panel_4;
	}
	private JButton getBtAceptar() {
		if (btAceptar == null) {
			btAceptar = new JButton("Aceptar");
			btAceptar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					String id = getTfId().getText(); 
					if (comprobarCampo(id)) {
						Accionista accionista = login.logIn(Integer.parseInt(id));
						if (accionista != null && accionista.getId() != -1) {
							if (accionista.getEstado() == 0) {
								service.setAccionista(accionista);
								cambiarVentana();
								dispose();
							} else {
								JOptionPane.showMessageDialog(null, "Han comprado tus acciones. "
										+ "No formas parte de los accionistas \n"
										+ "espera hasta la siguiente campaña para comprar acciones", "Error", JOptionPane.ERROR_MESSAGE);
							}
						} else {
							JOptionPane.showMessageDialog(null, "Usuario no encontrado", "Error", JOptionPane.ERROR_MESSAGE);
						}
					} else {
						JOptionPane.showMessageDialog(null, "Introduzca correctamente el campo", "Error", JOptionPane.ERROR_MESSAGE);
					}
				}
			});
			btAceptar.setBackground(Color.GREEN);
		}
		return btAceptar;
	}
	
	public boolean comprobarCampo(String cadena) {
		return !cadena.isBlank() && cadena.matches("\\d+");
	}

	private void cambiarVentana() {
		SwingComprarAcciones sa = new SwingComprarAcciones(service);
		sa.setVisible(true);
	}
	
	private JButton getBtnCancelar() {
		if (btnCancelar == null) {
			btnCancelar = new JButton("Cancelar");
			btnCancelar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					dispose();
				}
			});
			btnCancelar.setBackground(Color.RED);
		}
		return btnCancelar;
	}
	private JPanel getPanel_3() {
		if (panel_3 == null) {
			panel_3 = new JPanel();
		}
		return panel_3;
	}
	private JPanel getPanel_5() {
		if (panel_5 == null) {
			panel_5 = new JPanel();
		}
		return panel_5;
	}
	private JPanel getPanel_6() {
		if (panel_6 == null) {
			panel_6 = new JPanel();
			panel_6.add(getTfId());
		}
		return panel_6;
	}
	private JPanel getPanel_7() {
		if (panel_7 == null) {
			panel_7 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_7.getLayout();
			flowLayout.setAlignment(FlowLayout.RIGHT);
			panel_7.add(getLblId_1());
		}
		return panel_7;
	}
	private JLabel getLblId_1() {
		if (lblId == null) {
			lblId = new JLabel("ID:");
			lblId.setFont(new Font("Tahoma", Font.PLAIN, 16));
		}
		return lblId;
	}
	private JTextField getTfId() {
		if (tfId == null) {
			tfId = new JTextField();
			tfId.setColumns(10);
		}
		return tfId;
	}
}
