package com.compilador.analizador;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que mantiene un registro de todos los pasos de operaciones realizadas.
 * Se utiliza para generar el reporte HTML con el paso a paso.
 */
public class HistorialOperaciones {
    
    private List<PasoOperacion> pasos;
    private String expresionOriginal;
    private double resultadoFinal;
    
    public HistorialOperaciones() {
        this.pasos = new ArrayList<>();
        this.expresionOriginal = "";
        this.resultadoFinal = 0;
    }
    
    /**
     * Agrega un paso al historial
     */
    public void agregarPaso(PasoOperacion paso) {
        this.pasos.add(paso);
    }
    
    /**
     * Retorna la lista de pasos
     */
    public List<PasoOperacion> getPasos() {
        return pasos;
    }
    
    /**
     * Establece la expresión original (en notación infija)
     */
    public void setExpresionOriginal(String expresion) {
        this.expresionOriginal = expresion;
    }
    
    /**
     * Retorna la expresión original
     */
    public String getExpresionOriginal() {
        return expresionOriginal;
    }
    
    /**
     * Establece el resultado final
     */
    public void setResultadoFinal(double resultado) {
        this.resultadoFinal = resultado;
    }
    
    /**
     * Retorna el resultado final
     */
    public double getResultadoFinal() {
        return resultadoFinal;
    }
    
    /**
     * Retorna el número total de pasos registrados
     */
    public int getTotalPasos() {
        return pasos.size();
    }
    
    /**
     * Limpia el historial
     */
    public void limpiar() {
        pasos.clear();
        expresionOriginal = "";
        resultadoFinal = 0;
    }
}
