package ips.ui;

import java.awt.Toolkit;
import java.util.List;

import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import ips.model.Merchandising;

public class SwingFactura extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private List<Merchandising> listMerch;

	/**
	 * Create the frame.
	 */
	public SwingFactura(List<Merchandising> listaMerch) {
		setIconImage(Toolkit.getDefaultToolkit().getImage(SwingFactura.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva - Generar facturas");
		this.listMerch = listaMerch;
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 683, 409);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
	}

}
