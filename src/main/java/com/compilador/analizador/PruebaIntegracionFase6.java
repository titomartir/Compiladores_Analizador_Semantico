package com.compilador.analizador;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class PruebaIntegracionFase6 {

    public static void main(String[] args) {
        try {
            ejecutarCaso(
                "entrada1",
                Path.of("entrada", "entrada1.json"),
                13.0,
                1e-9
            );

            ejecutarCaso(
                "entrada2",
                Path.of("entrada", "entrada2.json"),
                361.45,
                1e-9
            );

            System.out.println("\nFASE 6: Integracion y pruebas completas -> OK");
        } catch (Exception e) {
            System.err.println("\nFASE 6: Fallo en pruebas de integracion: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }

    private static void ejecutarCaso(String nombreCaso, Path entrada, double esperado, double tolerancia) throws Exception {
        if (!Files.exists(entrada)) {
            throw new IllegalStateException("No existe archivo de entrada: " + entrada.toString());
        }

        String contenido = Files.readString(entrada, StandardCharsets.UTF_8);
        EvaluadorSemantico evaluador = new EvaluadorSemantico();
        Object arbol = evaluador.parsearJson(contenido);
        HistorialOperaciones historial = evaluador.evaluar(arbol);

        if (historial.getTotalPasos() == 0) {
            throw new IllegalStateException("No se registraron pasos para el caso " + nombreCaso);
        }

        double obtenido = historial.getResultadoFinal();
        if (Math.abs(obtenido - esperado) > tolerancia) {
            throw new IllegalStateException(
                "Resultado inesperado en " + nombreCaso + ": esperado=" + esperado + ", obtenido=" + obtenido
            );
        }

        GeneradorReporteHtml generador = new GeneradorReporteHtml();
        Path salida = Path.of("salida", "reporte_integracion_" + nombreCaso + ".html");
        generador.generarReporte(historial, salida.toString(), "Reporte Integracion " + nombreCaso);

        if (!Files.exists(salida)) {
            throw new IllegalStateException("No se genero reporte HTML para " + nombreCaso);
        }

        System.out.println("Caso " + nombreCaso + " OK -> resultado=" + obtenido + ", pasos=" + historial.getTotalPasos());
    }
}
