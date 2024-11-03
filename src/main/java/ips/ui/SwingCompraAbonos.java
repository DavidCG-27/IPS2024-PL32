package ips.ui;

import javax.swing.*;

import ips.service.EmpleadosService;
import ips.service.EntradasService;

import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class SwingCompraAbonos extends JFrame {
    
    private static final long serialVersionUID = 1L;

    private JPanel panelSesion;
    private JLabel lbltexto;
    private JLabel lblDni;
    private JTextField textField;
    private JButton btnSesion;
    
    private EntradasService serviceManager;

    public SwingCompraAbonos(EntradasService serviceManager) {
    	this.serviceManager =serviceManager;
        setTitle("Gestión abonos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 833, 539);
        getContentPane().add(getPanelSesion(), BorderLayout.WEST);
    }

    private JPanel getPanelSesion() {
        if (panelSesion == null) {
            panelSesion = new JPanel();
            panelSesion.setLayout(new BoxLayout(panelSesion, BoxLayout.Y_AXIS));
            panelSesion.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); 

            
            panelSesion.add(getLbltexto());
            panelSesion.add(getLblDni());
            panelSesion.add(getTextField());
            panelSesion.add(getBtnSesion());
        }
        return panelSesion;
    }



    private JLabel getLbltexto() {
        if (lbltexto == null) {
            lbltexto = new JLabel("Inicie sesión para obtener los datos de su abono o para comprar uno asignado a este DNI");
        }
        return lbltexto;
    }

    private JLabel getLblDni() {
        if (lblDni == null) {
            lblDni = new JLabel("Introduzca su DNI: ");
        }
        return lblDni;
    }

    private JTextField getTextField() {
        if (textField == null) {
            textField = new JTextField(10);
            textField.addActionListener(new ActionListener() {
            	public void actionPerformed(ActionEvent e) {
            		if(!textField.getText().isBlank()) {
            			serviceManager.setSelectedDni(textField.getText());
            		}
            	}
            });
        }
        return textField;
    }

    private JButton getBtnSesion() {
        if (btnSesion == null) {
            btnSesion = new JButton("Inicia sesión");
            btnSesion.addActionListener(new ActionListener() {
            	public void actionPerformed(ActionEvent e) {
            		serviceManager.setSelectedDni(getTextField().getText());
            		SwingNuevoAbono sna = new SwingNuevoAbono(serviceManager);
            		sna.setVisible(true);
            	}
            });
        }
        return btnSesion;
    }
}
