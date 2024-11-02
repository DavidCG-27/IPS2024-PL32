package ips.ui.noticias;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class SwingAddNoticia extends JDialog {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextField txTitulo;
    private JTextArea txContenido;
    private JTextField txImagen;

    private JLabel lbTitulo;
    private JLabel lbContenido;
    private JLabel lbImagen;

    private JPanel pnPrincipal;
    private JPanel pnCentral;
    private JPanel pnBotonera;
    private GridBagConstraints gbc_lbTitulo;
    private ;
        GridBag gbc_1;
        private GridBagConstraints gbc_lbContenido;
        private GridBagConstraints gbc_lbImagen;
        private agConstraints gbc; gbc_2;

    public SwingAddNoticia() {
        setTitle("Añadir Noticia");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().add(getPnPrincipal());
    }

    private JPanel getPnPrincipal() {
        if (pnPrincipal == null) {
            pnPrincipal = new JPanel(new BorderLayout(10, 10));
            pnPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            pnPrincipal.add(getPnCentral(), BorderLayout.CENTER);
            pnPrincipal.add(getPnBotonera(), BorderLayout.SOUTH);
        }
        return pnPrincipal;
    }

    private JPanel getPnCentral() {
        if (pnCentral == null) {
            pnCentral = new JPanel(new GridBagLayout());
            addTitleField(pnCentral);
            addContentField(pnCentral);
            addImageField(pnCentral);
        }
        return pnCentral;
    }

    private void addTitleField(JPanel centerPanel) {
        lbTitulo = new JLabel("Título:");
        GridBagConstraints gbc;
        gbc_lbTitulo = new GridBagConstraints();
        gbc_lbTitulo.gridx = 0;
        gbc_lbTitulo.gridy = 0;
        gbc_lbTitulo.anchor = GridBagConstraints.WEST;
        centerPanel.add(lbTitulo, gbc_lbTitulo);

        gbc_txTitulo = new GridBagConstraints();
        gbc_txTitulo.gridx = 1;
        gbc_txTitulo.gridy = 0;
        gbc_txTitulo.gridwidth = 2;
        txTitulo = new JTextField(20);
        centerPanel.add(txTitulo, gbc_txTitulo);
    }

    private void addContentField(JPanel centerPanel) {
        lbContenido = new JLabel("Contenido:");
        GridBagConstraints gbc;
        gbc_lbContenido = new GridBagConstraints();
        gbc_lbContenido.gridx = 0;
        gbc_lbContenido.gridy = 1;
        gbc_lbContenido.anchor = GridBagConstraints.NORTHWEST;
        centerPanel.add(lbContenido, gbc_lbContenido);

        gbc = new GridBagConstraints(); 
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;

        txContenido = new JTextArea(10, 20);
        txContenido.setLineWrap(true);
        txContenido.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(txContenido);
        centerPanel.add(scrollPane, gbc);
    }

    private void addImageField(JPanel centerPanel) {
        lbImagen = new JLabel("Imagen:");
        GridBagConstraints gbc_txImagen;
        gbc_lbImagen = new GridBagConstraints();
        gbc_lbImagen.gridx = 0;
        gbc_lbImagen.gridy = 2;
        gbc_lbImagen.anchor = GridBagConstraints.WEST;
        centerPanel.add(lbImagen, gbc_lbImagen);

        gbc_txImagen = new GridBagConstraints(); 
        gbc_txImagen.gridx = 1;
        gbc_txImagen.gridy = 2;
        gbc_txImagen.fill = GridBagConstraints.HORIZONTAL;
        txImagen = new JTextField(15);
        centerPanel.add(txImagen, gbc_txImagen);

        JButton fileChooserButton = new JButton("");
        gbc_txImagen = new GridBagConstraints();
        gbc_txImagen.gridx = 2;
        gbc_txImagen.gridy = 2;
        centerPanel.add(fileChooserButton, gbc_txImagen);

        fileChooserButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openFileChooser();
            }
        });
    }

    private JPanel getPnBotonera() {
        if (pnBotonera == null) {
            pnBotonera = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
            JButton btAniadir = new JButton("Añadir");
            JButton btCancelar = new JButton("Cancelar");

            // Puedes añadir aquí la lógica para los botones si es necesario
            pnBotonera.add(btAniadir);
            pnBotonera.add(btCancelar);
        }
        return pnBotonera;
    }

    private void openFileChooser() {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(SwingAddNoticia.this);
        if (result == JFileChooser.APPROVE_OPTION) {
            if (fileChooser.getSelectedFile() != null) { 
                txImagen.setText(fileChooser.getSelectedFile().getAbsolutePath());
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SwingAddNoticia formulario = new SwingAddNoticia();
            formulario.setVisible(true);
        });
    }
}
