package com.compilador.analizador;

/**
 * Clase que representa una operación de suma
 */
public class Suma extends Operacion {
    
    public Suma(double[] operandos) {
        super("Suma", operandos);
    }
    
    @Override
    public double evaluar() {
        double resultado = 0;
        for (double operando : operandos) {
            resultado += operando;
        }
        return resultado;
    }
    
    public String getOperadorStr() {
        return "+";
    }
}
