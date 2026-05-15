package com.compilador.analizador;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 * Clase principal del analizador semántico.
 * Punto de entrada de la aplicación.
 */
public class Principal {
    
    private static Configuracion config;
    private static final DateTimeFormatter REPORTE_TS = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
    
    public static void main(String[] args) {
        // Inicializar configuración
        config = new Configuracion();
        config.mostrarConfiguracion();
        
        // Mostrar menú
        mostrarMenu();
    }
    
    /**
     * Muestra el menú principal de la aplicación
     */
    private static void mostrarMenu() {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;
        
        while (!salir) {
            System.out.println("=== ANALIZADOR SEMÁNTICO JSON ===");
            System.out.println("1. Procesar archivo JSON");
            System.out.println("2. Procesar entrada de prueba");
            System.out.println("3. Ver configuración");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            
            String opcion = scanner.nextLine().trim();
            
            switch (opcion) {
                case "1":
                    procesarArchivo(scanner);
                    break;
                case "2":
                    procesarEntradaPrueba(scanner);
                    break;
                case "3":
                    config.mostrarConfiguracion();
                    break;
                case "4":
                    salir = true;
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.\n");
            }
        }
        scanner.close();
    }
    
    /**
     * Procesa un archivo JSON
     */
    private static void procesarArchivo(Scanner scanner) {
        System.out.print("Ingrese el nombre del archivo JSON: ");
        String nombreArchivo = scanner.nextLine().trim();
        
        File archivo = new File(config.getRutaEntrada(nombreArchivo));
        if (!archivo.exists()) {
            System.out.println("Error: El archivo no existe en " + config.getDirectorioEntrada() + "\n");
            return;
        }
        
        try {
            String contenido = Files.readString(archivo.toPath(), StandardCharsets.UTF_8);
            procesarJson(contenido, "archivo " + nombreArchivo);
        } catch (Exception e) {
            System.out.println("Error al procesar el archivo: " + e.getMessage() + "\n");
        }
    }
    
    /**
     * Procesa entradas de prueba predefinidas
     */
    private static void procesarEntradaPrueba(Scanner scanner) {
        System.out.println("\n=== ENTRADAS DE PRUEBA ===");
        System.out.println("1. Entrada 1 (Simple)");
        System.out.println("2. Entrada 2 (Compleja)");
        System.out.print("Seleccione una entrada: ");
        
        String opcion = scanner.nextLine().trim();
        
        switch (opcion) {
            case "1":
                procesarEntrada1();
                break;
            case "2":
                procesarEntrada2();
                break;
            default:
                System.out.println("Opción no válida.\n");
        }
    }
    
    /**
     * Procesa la primera entrada de prueba
     */
    private static void procesarEntrada1() {
        String json = "{\n"
            + "  \"operacion 1\": {\n"
            + "    \"multiplicacion\": [2,3],\n"
            + "    \"suma\": [2,2,3]\n"
            + "  }\n"
            + "}";

        procesarJson(json, "entrada de prueba 1");
    }
    
    /**
     * Procesa la segunda entrada de prueba
     */
    private static void procesarEntrada2() {
        String json = "{\n"
            + "  \"operacion 1\": {\n"
            + "    \"suma\": {\n"
            + "      \"operacion 2\": {\n"
            + "        \"multiplicacion\": [14,9],\n"
            + "        \"suma\": [17,62,21]\n"
            + "      },\n"
            + "      \"operacion 3\": {\n"
            + "        \"suma\": [56,22.45,9],\n"
            + "        \"dividir\": [10],\n"
            + "        \"restar\": [64,26]\n"
            + "      }\n"
            + "    }\n"
            + "  }\n"
            + "}";

        procesarJson(json, "entrada de prueba 2");
    }

    private static void procesarJson(String json, String origen) {
        System.out.println("\nProcesando " + origen + ":");
        System.out.println(json);

        try {
            EvaluadorSemantico evaluador = new EvaluadorSemantico();
            Object arbol = evaluador.parsearJson(json);
            HistorialOperaciones historial = evaluador.evaluar(arbol);

            System.out.println("\nResultado semantico:");
            System.out.println(historial.getExpresionOriginal() + " = " + historial.getResultadoFinal());

            if (!historial.getPasos().isEmpty()) {
                System.out.println("\nPasos de evaluacion:");
                for (PasoOperacion paso : historial.getPasos()) {
                    System.out.printf("%d) %.6f %s %.6f = %.6f%n",
                        paso.getNumeroOperacion(),
                        paso.getOperando1(),
                        paso.getOperador(),
                        paso.getOperando2(),
                        paso.getResultado());
                }
            }

            GeneradorReporteHtml generador = new GeneradorReporteHtml();
            String nombreReporte = "reporte_" + limpiarNombre(origen) + "_" + LocalDateTime.now().format(REPORTE_TS) + ".html";
            String rutaReporte = config.getRutaSalida(nombreReporte);
            String rutaGenerada = generador.generarReporte(historial, rutaReporte, "Reporte semantico - " + origen);
            System.out.println("Reporte HTML generado en: " + rutaGenerada);

            System.out.println();
        } catch (Exception e) {
            System.out.println("Error en evaluacion semantica: " + e.getMessage() + "\n");
        }
    }

    private static String limpiarNombre(String texto) {
        return texto.toLowerCase()
            .replaceAll("[^a-z0-9]+", "_")
            .replaceAll("^_+|_+$", "");
    }
}
