package com.compilador.analizador;

/**
 * Clase que representa un paso en la evaluación de una operación.
 * Almacena la información necesaria para generar el reporte HTML.
 */
public class PasoOperacion {
    
    private double operando1;
    private double operando2;
    private String operador;
    private double resultado;
    private int numeroOperacion;
    
    public PasoOperacion(double operando1, double operando2, String operador, double resultado, int numeroOperacion) {
        this.operando1 = operando1;
        this.operando2 = operando2;
        this.operador = operador;
        this.resultado = resultado;
        this.numeroOperacion = numeroOperacion;
    }
    
    public double getOperando1() {
        return operando1;
    }
    
    public double getOperando2() {
        return operando2;
    }
    
    public String getOperador() {
        return operador;
    }
    
    public double getResultado() {
        return resultado;
    }
    
    public int getNumeroOperacion() {
        return numeroOperacion;
    }
    
    @Override
    public String toString() {
        return String.format("%f %s %f = %f", operando1, operador, operando2, resultado);
    }
}
