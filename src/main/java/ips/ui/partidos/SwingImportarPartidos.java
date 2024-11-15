package ips.ui.partidos;

import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class SwingImportarPartidos extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel pnTitulo;
	private JPanel pnImportar;
	private JPanel pnBotonera;
	private JLabel lbFormatos;
	private JLabel lbSelecciona;
	private JTextField txArchivo;
	private JButton btAbrir;
	private JButton btImportar;
	private JButton btCancelar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			@Override
			public void run() {
				try {
					SwingImportarPartidos frame = new SwingImportarPartidos();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public SwingImportarPartidos() {
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosed(WindowEvent e) {
				salir();
			}
		});
		setTitle("Innovazione Progretti Sportiva España : Importar partidos");
		setIconImage(Toolkit.getDefaultToolkit().getImage(SwingImportarPartidos.class.getResource("/ips/img/logo.png")));
		setModal(true);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 719, 384);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(3, 0, 0, 0));
		contentPane.add(getPnTitulo());
		contentPane.add(getPnImportar());
		contentPane.add(getPnBotonera());
	}

	private JPanel getPnTitulo() {
		if (pnTitulo == null) {
			pnTitulo = new JPanel();
			pnTitulo.setLayout(new GridLayout(2, 0, 0, 0));
			pnTitulo.add(getLbSelecciona());
			pnTitulo.add(getLbFormatos());
		}
		return pnTitulo;
	}
	private JPanel getPnImportar() {
		if (pnImportar == null) {
			pnImportar = new JPanel();
			FlowLayout flowLayout = (FlowLayout) pnImportar.getLayout();
			flowLayout.setVgap(35);
			pnImportar.add(getTxArchivo());
			pnImportar.add(getBtAbrir());
		}
		return pnImportar;
	}
	private JPanel getPnBotonera() {
		if (pnBotonera == null) {
			pnBotonera = new JPanel();
			FlowLayout flowLayout = (FlowLayout) pnBotonera.getLayout();
			flowLayout.setVgap(20);
			pnBotonera.add(getBtImportar());
			pnBotonera.add(getBtCancelar());
		}
		return pnBotonera;
	}
	private JLabel getLbFormatos() {
		if (lbFormatos == null) {
			lbFormatos = new JLabel("(Formatos disponibles CSV y JSON)");
			lbFormatos.setFont(new Font("Arial", Font.ITALIC, 15));
			lbFormatos.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lbFormatos;
	}
	private JLabel getLbSelecciona() {
		if (lbSelecciona == null) {
			lbSelecciona = new JLabel("Seleccione el archivo");
			lbSelecciona.setFont(new Font("Arial", Font.BOLD, 25));
			lbSelecciona.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lbSelecciona;
	}
	private JTextField getTxArchivo() {
		if (txArchivo == null) {
			txArchivo = new JTextField();
			txArchivo.setEditable(false);
			txArchivo.setColumns(10);
		}
		return txArchivo;
	}
	private JButton getBtAbrir() {
		if (btAbrir == null) {
			btAbrir = new JButton("Abrir");
		}
		return btAbrir;
	}
	private JButton getBtImportar() {
		if (btImportar == null) {
			btImportar = new JButton("Importar");
			btImportar.setEnabled(false);
		}
		return btImportar;
	}
	private JButton getBtCancelar() {
		if (btCancelar == null) {
			btCancelar = new JButton("Cancelar");
			btCancelar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					salir();
				}
			});
		}
		return btCancelar;
	}
	
	/**
	 * Cierra la ventana para volver a la principal
	 */
	private void salir() {
		int value = JOptionPane.showConfirmDialog(contentPane, "¿Está seguro de salir?\nVolverá al menú principal");
		if (value == JOptionPane.OK_OPTION)
			dispose();
	}

}
