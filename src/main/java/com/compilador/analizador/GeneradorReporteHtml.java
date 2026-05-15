package com.compilador.analizador;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Genera reportes HTML con el detalle paso a paso de la evaluacion semantica.
 */
public class GeneradorReporteHtml {

    private static final DateTimeFormatter FECHA_FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public String generarReporte(HistorialOperaciones historial, String rutaSalida, String titulo) throws IOException {
        String html = construirHtml(historial, titulo);
        Path archivoSalida = Path.of(rutaSalida);
        Files.createDirectories(archivoSalida.getParent());
        Files.writeString(archivoSalida, html, StandardCharsets.UTF_8);
        return archivoSalida.toAbsolutePath().toString();
    }

    private String construirHtml(HistorialOperaciones historial, String titulo) {
        StringBuilder sb = new StringBuilder();
        sb.append("<!DOCTYPE html>\n");
        sb.append("<html lang=\"es\">\n");
        sb.append("<head>\n");
        sb.append("  <meta charset=\"UTF-8\">\n");
        sb.append("  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
        sb.append("  <title>Reporte Semantico</title>\n");
        sb.append("  <style>\n");
        sb.append("    :root { --bg:#f4f7fb; --card:#ffffff; --text:#1c2431; --muted:#5d6b82; --line:#d8e0ee; --accent:#0f766e; }\n");
        sb.append("    * { box-sizing:border-box; }\n");
        sb.append("    body { margin:0; padding:24px; font-family: 'Segoe UI', Tahoma, sans-serif; background: radial-gradient(circle at top left,#e6eefc,#f4f7fb 55%); color:var(--text); }\n");
        sb.append("    .contenedor { max-width:980px; margin:0 auto; background:var(--card); border:1px solid var(--line); border-radius:14px; overflow:hidden; box-shadow:0 10px 30px rgba(22,34,64,0.08); }\n");
        sb.append("    .cabecera { padding:20px 24px; border-bottom:1px solid var(--line); background:linear-gradient(120deg,#0f766e,#0b4f6c); color:#fff; }\n");
        sb.append("    .cabecera h1 { margin:0; font-size:22px; }\n");
        sb.append("    .cabecera p { margin:8px 0 0; opacity:0.9; }\n");
        sb.append("    .bloque { padding:18px 24px; border-bottom:1px solid var(--line); }\n");
        sb.append("    .etiqueta { color:var(--muted); font-size:13px; margin-bottom:6px; }\n");
        sb.append("    .valor { font-size:18px; font-weight:600; }\n");
        sb.append("    table { width:100%; border-collapse:collapse; }\n");
        sb.append("    th, td { border-bottom:1px solid var(--line); padding:10px 8px; text-align:left; }\n");
        sb.append("    th { background:#eef3fb; color:#29415e; font-size:13px; letter-spacing:0.3px; text-transform:uppercase; }\n");
        sb.append("    tr:hover td { background:#f9fbff; }\n");
        sb.append("    .resultado-final { display:inline-block; padding:8px 12px; border-radius:8px; background:#e6fffa; color:#134e4a; border:1px solid #99f6e4; }\n");
        sb.append("    .pie { padding:12px 24px; color:var(--muted); font-size:12px; }\n");
        sb.append("  </style>\n");
        sb.append("</head>\n");
        sb.append("<body>\n");
        sb.append("  <div class=\"contenedor\">\n");
        sb.append("    <div class=\"cabecera\">\n");
        sb.append("      <h1>").append(escapeHtml(titulo)).append("</h1>\n");
        sb.append("      <p>Reporte de evaluacion semantica de operaciones aritmeticas</p>\n");
        sb.append("    </div>\n");

        sb.append("    <div class=\"bloque\">\n");
        sb.append("      <div class=\"etiqueta\">Expresion evaluada</div>\n");
        sb.append("      <div class=\"valor\">").append(escapeHtml(historial.getExpresionOriginal())).append("</div>\n");
        sb.append("    </div>\n");

        sb.append("    <div class=\"bloque\">\n");
        sb.append("      <div class=\"etiqueta\">Resultado final</div>\n");
        sb.append("      <div class=\"resultado-final\">")
            .append(escapeHtml(historial.getExpresionOriginal()))
            .append(" = ")
            .append(formatearNumero(historial.getResultadoFinal()))
            .append("</div>\n");
        sb.append("    </div>\n");

        sb.append("    <div class=\"bloque\">\n");
        sb.append("      <div class=\"etiqueta\">Paso a paso</div>\n");
        sb.append("      <table>\n");
        sb.append("        <thead><tr><th>Paso</th><th>Operando 1</th><th>Operador</th><th>Operando 2</th><th>Resultado</th></tr></thead>\n");
        sb.append("        <tbody>\n");

        for (PasoOperacion paso : historial.getPasos()) {
            sb.append("          <tr>")
                .append("<td>").append(paso.getNumeroOperacion()).append("</td>")
                .append("<td>").append(formatearNumero(paso.getOperando1())).append("</td>")
                .append("<td>").append(escapeHtml(paso.getOperador())).append("</td>")
                .append("<td>").append(formatearNumero(paso.getOperando2())).append("</td>")
                .append("<td>").append(formatearNumero(paso.getResultado())).append("</td>")
                .append("</tr>\n");
        }

        if (historial.getPasos().isEmpty()) {
            sb.append("          <tr><td colspan=\"5\">No se registraron pasos.</td></tr>\n");
        }

        sb.append("        </tbody>\n");
        sb.append("      </table>\n");
        sb.append("    </div>\n");

        sb.append("    <div class=\"pie\">Generado el ")
            .append(LocalDateTime.now().format(FECHA_FORMATO))
            .append("</div>\n");
        sb.append("  </div>\n");
        sb.append("</body>\n");
        sb.append("</html>\n");

        return sb.toString();
    }

    private String escapeHtml(String valor) {
        if (valor == null) {
            return "";
        }
        return valor
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&#39;");
    }

    private String formatearNumero(double numero) {
        if (Math.abs(numero - Math.rint(numero)) < 1e-9) {
            return String.valueOf((long) Math.rint(numero));
        }
        String s = String.format(java.util.Locale.US, "%.6f", numero);
        s = s.replaceAll("0+$", "");
        return s.replaceAll("\\.$", "");
    }
}
