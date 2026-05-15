package com.compilador.analizador;

/**
 * Clase que representa una operación de multiplicación
 */
public class Multiplicacion extends Operacion {
    
    public Multiplicacion(double[] operandos) {
        super("Multiplicación", operandos);
    }
    
    @Override
    public double evaluar() {
        double resultado = 1;
        for (double operando : operandos) {
            resultado *= operando;
        }
        return resultado;
    }
    
    public String getOperadorStr() {
        return "*";
    }
}
