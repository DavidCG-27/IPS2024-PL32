package ips.ui.sesion;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import ips.service.CredencialesService;

public class SwingInicio extends JDialog {

    private static final long serialVersionUID = 1L;
    private final JPanel contentPanel = new JPanel();
    private JPanel panelEmpresa;
    private JPanel panelPaneles;
    private JPanel panelPortada;
    private JPanel panelDatos;
    private JButton btnLogIn;
    private JButton btnNotLog;
    private JLabel lblIcono;
    private JLabel lblEmpresa;
    private CardLayout layout;
    private JLabel lblNombreUsuario;
    private JTextField txtNombreUsuario;
    private JLabel lblContrasena;
    private JPasswordField txtContrasena; 
    private JButton btnAtras;
    private JButton btnIniciarSesion;
    private CredencialesService service = new CredencialesService();

    public void run() {
        try {
            SwingInicio dialog = new SwingInicio();
            dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            dialog.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        } 
    }

    public SwingInicio() {
        setBounds(100, 100, 450, 300);
        getContentPane().setLayout(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(new BorderLayout(0, 0));
        contentPanel.add(getPanelEmpresa(), BorderLayout.NORTH);
        contentPanel.add(getPanelPaneles(), BorderLayout.CENTER);
        setIconImage(
                Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
        setTitle("Innovazione Progretti Sportiva España");
        contentPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        setLocationRelativeTo(null); 
    }
    
    /////////////////////////////////////////////////////////////////
    private void iniciarSesion() {
    	String nombreUsuario = getTxtNombreUsuario().getText().trim();
        String contrasena = new String(getTxtContrasena().getPassword()).trim(); 
        service.inicioSesion(nombreUsuario, contrasena);
    	if(service.getUsuarioActual()!=null) {
    		procesar(service.getUsuarioActual().getRol());
    	}
    	else {
            JOptionPane.showMessageDialog(SwingInicio.this, "Este usuario no esta registrado.\nCompruebe la informacion introducida", "Error", JOptionPane.ERROR_MESSAGE);
    	}
    }
    
    private void procesar(String rol) {
        switch (rol) {
            case "administrador":
            	new SwingVentanaAministrador().run();
        		this.dispose();
                break;
            case "gerente":
                // Acción para el rol de gerente
                System.out.println("Acción de gerente");
                break;
            case "director deportivo":
                // Acción para el rol de director deportivo
                System.out.println("Acción de director deportivo");
                break;
            case "medico":
                // Acción para el rol de médico
                System.out.println("Acción de médico");
                break;
            case "accionista":
                // Acción para el rol de accionista
                System.out.println("Acción de accionista");
                break;
            case "vendedor":
                // Acción para el rol de vendedor
                System.out.println("Acción de vendedor");
                break;
            case "entrenador":
                // Acción para el rol de entrenador
                System.out.println("Acción de entrenador");
                break;
            case "director comunicaciones":
                // Acción para el rol de director de comunicaciones
                System.out.println("Acción de director de comunicaciones");
                break;
            case "gestor instalaciones":
                // Acción para el rol de gestor de instalaciones
                System.out.println("Acción de gestor de instalaciones");
                break;
            default:
            	new SwingVentanaSinUsuario().run();
        		this.dispose();
                break;
        }
    }

    /////////////////////////////////////////////////////////////////

    private JPanel getPanelEmpresa() {
        if (panelEmpresa == null) {
            panelEmpresa = new JPanel();
            panelEmpresa.setBackground(Color.WHITE);
            panelEmpresa.setLayout(new BoxLayout(panelEmpresa, BoxLayout.X_AXIS));
            panelEmpresa.add(getLblIcono());
            panelEmpresa.add(getLblEmpresa());
        }
        return panelEmpresa;
    }

    private JPanel getPanelPaneles() {
        if (panelPaneles == null) {
            panelPaneles = new JPanel();
            panelPaneles.setBackground(Color.WHITE);

            layout = new CardLayout();
            panelPaneles.setLayout(layout);

            panelPaneles.add(getPanelPortada(), "portada");
            panelPaneles.add(getPanelDatos(), "datos");
        }
        return panelPaneles;
    }

    private JPanel getPanelPortada() {
        if (panelPortada == null) {
            panelPortada = new JPanel();
            panelPortada.setBackground(Color.WHITE);
            panelPortada.setLayout(new GridBagLayout());
            GridBagConstraints gbcLogin = new GridBagConstraints();
            gbcLogin.fill = GridBagConstraints.BOTH;
            gbcLogin.insets = new Insets(10, 10, 10, 10);
            gbcLogin.gridx = 0;
            gbcLogin.gridy = 0;
            gbcLogin.anchor = GridBagConstraints.CENTER;
            panelPortada.add(getBtnLogIn(), gbcLogin);
            GridBagConstraints gbcNotLog = new GridBagConstraints();
            gbcNotLog.fill = GridBagConstraints.BOTH;
            gbcNotLog.insets = new Insets(10, 10, 10, 10);
            gbcNotLog.gridx = 0;
            gbcNotLog.gridy = 1;
            gbcNotLog.anchor = GridBagConstraints.CENTER;
            panelPortada.add(getBtnNotLog(), gbcNotLog);
        }
        return panelPortada;
    }

    private JPanel getPanelDatos() {
        if (panelDatos == null) {
            panelDatos = new JPanel();
            panelDatos.setBackground(Color.WHITE);
            panelDatos.setLayout(new GridBagLayout());

            GridBagConstraints gbcLblUsuario = new GridBagConstraints();
            gbcLblUsuario.insets = new Insets(5, 5, 5, 5); 
            gbcLblUsuario.fill = GridBagConstraints.BOTH;
            gbcLblUsuario.gridx = 0;
            gbcLblUsuario.gridy = 0;
            panelDatos.add(getLblNombreUsuario(), gbcLblUsuario);

            GridBagConstraints gbcTxtUsuario = new GridBagConstraints();
            gbcTxtUsuario.fill = GridBagConstraints.BOTH;
            gbcTxtUsuario.insets = new Insets(5, 5, 10, 5); 
            gbcTxtUsuario.gridx = 1;
            panelDatos.add(getTxtNombreUsuario(), gbcTxtUsuario);

            GridBagConstraints gbcLblContrasena = new GridBagConstraints();
            gbcLblContrasena.fill = GridBagConstraints.VERTICAL;
            gbcLblContrasena.insets = new Insets(5, 5, 5, 5); 
            gbcLblContrasena.gridx = 0;
            gbcLblContrasena.gridy = 1;
            panelDatos.add(getLblContrasena(), gbcLblContrasena);

            GridBagConstraints gbcTxtContrasena = new GridBagConstraints();
            gbcTxtContrasena.fill = GridBagConstraints.VERTICAL;
            gbcTxtContrasena.insets = new Insets(5, 5, 10, 5);
            gbcTxtContrasena.gridx = 1;
            panelDatos.add(getTxtContrasena(), gbcTxtContrasena);

            GridBagConstraints gbcBtnAtras = new GridBagConstraints();
            gbcBtnAtras.fill = GridBagConstraints.BOTH;
            gbcBtnAtras.insets = new Insets(10, 5, 5, 5); 
            gbcBtnAtras.gridx = 0;
            gbcBtnAtras.gridy = 2;
            panelDatos.add(getBtnAtras(), gbcBtnAtras);

            GridBagConstraints gbcBtnIniciar = new GridBagConstraints();
            gbcBtnIniciar.fill = GridBagConstraints.BOTH;
            gbcBtnIniciar.insets = new Insets(10, 5, 5, 5); 
            gbcBtnIniciar.gridx = 1;
            panelDatos.add(getBtnIniciarSesion(), gbcBtnIniciar);
        }
        return panelDatos;
    }

    private JButton getBtnLogIn() {
        if (btnLogIn == null) {
            btnLogIn = new JButton("Iniciar Sesion");
            btnLogIn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    layout.show(panelPaneles, "datos");
                    getTxtContrasena().setText("");
                    getTxtNombreUsuario().setText("");
                }
            });
            btnLogIn.setToolTipText("Inicia sesión en la aplicación para disponer de tus funciones reservadas.");
        }
        return btnLogIn;
    }

    private JButton getBtnNotLog() {
        if (btnNotLog == null) {
            btnNotLog = new JButton("Entrar sin iniciar sesion");
            btnNotLog.addActionListener(new ActionListener() {
            	@Override
				public void actionPerformed(ActionEvent e) {
            		procesar("no-rol");
            	}
            });
            btnNotLog.setToolTipText("No inicies sesion y disfruta de las funciones comunes de la aplicacion.");
        }
        return btnNotLog;
    }

    private JLabel getLblIcono() {
        if (lblIcono == null) {
            lblIcono = new JLabel("");
            lblIcono.setToolTipText("Icono con derechos reservados");
            lblIcono.setIcon(new ImageIcon(SwingInicio.class.getResource("/ips/img/logoPqn.png")));
            lblIcono.setBorder(new EmptyBorder(0, 0, 0, 10));
        }
        return lblIcono;
    }

    private JLabel getLblEmpresa() {
        if (lblEmpresa == null) {
            lblEmpresa = new JLabel("Innovazione Progretti Sportiva");
            lblEmpresa.setFont(new Font("Arial Black", Font.BOLD, 17));
        }
        return lblEmpresa;
    }

    private JLabel getLblNombreUsuario() {
        if (lblNombreUsuario == null) {
            lblNombreUsuario = new JLabel("Nombre de usuario:");
            lblNombreUsuario.setLabelFor(getTxtNombreUsuario());
        }
        return lblNombreUsuario;
    }

    private JTextField getTxtNombreUsuario() {
        if (txtNombreUsuario == null) {
            txtNombreUsuario = new JTextField();
            txtNombreUsuario.setColumns(10);
        }
        return txtNombreUsuario;
    }

    private JLabel getLblContrasena() {
        if (lblContrasena == null) {
            lblContrasena = new JLabel("Contraseña");
            lblContrasena.setLabelFor(getTxtContrasena());
        }
        return lblContrasena;
    }

    private JPasswordField getTxtContrasena() { 
        if (txtContrasena == null) {
            txtContrasena = new JPasswordField();
            txtContrasena.setColumns(10);
        }
        return txtContrasena;
    }

    private JButton getBtnAtras() {
        if (btnAtras == null) {
            btnAtras = new JButton("Atrás");
            btnAtras.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    layout.show(panelPaneles, "portada");
                }
            });
        }
        return btnAtras;
    }

    private JButton getBtnIniciarSesion() {
        if (btnIniciarSesion == null) {
            btnIniciarSesion = new JButton("Iniciar sesión");
            btnIniciarSesion.addActionListener(new ActionListener() {
                @Override
				public void actionPerformed(ActionEvent e) {
                    String nombreUsuario = getTxtNombreUsuario().getText().trim();
                    String contrasena = new String(getTxtContrasena().getPassword()).trim(); 
                    if(nombreUsuario.isEmpty() && contrasena.isEmpty()) {
                        JOptionPane.showMessageDialog(SwingInicio.this, "Debes rellenar la informacion para iniciar sesion.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                    else if (nombreUsuario.isEmpty()) {
                        JOptionPane.showMessageDialog(SwingInicio.this, "El campo de nombre de usuario no puede estar vacío.", "Error", JOptionPane.ERROR_MESSAGE);
                    } else if (contrasena.isEmpty()) {
                        JOptionPane.showMessageDialog(SwingInicio.this, "El campo de contraseña no puede estar vacío.", "Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                    	iniciarSesion();
                    }
                }
            });
        }
        return btnIniciarSesion;
    }

}