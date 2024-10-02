

package ips.ui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import ips.service.IPSPL3EQ2;

import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Panel;
import java.awt.GridLayout;
import javax.swing.JComboBox;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Dialog.ModalExclusionType;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class SwingCompraEntradas extends JFrame {

	private JPanel contentPane;
	private JLabel lblCompra;
	private Panel panel;
	private JComboBox cBTribuna;
	private JComboBox cBSeccion;
	private JLabel lblNewLabel;
	private JLabel lblSeccion;
	private JLabel lblNumeroDeAsientos;
	private JSpinner spinnerNumeroDeAsientos;

	private IPSPL3EQ2 serviceManage;
	private JPanel panelOpciones;
	private JButton btnCancelar;
	private JButton btnConfirmar;

	/**
	 * Create the frame.
	 */
	public SwingCompraEntradas(IPSPL3EQ2 serviceManage, SwingVentanaPrincipal vp) {
		setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
		this.serviceManage = serviceManage;
		setResizable(false);
		setAlwaysOnTop(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 876, 406);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.add(getLblCompra(), BorderLayout.NORTH);
		contentPane.add(getPanel(), BorderLayout.CENTER);
		contentPane.add(getPanelOpciones(), BorderLayout.SOUTH);
	}

	private JLabel getLblCompra() {
		if (lblCompra == null) {
			lblCompra = new JLabel("Compra de entradas");
			lblCompra.setFont(new Font("Tahoma", Font.PLAIN, 34));
			lblCompra.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lblCompra;
	}
	private Panel getPanel() {
		if (panel == null) {
			panel = new Panel();
			panel.setLayout(new GridLayout(3, 2, 0, 0));
			panel.add(getLblNewLabel());
			panel.add(getCBTribuna());
			panel.add(getLblSeccion());
			panel.add(getCBSeccion());
			panel.add(getLblNumeroDeAsientos());
			panel.add(getSpinnerNumeroDeAsientos());
		}
		return panel;
	}
	private JComboBox getCBTribuna() {
		if (cBTribuna == null) {
			cBTribuna = new JComboBox(serviceManage.getTribunas());
			cBTribuna.setSelectedIndex(0);
		}
		return cBTribuna;
	}
	private JComboBox getCBSeccion() {
		if (cBSeccion == null) {
			cBSeccion = new JComboBox(serviceManage.getSecciones());
			cBSeccion.setSelectedIndex(0);
		}
		return cBSeccion;
	}
	private JLabel getLblNewLabel() {
		if (lblNewLabel == null) {
			lblNewLabel = new JLabel("Tribuna:");
			lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 29));
			lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lblNewLabel;
	}
	private JLabel getLblSeccion() {
		if (lblSeccion == null) {
			lblSeccion = new JLabel("Sección:");
			lblSeccion.setFont(new Font("Tahoma", Font.PLAIN, 29));
			lblSeccion.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lblSeccion;
	}
	private JLabel getLblNumeroDeAsientos() {
		if (lblNumeroDeAsientos == null) {
			lblNumeroDeAsientos = new JLabel("Numero de asientos deseados:");
			lblNumeroDeAsientos.setHorizontalAlignment(SwingConstants.CENTER);
			lblNumeroDeAsientos.setFont(new Font("Tahoma", Font.PLAIN, 29));
		}
		return lblNumeroDeAsientos;
	}
	private JSpinner getSpinnerNumeroDeAsientos() {
		if (spinnerNumeroDeAsientos == null) {
			spinnerNumeroDeAsientos = new JSpinner();
			spinnerNumeroDeAsientos.setModel(new SpinnerNumberModel(1, 0, serviceManage.getMaxAsientos(), 1));
		}
		return spinnerNumeroDeAsientos;
	}
	
	private JPanel getPanelOpciones() {
		if (panelOpciones == null) {
			panelOpciones = new JPanel();
			panelOpciones.setLayout(new GridLayout(0, 2, 0, 0));
			panelOpciones.add(getBtnCancelar());
			panelOpciones.add(getBtnConfirmar());
		}
		return panelOpciones;
	}
	private JButton getBtnCancelar() {
		if (btnCancelar == null) {
			btnCancelar = new JButton("Cancelar");
			btnCancelar.setFont(new Font("Tahoma", Font.PLAIN, 17));
			btnCancelar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					dispose();
				}
			});
		}
		return btnCancelar;
	}
	private JButton getBtnConfirmar() {
		if (btnConfirmar == null) {
			btnConfirmar = new JButton("Confirmar");
			btnConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 17));
			btnConfirmar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					if(serviceManage.compraEntradas((String)getCBTribuna().getSelectedItem(),(String)getCBSeccion().getSelectedItem(),(int)getSpinnerNumeroDeAsientos().getValue())) {
						JOptionPane.showMessageDialog(getPanel(), "Entradas compradas", "Compra realizada.",JOptionPane.PLAIN_MESSAGE);
						
					}else {
						JOptionPane.showMessageDialog(getPanel(), "No hay tantos asientos contiguos disponibles en esta sección", "Compra no realizada.", JOptionPane.PLAIN_MESSAGE);
					}
					
				}
			});
		}
		return btnConfirmar;
	}
}
