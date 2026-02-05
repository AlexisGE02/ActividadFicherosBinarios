package controladores;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;


import javax.imageio.ImageIO;

public class Inicio {

    public static void main(String[] args) {
        
    	try {
    		
        	Path rutaNombres = Path.of("nombres.txt");
        	List<String> alumnos = Files.readAllLines(rutaNombres);
         
            for(String nombreAlumno : alumnos) {
            	
            	String iniciales = "";
            	for ( String parte : nombreAlumno.split(" ")) {
            		iniciales += parte.charAt(0);
            	}
            	
            	
            
	            
	        	
	            // 1. Cargar imagen base
	            BufferedImage imagen = ImageIO.read(new File("diploma.jpg"));
	            Graphics2D g2d = imagen.createGraphics();
	
	            // 2. Activar antialiasing para calidad de texto
	            g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
	
	            // ========== TEXTO CENTRAL (BLANCO, CENTRADO, TNR 40) ==========
	            Font fuente1 = new Font("Times New Roman", Font.PLAIN, 40);
	            Font fuente2 = new Font("Times New Roman", Font.BOLD, 26);
	            g2d.setFont(fuente1);            
	            g2d.setColor(Color.WHITE);
	
	            // Medir ancho del texto para centrarlo
	            FontMetrics fm = g2d.getFontMetrics();
	            int textoWidth = fm.stringWidth(nombreAlumno);
	            int centroX = (imagen.getWidth() - textoWidth) / 2;
	            int centroY = imagen.getHeight() / 3 + 55;
	            g2d.drawString(nombreAlumno, centroX, centroY);
	            
	            // Parte Fija
	            String Grado = "Superior";
            	String Modalidad = "Informática DAW";
            	String Curso = "25/26";
	            int posicionGradoX = 400;
	            int posicionGradoY = 417;
	            int posicionModalidadX = 561;
	            int posicionModalidadY = 417;
	            int posicionCursoX = 668;
	            int posicionCursoY = 465;
	            g2d.setFont(fuente2);
	            g2d.setColor(Color.BLACK);
	            g2d.drawString(Grado, posicionGradoX, (posicionGradoY+25));
	            g2d.drawString(Modalidad, posicionModalidadX, (posicionModalidadY+25));
	            g2d.drawString(Curso, posicionCursoX, (posicionCursoY+25));
	            
	            // Finalizar
	            g2d.dispose();
	
	            // Guardar resultado
	            String carpeta = System.getProperty("user.home") + "\\Desktop\\ArchivosDiplomoas";
	            File archivoSalida = new File(carpeta + "\\DiplomaCerticicado"+iniciales+".jpg");
	            ImageIO.write(imagen, "jpg", archivoSalida);
	
	            //ImageIO.write(imagen, "jpg", new File("CertificadoCompleto.jpg"));
	            System.out.println("Imagen generada correctamente: CertificadoCompleto"+iniciales+".jpg");
            	}
        } catch (IOException e) {
            System.err.println("Error al procesar la imagen: " + e.getMessage());
        }
        }
    }

