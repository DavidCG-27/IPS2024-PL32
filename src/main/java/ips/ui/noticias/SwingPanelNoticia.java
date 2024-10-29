package ips.ui.noticias;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

public class SwingPanelNoticia extends JPanel {

	private String titulo;
	private String contenido;
	private String imagen;
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel pnCentral;
	private JPanel pnTitulo;
	private JLabel lbTitulo;
	private JScrollPane scrollPane;
	private JTextArea txContenido;
	private JPanel pnImagen;
	private JLabel lbImagen;

	/**
	 * Create the panel.
	 */
	public SwingPanelNoticia(String titulo, String contenido, String imagen) {
		this.titulo = titulo;
		this.contenido = contenido;
		this.imagen = imagen;
		setBackground(Color.WHITE);
		setLayout(new BorderLayout(0, 0));
		add(getPnCentral(), BorderLayout.CENTER);
		add(getPnTitulo(), BorderLayout.NORTH);

	}

	private JPanel getPnCentral() {
		if (pnCentral == null) {
			pnCentral = new JPanel();
			pnCentral.setBackground(Color.WHITE);
			pnCentral.setLayout(new GridLayout(0, 2, 0, 0));
			pnCentral.add(getScrollPane());
			pnCentral.add(getPnImagen());
		}
		return pnCentral;
	}
	private JPanel getPnTitulo() {
		if (pnTitulo == null) {
			pnTitulo = new JPanel();
			pnTitulo.setBackground(Color.WHITE);
			pnTitulo.add(getLbTitulo());
		}
		return pnTitulo;
	}
	private JLabel getLbTitulo() {
		if (lbTitulo == null) {
			lbTitulo = new JLabel(this.titulo);
		}
		return lbTitulo;
	}

	private JScrollPane getScrollPane() {
		if (scrollPane == null) {
			scrollPane = new JScrollPane();
			scrollPane.setViewportView(getTxContenido());
		}
		return scrollPane;
	}
	private JTextArea getTxContenido() {
		if (txContenido == null) {
			txContenido = new JTextArea();
		}
		return txContenido;
	}
	private JPanel getPnImagen() {
		if (pnImagen == null) {
			pnImagen = new JPanel();
			pnImagen.setForeground(Color.WHITE);
			pnImagen.setLayout(new BorderLayout(0, 0));
			pnImagen.add(getLbImagen());
		}
		return pnImagen;
	}
	private JLabel getLbImagen() {
		if (lbImagen == null) {
			lbImagen = new JLabel("");
			if(imagen.equals("Not image"))
				lbImagen.setText("Not Image");
			else
				lbImagen.setIcon(new ImageIcon(imagen));
			lbImagen.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lbImagen;
	}
}
