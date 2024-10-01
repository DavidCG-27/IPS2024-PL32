package ips.ui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import ips.model.Merchandising;

import javax.swing.JList;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.JScrollPane;

public class SwingTienda extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblProductos;
	private JList<Merchandising> listProductos;
	private JLabel lblUnidades;
	private JSpinner spnUnidades;
	private JButton btnAnadir;
	private JButton btnEliminar;
	private JList<Merchandising> listCesta;
	private JLabel lblCesta;
	private JLabel lblPrecio;
	private JTextField tfPrecio;
	private JButton btnFinalizar;
	private JButton btnCancelar;
	private JScrollPane scrollPaneProductos;
	private JScrollPane scrollPaneCesta;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SwingTienda frame = new SwingTienda();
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
	public SwingTienda() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 863, 475);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		contentPane.add(getLblProductos());
		contentPane.add(getLblUnidades());
		contentPane.add(getSpnUnidades());
		contentPane.add(getBtnAnadir());
		contentPane.add(getBtnEliminar());
		contentPane.add(getLblCesta());
		contentPane.add(getLblPrecio());
		contentPane.add(getTfPrecio());
		contentPane.add(getBtnFinalizar());
		contentPane.add(getBtnCancelar());
		contentPane.add(getScrollPaneProductos());
		contentPane.add(getScrollPaneCesta());
	}
	private JLabel getLblProductos() {
		if (lblProductos == null) {
			lblProductos = new JLabel("Productos:");
			lblProductos.setFont(new Font("Tahoma", Font.PLAIN, 16));
			lblProductos.setBounds(66, 50, 83, 32);
		}
		return lblProductos;
	}
	private JList<Merchandising> getListProductos() {
		if (listProductos == null) {
			listProductos = new JList<Merchandising>();
		}
		return listProductos;
	}
	private JLabel getLblUnidades() {
		if (lblUnidades == null) {
			lblUnidades = new JLabel("Unidades:");
			lblUnidades.setFont(new Font("Tahoma", Font.PLAIN, 12));
			lblUnidades.setBounds(381, 146, 55, 21);
		}
		return lblUnidades;
	}
	private JSpinner getSpnUnidades() {
		if (spnUnidades == null) {
			spnUnidades = new JSpinner();
			spnUnidades.setModel(new SpinnerNumberModel(Integer.valueOf(1), Integer.valueOf(1), null, Integer.valueOf(1)));
			spnUnidades.setBounds(446, 146, 43, 20);
		}
		return spnUnidades;
	}
	private JButton getBtnAnadir() {
		if (btnAnadir == null) {
			btnAnadir = new JButton("Añadir");
			btnAnadir.setFont(new Font("Tahoma", Font.PLAIN, 12));
			btnAnadir.setBounds(381, 194, 85, 27);
		}
		return btnAnadir;
	}
	private JButton getBtnEliminar() {
		if (btnEliminar == null) {
			btnEliminar = new JButton("Eliminar");
			btnEliminar.setFont(new Font("Tahoma", Font.PLAIN, 12));
			btnEliminar.setBounds(381, 259, 85, 27);
		}
		return btnEliminar;
	}
	private JList<Merchandising> getListCesta() {
		if (listCesta == null) {
			listCesta = new JList<Merchandising>();
		}
		return listCesta;
	}
	private JLabel getLblCesta() {
		if (lblCesta == null) {
			lblCesta = new JLabel("Cesta:");
			lblCesta.setFont(new Font("Tahoma", Font.PLAIN, 16));
			lblCesta.setBounds(526, 50, 83, 32);
		}
		return lblCesta;
	}
	private JLabel getLblPrecio() {
		if (lblPrecio == null) {
			lblPrecio = new JLabel("Precio:");
			lblPrecio.setFont(new Font("Tahoma", Font.PLAIN, 24));
			lblPrecio.setBounds(66, 376, 83, 32);
		}
		return lblPrecio;
	}
	private JTextField getTfPrecio() {
		if (tfPrecio == null) {
			tfPrecio = new JTextField();
			tfPrecio.setHorizontalAlignment(SwingConstants.CENTER);
			tfPrecio.setText("0 $");
			tfPrecio.setFont(new Font("Tahoma", Font.PLAIN, 24));
			tfPrecio.setBounds(181, 381, 96, 27);
			tfPrecio.setColumns(10);
		}
		return tfPrecio;
	}
	private JButton getBtnFinalizar() {
		if (btnFinalizar == null) {
			btnFinalizar = new JButton("Finalizar");
			btnFinalizar.setFont(new Font("Tahoma", Font.PLAIN, 12));
			btnFinalizar.setBounds(634, 387, 85, 27);
		}
		return btnFinalizar;
	}
	private JButton getBtnCancelar() {
		if (btnCancelar == null) {
			btnCancelar = new JButton("Cancelar");
			btnCancelar.setFont(new Font("Tahoma", Font.PLAIN, 12));
			btnCancelar.setBounds(729, 387, 85, 27);
		}
		return btnCancelar;
	}
	private JScrollPane getScrollPaneProductos() {
		if (scrollPaneProductos == null) {
			scrollPaneProductos = new JScrollPane();
			scrollPaneProductos.setBounds(66, 104, 265, 224);
			scrollPaneProductos.setViewportView(getListProductos());
		}
		return scrollPaneProductos;
	}
	private JScrollPane getScrollPaneCesta() {
		if (scrollPaneCesta == null) {
			scrollPaneCesta = new JScrollPane();
			scrollPaneCesta.setBounds(526, 104, 265, 224);
			scrollPaneCesta.setViewportView(getListCesta());
		}
		return scrollPaneCesta;
	}
}
