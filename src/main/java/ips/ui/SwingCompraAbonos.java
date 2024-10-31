package ips.ui;

import javax.swing.*;

import ips.service.EmpleadosService;
import ips.service.EntradasService;

import java.awt.*;

public class SwingCompraAbonos extends JFrame {
    
    private static final long serialVersionUID = 1L;

    private JPanel panelSesion;
    private JLabel lblNewLabel_1;
    private JLabel lblNewLabel;
    private JTextField textField;
    private JButton btnNewButton;
    
    private EntradasService serviceManager;

    public SwingCompraAbonos(EntradasService serviceManager) {
        setTitle("Gestión abonos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 833, 539);
        getContentPane().add(getPanelSesion(), BorderLayout.WEST);
    }

    private JPanel getPanelSesion() {
        if (panelSesion == null) {
            panelSesion = new JPanel(new GridBagLayout());
            panelSesion.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Espaciado alrededor
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(10, 0, 10, 0); // Margen entre componentes
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.anchor = GridBagConstraints.WEST;

            panelSesion.add(getLblNewLabel_1(), gbc);
            
            gbc.gridy++;
            panelSesion.add(getLblNewLabel(), gbc);
            
            gbc.gridy++;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            panelSesion.add(getTextField(), gbc);

            gbc.gridy++;
            gbc.fill = GridBagConstraints.NONE;
            panelSesion.add(getBtnNewButton(), gbc);
        }
        return panelSesion;
    }

    private JLabel getLblNewLabel_1() {
        if (lblNewLabel_1 == null) {
            lblNewLabel_1 = new JLabel("Inicie sesión para obtener los datos de su abono o para comprar uno asignado a este DNI");
        }
        return lblNewLabel_1;
    }

    private JLabel getLblNewLabel() {
        if (lblNewLabel == null) {
            lblNewLabel = new JLabel("Introduzca su DNI: ");
        }
        return lblNewLabel;
    }

    private JTextField getTextField() {
        if (textField == null) {
            textField = new JTextField(10);
        }
        return textField;
    }

    private JButton getBtnNewButton() {
        if (btnNewButton == null) {
            btnNewButton = new JButton("Inicia sesión");
        }
        return btnNewButton;
    }
}
