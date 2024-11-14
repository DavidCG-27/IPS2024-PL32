package ips.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;

import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;

import ips.model.Merchandising;


public class FacturaGenerator {
	
	private String[] datosCliente;
	private List<Merchandising> listaProductos;
	
	public FacturaGenerator(String[] datosCliente, List<Merchandising> listaProductos) {
		if(datosCliente==null || listaProductos == null) throw new IllegalArgumentException("Arguments null");
		this.datosCliente=datosCliente;
		this.listaProductos=listaProductos;
	}
	
    public boolean generarFactura() {
    	String codigoFactura = generarCodigoFactura(15);
        String facturaPath = "src/main/resources/plantilla_factura.docx";
        String outputPath = System.getProperty("user.home") + File.separator + "Desktop" + File.separator + "factura_"+codigoFactura+".docx";

        Map<String, String> replacements = new HashMap<>();
        replacements.put("{FECHA_ACTUAL}", getFechaHoy(0));
        replacements.put("{NUM_FACTURA}", codigoFactura);
        replacements.put("{NOMBRE_CLIENTE}", datosCliente[0]);
        replacements.put("{DIRECCION}", datosCliente[1]);
        replacements.put("{TELEFONO}", datosCliente[2]);
        replacements.put("{DNI_CLIENTE}", datosCliente[3]);
        replacements.put("{FECHA_ENTREGA_FACTURA}", getFechaHoy(5));
        replacements.put("{FECHA_ENTREGA_ENVIO}", getFechaHoy(15));
        replacements.put("{FECHA_ENTREGA_ENVIO}", getFechaHoy(15));
        replacements.put("{SUBTOTAL}", getSubtotal());
        replacements.put("{IMPUESTOS}", getImpuestos());
        replacements.put("{TOTAL}", getTotal());


        try (FileInputStream fis = new FileInputStream(facturaPath);
             XWPFDocument document = new XWPFDocument(fis)) {

            for (XWPFParagraph paragraph : document.getParagraphs()) {
                for (XWPFRun run : paragraph.getRuns()) {
                    String text = run.getText(0);
                    if (text != null) {
                        for (Map.Entry<String, String> entry : replacements.entrySet()) {
                            if (text.contains(entry.getKey())) {
                                text = text.replace(entry.getKey(), entry.getValue());
                                run.setText(text, 0);
                            }
                        }
                    }
                }
            }

            XWPFTable table = document.getTables().get(1);

            for (Merchandising merch : listaProductos) {
                XWPFTableRow row = table.createRow();
                row.getCell(0).setText(merch.getUnidades()+"");
                row.getCell(1).setText(merch.getId()+"");
                row.getCell(2).setText(merch.getNombre());
                row.getCell(3).setText(merch.getPrecio()+"");
                row.getCell(4).setText(getPrecioTotalArticulo(merch));

            }

            try (FileOutputStream fos = new FileOutputStream(outputPath)) {
                document.write(fos);
            }

            System.out.println("Factura generada con éxito en " + outputPath);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

	private String getPrecioTotalArticulo(Merchandising merch) {
		double p = merch.getPrecio()* (merch.getUnidades());
		double pRedondeado = Math.round(p*100)/100;
		return (pRedondeado)+"";
	}
    
    private String getTotal() {
		// TODO Auto-generated method stub
		return null;
	}

	private String getImpuestos() {
		// TODO Auto-generated method stub
		return null;
	}

	private String getSubtotal() {
		// TODO Auto-generated method stub
		return null;
	}

	private String getFechaHoy(int plusDays) {
    	LocalDate hoy = plusDays>0 ? LocalDate.now().plusDays(plusDays) : LocalDate.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return hoy.format(formato);
    }
    
    private String generarCodigoFactura(int longitud) {
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        StringBuilder codigo = new StringBuilder(longitud);

        for (int i = 0; i < longitud; i++) {
            codigo.append(caracteres.charAt(random.nextInt(caracteres.length())));
        }

        return codigo.toString();
    }
    
    private void generarPdf() {
        String wordFilePath = "documento_editado.docx";
        String pdfFilePath = "documento.pdf";

        try (FileInputStream fis = new FileInputStream(wordFilePath);
             XWPFDocument document = new XWPFDocument(fis);
             FileOutputStream fos = new FileOutputStream(pdfFilePath)) {

            Document pdfDoc = new Document();
            PdfWriter.getInstance(pdfDoc, fos);
            pdfDoc.open();

            for (XWPFParagraph para : document.getParagraphs()) {
                pdfDoc.add(new Paragraph(para.getText()));
            }

            pdfDoc.close();
            System.out.println("PDF creado con éxito.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
