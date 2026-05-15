package com.compilador.analizador;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java_cup.runtime.DefaultSymbolFactory;
import java_cup.runtime.Symbol;

/**
 * Evalua semanticamente el arbol parseado desde JSON.
 */
public class EvaluadorSemantico {

    private final HistorialOperaciones historial;
    private int contadorPaso;

    public EvaluadorSemantico() {
        this.historial = new HistorialOperaciones();
        this.contadorPaso = 1;
    }

    public Object parsearJson(String contenidoJson) throws Exception {
        Lexer lexer = new Lexer(new StringReader(contenidoJson));
        Parser parser = new Parser(lexer, new DefaultSymbolFactory());
        Symbol result = parser.parse();
        return result.value;
    }

    public HistorialOperaciones evaluar(Object arbol) {
        historial.limpiar();
        contadorPaso = 1;

        ResultadoOperacion resultado = evaluarNodo(arbol);
        historial.setExpresionOriginal(resultado.expresion);
        historial.setResultadoFinal(resultado.valor);

        return historial;
    }

    private ResultadoOperacion evaluarNodo(Object nodo) {
        if (nodo == null) {
            return new ResultadoOperacion(0.0, "0");
        }

        if (nodo instanceof Number) {
            double valor = ((Number) nodo).doubleValue();
            return new ResultadoOperacion(valor, formatearNumero(valor));
        }

        if (nodo instanceof List<?>) {
            List<?> lista = (List<?>) nodo;
            if (lista.isEmpty()) {
                return new ResultadoOperacion(0.0, "0");
            }
            if (lista.size() == 1) {
                return evaluarNodo(lista.get(0));
            }

            double acumulado = 0.0;
            StringBuilder expresion = new StringBuilder();
            for (int i = 0; i < lista.size(); i++) {
                ResultadoOperacion r = evaluarNodo(lista.get(i));
                if (i == 0) {
                    acumulado = r.valor;
                    expresion.append(r.expresion);
                } else {
                    double anterior = acumulado;
                    acumulado += r.valor;
                    registrarPaso(anterior, r.valor, "+", acumulado);
                    expresion.append("+").append(r.expresion);
                }
            }
            return new ResultadoOperacion(acumulado, expresion.toString());
        }

        if (nodo instanceof Map<?, ?>) {
            Map<?, ?> mapa = (Map<?, ?>) nodo;
            if (mapa.isEmpty()) {
                return new ResultadoOperacion(0.0, "0");
            }

            Double acumulado = null;
            String expresionAcumulada = null;

            for (Map.Entry<?, ?> entry : mapa.entrySet()) {
                String clave = String.valueOf(entry.getKey());
                Object valor = entry.getValue();
                ResultadoOperacion parcial;

                if (esClaveOperacion(clave)) {
                    parcial = evaluarOperacion(clave, valor);
                } else {
                    parcial = evaluarNodo(valor);
                }

                if (acumulado == null) {
                    acumulado = parcial.valor;
                    expresionAcumulada = parcial.expresion;
                } else {
                    double anterior = acumulado;
                    acumulado += parcial.valor;
                    registrarPaso(anterior, parcial.valor, "+", acumulado);
                    expresionAcumulada = "(" + expresionAcumulada + ")+(" + parcial.expresion + ")";
                }
            }

            return new ResultadoOperacion(acumulado, expresionAcumulada);
        }

        throw new IllegalArgumentException("Tipo no soportado en evaluacion: " + nodo.getClass().getName());
    }

    private ResultadoOperacion evaluarOperacion(String nombreOperacion, Object valorOperacion) {
        List<Double> operandos = extraerOperandos(valorOperacion);
        if (operandos.isEmpty()) {
            return new ResultadoOperacion(0.0, "0");
        }

        String operador = obtenerSimboloOperacion(nombreOperacion);
        double acumulado = operandos.get(0);
        StringBuilder expresion = new StringBuilder(formatearNumero(acumulado));

        for (int i = 1; i < operandos.size(); i++) {
            double siguiente = operandos.get(i);
            double anterior = acumulado;

            switch (operador) {
                case "+":
                    acumulado += siguiente;
                    break;
                case "*":
                    acumulado *= siguiente;
                    break;
                case "/":
                    if (siguiente == 0.0) {
                        throw new ArithmeticException("Division por cero no permitida");
                    }
                    acumulado /= siguiente;
                    break;
                case "-":
                    acumulado -= siguiente;
                    break;
                default:
                    throw new IllegalArgumentException("Operador no soportado: " + operador);
            }

            registrarPaso(anterior, siguiente, operador, acumulado);
            expresion.append(operador).append(formatearNumero(siguiente));
        }

        return new ResultadoOperacion(acumulado, expresion.toString());
    }

    private List<Double> extraerOperandos(Object valorOperacion) {
        List<Double> operandos = new ArrayList<>();

        if (valorOperacion instanceof List<?>) {
            for (Object item : (List<?>) valorOperacion) {
                operandos.add(evaluarNodo(item).valor);
            }
            return operandos;
        }

        if (valorOperacion instanceof Map<?, ?>) {
            Map<?, ?> mapa = (Map<?, ?>) valorOperacion;
            for (Map.Entry<?, ?> entry : mapa.entrySet()) {
                Object subvalor = entry.getValue();
                operandos.add(evaluarNodo(subvalor).valor);
            }
            return operandos;
        }

        operandos.add(evaluarNodo(valorOperacion).valor);
        return operandos;
    }

    private void registrarPaso(double op1, double op2, String operador, double resultado) {
        historial.agregarPaso(new PasoOperacion(op1, op2, operador, resultado, contadorPaso));
        contadorPaso++;
    }

    private boolean esClaveOperacion(String clave) {
        String k = clave.toLowerCase(Locale.ROOT);
        return k.equals("suma")
            || k.equals("multiplicacion")
            || k.equals("division")
            || k.equals("dividir")
            || k.equals("resta")
            || k.equals("restar");
    }

    private String obtenerSimboloOperacion(String clave) {
        String k = clave.toLowerCase(Locale.ROOT);
        if (k.equals("suma")) {
            return "+";
        }
        if (k.equals("multiplicacion")) {
            return "*";
        }
        if (k.equals("division") || k.equals("dividir")) {
            return "/";
        }
        if (k.equals("resta") || k.equals("restar")) {
            return "-";
        }
        throw new IllegalArgumentException("Operacion no soportada: " + clave);
    }

    private String formatearNumero(double numero) {
        if (Math.abs(numero - Math.rint(numero)) < 1e-9) {
            return String.valueOf((long) Math.rint(numero));
        }
        String formato = String.format(Locale.US, "%.6f", numero);
        formato = formato.replaceAll("0+$", "");
        return formato.replaceAll("\\.$", "");
    }

    private static class ResultadoOperacion {
        private final double valor;
        private final String expresion;

        private ResultadoOperacion(double valor, String expresion) {
            this.valor = valor;
            this.expresion = expresion;
        }
    }
}
