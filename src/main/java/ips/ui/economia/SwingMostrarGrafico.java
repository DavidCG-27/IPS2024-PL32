package ips.ui.economia;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import ips.model.Factura;
import ips.service.EconomiaService;

import java.awt.*;
import java.util.List;

public class SwingMostrarGrafico extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JPanel panelSuperior;
    private GraficaPanel graficaPanel;
    private JComboBox<Integer> selectorAno;
    private JComboBox<String> selectorMes;
    
    private EconomiaService service;

 

    public SwingMostrarGrafico(EconomiaService service) {
    	this.service = service;
        setTitle("Gráfico");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(new BorderLayout(0, 20));
        setContentPane(contentPane);
    }

    /**
     * Inicializa el panel superior con los selectores (lazy loading).
     */
    private JPanel getPanelSuperior() {
        if (panelSuperior == null) {
            panelSuperior = new JPanel();

            // Crear selectores
            selectorAno = new JComboBox<>(service.getFacturas().stream()
                    .map(f -> Integer.parseInt(f.getFecha().split("-")[0]))
                    .distinct()
                    .toArray(Integer[]::new));

            selectorMes = new JComboBox<>(new String[]{"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", 
                                                        "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"});

            panelSuperior.add(new JLabel("Año:"));
            panelSuperior.add(selectorAno);
            panelSuperior.add(new JLabel("Mes:"));
            panelSuperior.add(selectorMes);

            selectorAno.addActionListener(e -> actualizarGrafica());
            selectorMes.addActionListener(e -> actualizarGrafica());
        }
        return panelSuperior;
    }

    /**
     * Inicializa el panel de la gráfica (lazy loading).
     */
    private GraficaPanel getGraficaPanel() {
        if (graficaPanel == null) {
            graficaPanel = new GraficaPanel(service.getFacturas());
        }
        return graficaPanel;
    }

    /**
     * Método para actualizar los datos de la gráfica.
     */
    private void actualizarGrafica() {
        if (selectorAno != null && selectorMes != null) {
            int anoSeleccionado = (int) selectorAno.getSelectedItem();
            int mesSeleccionado = selectorMes.getSelectedIndex() + 1; // Meses empiezan en 0
            getGraficaPanel().actualizarDatos(anoSeleccionado, mesSeleccionado);
        }
    }

    /**
     * Método público para inicializar la vista.
     */
    public void inicializarVista() {
        contentPane.add(getPanelSuperior(), BorderLayout.NORTH);
        contentPane.add(getGraficaPanel(), BorderLayout.CENTER);
    }

    /**
     * Clase interna para manejar la gráfica.
     */
    private static class GraficaPanel extends JPanel {
        private List<Factura> facturas;
        private List<Factura> facturasFiltradas;

        public GraficaPanel(List<Factura> facturas) {
            this.facturas = facturas;
            this.facturasFiltradas = new java.util.ArrayList<>();
        }

        public void actualizarDatos(int ano, int mes) {
            facturasFiltradas = facturas.stream()
                    .filter(f -> {
                        String[] fechaPartes = f.getFecha().split("-");
                        int anoFactura = Integer.parseInt(fechaPartes[0]);
                        int mesFactura = Integer.parseInt(fechaPartes[1]);
                        return anoFactura == ano && mesFactura == mes;
                    })
                    .collect(java.util.stream.Collectors.toList());
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            if (facturasFiltradas.isEmpty()) {
                g.drawString("No hay datos para mostrar.", getWidth() / 2 - 50, getHeight() / 2);
                return;
            }

            Graphics2D g2 = (Graphics2D) g;
            int padding = 50;
            int anchoGrafica = getWidth() - 2 * padding;
            int altoGrafica = getHeight() - 2 * padding;

            // Dibujar ejes
            g2.drawLine(padding, getHeight() - padding, getWidth() - padding, getHeight() - padding); // Eje X
            g2.drawLine(padding, getHeight() - padding, padding, padding); // Eje Y

            // Agrupar por día y concepto
            java.util.Map<Integer, java.util.Map<Factura.Concepto, Double>> datosAgrupados = facturasFiltradas.stream()
                    .collect(java.util.stream.Collectors.groupingBy(
                            f -> Integer.parseInt(f.getFecha().split("-")[2]), // Día
                            java.util.stream.Collectors.groupingBy(
                                    Factura::getConcepto,
                                    java.util.stream.Collectors.summingDouble(Factura::getImporte)
                            )
                    ));

            // Escalado
            double maxImporte = datosAgrupados.values().stream()
                    .flatMap(m -> m.values().stream())
                    .max(Double::compareTo)
                    .orElse(1.0);

            int dias = 31; // Suponemos máximo días del mes
            int anchoBarra = anchoGrafica / (dias * Factura.Concepto.values().length);

            // Dibujar barras por concepto y día
            int x = padding;
            for (int dia = 1; dia <= dias; dia++) {
                java.util.Map<Factura.Concepto, Double> conceptosDia = datosAgrupados.getOrDefault(dia, new java.util.HashMap<>());

                for (Factura.Concepto concepto : Factura.Concepto.values()) {
                    double importe = conceptosDia.getOrDefault(concepto, 0.0);
                    int alturaBarra = (int) ((importe / maxImporte) * altoGrafica);

                    g2.setColor(getColorPorConcepto(concepto));
                    g2.fillRect(x, getHeight() - padding - alturaBarra, anchoBarra, alturaBarra);

                    x += anchoBarra;
                }
            }
        }

        private Color getColorPorConcepto(Factura.Concepto concepto) {
            switch (concepto) {
                case MERCHANDISING: return Color.BLUE;
                case ENTRADA: return Color.RED;
                case INSTALACION: return Color.GREEN;
                case ACCIONES: return Color.ORANGE;
                case TRASPASO: return Color.MAGENTA;
                case FICHAJE: return Color.CYAN;
                case ABONO: return Color.YELLOW;
                case SUPLEMENTO: return Color.PINK;
                default: return Color.GRAY;
            }
        }
    }
}
