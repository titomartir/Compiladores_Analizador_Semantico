package com.compilador.analizador;

/**
 * Clase abstracta que representa una operación aritmética.
 * Sirve como base para todas las operaciones específicas.
 */
public abstract class Operacion {
    
    protected String tipoOperacion;
    protected double[] operandos;
    
    public Operacion(String tipoOperacion, double[] operandos) {
        this.tipoOperacion = tipoOperacion;
        this.operandos = operandos;
    }
    
    /**
     * Evalúa la operación y retorna el resultado
     */
    public abstract double evaluar();
    
    /**
     * Retorna el tipo de operación
     */
    public String getTipoOperacion() {
        return tipoOperacion;
    }
    
    /**
     * Retorna los operandos
     */
    public double[] getOperandos() {
        return operandos;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(tipoOperacion).append(": [");
        for (int i = 0; i < operandos.length; i++) {
            sb.append(operandos[i]);
            if (i < operandos.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
