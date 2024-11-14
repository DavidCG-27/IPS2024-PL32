package ips.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.apache.poi.xwpf.converter.core.XWPFConverterException;
import org.apache.poi.xwpf.converter.pdf.PdfConverter;
import org.apache.poi.xwpf.converter.pdf.PdfOptions;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;

import ips.model.Merchandising;

public class FacturaGenerator {

	private String[] datosCliente;
	private List<Merchandising> listaProductos;

	private double subtotal;
	private double impuestos;
	private double total;

	public FacturaGenerator(String[] datosCliente, List<Merchandising> listaProductos) {
		if (datosCliente == null || listaProductos == null)
			throw new IllegalArgumentException("Arguments null");
		this.datosCliente = datosCliente;
		this.listaProductos = listaProductos;
		calcularResultados();
	}

	public boolean generarFactura() {
		String codigoFactura = generarCodigoFactura(15);
		String facturaPath = "src/main/resources/plantilla_factura.docx";
//		String pdfPath = "src/main/resources/factura" + codigoFactura + ".pdf";

		// String outputPath = System.getProperty("user.home") + File.separator +
		// "Desktop" + File.separator + "factura_"+codigoFactura+".docx";
		String outputPath = "src/main/resources/factura" + codigoFactura + ".docx";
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

		try (FileInputStream fis = new FileInputStream(facturaPath); XWPFDocument document = new XWPFDocument(fis)) {

			for (XWPFTable table : document.getTables()) {
				for (XWPFTableRow row : table.getRows()) {
					for (XWPFTableCell cell : row.getTableCells()) {
						List<XWPFParagraph> paragraphs = cell.getParagraphs();
						boolean cond = false;
						String entryR = "";
						for (XWPFParagraph paragraph : paragraphs) {
							String cellText = paragraph.getText();
							for (Map.Entry<String, String> entry : replacements.entrySet()) {
								if (cellText.contains(entry.getKey())) {
									cond = true;
									entryR = entry.getValue();
								}
							}
						}
						if(cond) {
							int size = cell.getParagraphs().size();
							for (int i = size - 1; i >= 0; i--) {
								cell.removeParagraph(i);
							}
							cell.addParagraph();
							XWPFRun run = cell.getParagraphs().get(0).createRun();
							run.setText(entryR);
							cell.getParagraphs().get(0).addRun(run);
						}
					}
				}
			}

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
				row.getCell(0).setText(merch.getUnidades() + "");
				row.getCell(1).setText(merch.getId() + "");
				row.getCell(2).setText(merch.getNombre());
				row.getCell(3).setText(merch.getPrecio() + "");
				row.getCell(4).setText(getPrecioTotalArticulo(merch));

			}

			try (FileOutputStream fos = new FileOutputStream(outputPath)) {
				document.write(fos);
			}
			
			// FALTA CONVERTIR A PDF
			
			System.out.println("Factura generada con éxito en " + outputPath);
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	private String getPrecioTotalArticulo(Merchandising merch) {
		double p = merch.getPrecio() * (merch.getUnidades());
		double pRedondeado = Math.round(p * 100) / 100;
		return (pRedondeado) + "";
	}

	private String getTotal() {
		return total + "";
	}

	private String getImpuestos() {
		return impuestos + "";
	}

	private String getSubtotal() {
		return subtotal + "";
	}

	private void calcularResultados() {
		for (Merchandising merch : listaProductos) {
			total += merch.getPrecio();
		}
		impuestos = total * 0.21;
		impuestos = Math.round(impuestos * 100) / 100;

		subtotal = total - (total * 0.21);
		subtotal = Math.round(subtotal * 100) / 100;
	}

	private String getFechaHoy(int plusDays) {
		LocalDate hoy = plusDays > 0 ? LocalDate.now().plusDays(plusDays) : LocalDate.now();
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
	
	 private XWPFDocument leerDocx(File archivoWord) {
	        XWPFDocument documentoWord = null;
	        try {
	            InputStream texto = new FileInputStream(archivoWord);
	 
	            documentoWord = new XWPFDocument(texto);
	 
	        } catch (IOException e) {
	            System.out.println("Error leyendo el fichero de Word");
	            e.printStackTrace();
	        }
	        return documentoWord;
	 
	    }
	 
	    private boolean convertirPDF(File archivoPDF, XWPFDocument documentWord) {
	        boolean exito;
	        try {
	            OutputStream out = new FileOutputStream(archivoPDF);
	            PdfOptions options = PdfOptions.create();
	            PdfConverter.getInstance().convert(documentWord, out, options);
	            exito = true;
	 
	        } catch (XWPFConverterException e) {
	            exito = false;
	            System.out.println("Error en la conversión");
	            e.printStackTrace();
	        } catch (IOException e) {
	            exito = false;
	            System.out.println("Error creando el fichero PDF");
	            e.printStackTrace();
	        }
	        return exito;
	    }

}
