package com.compilador.analizador;

/**
 * Clase que representa una operación de resta
 */
public class Resta extends Operacion {
    
    public Resta(double[] operandos) {
        super("Resta", operandos);
    }
    
    @Override
    public double evaluar() {
        if (operandos.length == 0) {
            throw new IllegalArgumentException("Resta requiere al menos un operando");
        }
        
        double resultado = operandos[0];
        for (int i = 1; i < operandos.length; i++) {
            resultado -= operandos[i];
        }
        return resultado;
    }
    
    public String getOperadorStr() {
        return "-";
    }
}
