package com.compilador.analizador;

/**
 * Clase que representa una operación de división
 */
public class Division extends Operacion {
    
    public Division(double[] operandos) {
        super("División", operandos);
    }
    
    @Override
    public double evaluar() {
        if (operandos.length == 0) {
            throw new IllegalArgumentException("División requiere al menos un operando");
        }
        
        double resultado = operandos[0];
        for (int i = 1; i < operandos.length; i++) {
            if (operandos[i] == 0) {
                throw new ArithmeticException("División por cero no permitida");
            }
            resultado /= operandos[i];
        }
        return resultado;
    }
    
    public String getOperadorStr() {
        return "/";
    }
}
