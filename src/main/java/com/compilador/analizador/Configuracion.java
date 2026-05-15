package com.compilador.analizador;

import java.io.File;
import java.nio.file.Paths;

/**
 * Clase para gestionar la configuración del proyecto.
 * Maneja directorios de entrada, salida y recursos.
 */
public class Configuracion {
    
    private static final String DIRECTORIO_BASE = System.getProperty("user.dir");
    
    // Directorios
    private String directorioEntrada;
    private String directorioSalida;
    private String directorioRecursos;
    
    // Configuraciones
    private boolean mostrarDetalles;
    private boolean generarHTML;
    
    public Configuracion() {
        this.directorioEntrada = crearDirectorioSiNoExiste("entrada");
        this.directorioSalida = crearDirectorioSiNoExiste("salida");
        this.directorioRecursos = crearDirectorioSiNoExiste("recursos");
        this.mostrarDetalles = true;
        this.generarHTML = true;
    }
    
    /**
     * Crea un directorio si no existe
     */
    private String crearDirectorioSiNoExiste(String nombreDirectorio) {
        File dir = new File(DIRECTORIO_BASE + File.separator + nombreDirectorio);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir.getAbsolutePath();
    }
    
    public String getDirectorioEntrada() {
        return directorioEntrada;
    }
    
    public void setDirectorioEntrada(String ruta) {
        this.directorioEntrada = ruta;
    }
    
    public String getDirectorioSalida() {
        return directorioSalida;
    }
    
    public void setDirectorioSalida(String ruta) {
        this.directorioSalida = ruta;
    }
    
    public String getDirectorioRecursos() {
        return directorioRecursos;
    }
    
    public void setDirectorioRecursos(String ruta) {
        this.directorioRecursos = ruta;
    }
    
    public boolean isMostrarDetalles() {
        return mostrarDetalles;
    }
    
    public void setMostrarDetalles(boolean mostrar) {
        this.mostrarDetalles = mostrar;
    }
    
    public boolean isGenerarHTML() {
        return generarHTML;
    }
    
    public void setGenerarHTML(boolean generar) {
        this.generarHTML = generar;
    }
    
    public static String getDirectorioBase() {
        return DIRECTORIO_BASE;
    }
    
    /**
     * Obtiene la ruta completa de un archivo en el directorio de entrada
     */
    public String getRutaEntrada(String nombreArchivo) {
        return Paths.get(directorioEntrada, nombreArchivo).toString();
    }
    
    /**
     * Obtiene la ruta completa de un archivo en el directorio de salida
     */
    public String getRutaSalida(String nombreArchivo) {
        return Paths.get(directorioSalida, nombreArchivo).toString();
    }
    
    /**
     * Imprime la configuración actual
     */
    public void mostrarConfiguracion() {
        System.out.println("=== Configuración del Analizador ===");
        System.out.println("Directorio Base: " + DIRECTORIO_BASE);
        System.out.println("Directorio Entrada: " + directorioEntrada);
        System.out.println("Directorio Salida: " + directorioSalida);
        System.out.println("Directorio Recursos: " + directorioRecursos);
        System.out.println("Mostrar Detalles: " + mostrarDetalles);
        System.out.println("Generar HTML: " + generarHTML);
        System.out.println("=====================================\n");
    }
}
