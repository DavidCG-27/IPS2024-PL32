package ips.util;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {
	
	public static final String DEFAULT_USER = "anónimo";
	private static Logger instance;
    private BufferedWriter writer;
    private static String usuario = DEFAULT_USER;
    
    private Logger() {
        try {
            String str = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH_mm_ss"));
            writer = new BufferedWriter(new FileWriter("src/main/resources/logger/log"+str+".txt", true));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Logger getInstance() {
        if (instance == null) {
            synchronized (Logger.class) {
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    public synchronized void log(String message) {
        try {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            writer.write("[" + timestamp + "] [" + usuario + "] " + message);
            writer.newLine();
            writer.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void close() {
        try {
            if (writer != null) {
                writer.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    

    public void logLectura(String tabla, String info) {
    	log("Acceso de tipo lectura a la tabla "+tabla+"."+info);
    }
    
    public void logEscritura(String tabla, String info) {
    	log("Acceso de tipo escritura a la tabla "+tabla+"."+info);
    }

	public static void setUsuario(String nombreUsuario) {
		if(!Util.vacioOBlanco(nombreUsuario))
			usuario = nombreUsuario;
		else
			usuario = Logger.DEFAULT_USER;
	}
}
