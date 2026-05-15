package com.compilador.analizador;

import java.nio.file.Path;

public class PruebaSemantica {

    public static void main(String[] args) {
        String entrada1 = "{\"operacion 1\":{\"multiplicacion\":[2,3],\"suma\":[2,2,3]}}";

        String entrada2 = "{"
            + "\"operacion 1\":{"
            + "\"suma\":{"
            + "\"operacion 2\":{"
            + "\"multiplicacion\":[14,9],"
            + "\"suma\":[17,62,21]"
            + "},"
            + "\"operacion 3\":{"
            + "\"suma\":[56,22.45,9],"
            + "\"dividir\":[10],"
            + "\"restar\":[64,26]"
            + "}"
            + "}"
            + "}"
            + "}";

        ejecutarCaso("Entrada 1", entrada1);
        ejecutarCaso("Entrada 2", entrada2);
    }

    private static void ejecutarCaso(String nombre, String json) {
        System.out.println("\n===== " + nombre + " =====");
        try {
            EvaluadorSemantico evaluador = new EvaluadorSemantico();
            Object arbol = evaluador.parsearJson(json);
            HistorialOperaciones historial = evaluador.evaluar(arbol);

            System.out.println("Expresion: " + historial.getExpresionOriginal());
            System.out.println("Resultado: " + historial.getResultadoFinal());
            System.out.println("Total pasos: " + historial.getTotalPasos());

            GeneradorReporteHtml generador = new GeneradorReporteHtml();
            String nombreArchivo = "reporte_prueba_" + nombre.toLowerCase().replaceAll("[^a-z0-9]+", "_") + ".html";
            String ruta = Path.of("salida", nombreArchivo).toString();
            String generado = generador.generarReporte(historial, ruta, "Reporte " + nombre);
            System.out.println("Reporte generado: " + generado);
        } catch (Exception e) {
            System.err.println("Fallo el caso " + nombre + ": " + e.getMessage());
            e.printStackTrace();
        }
    }
}
