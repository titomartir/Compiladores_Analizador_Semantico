package com.compilador.analizador;

import java.io.StringReader;
import java_cup.runtime.Symbol;

/**
 * Clase para probar el analizador léxico (Lexer) generado por JFlex.
 * Demuestra la tokenización de JSON y operaciones aritméticas.
 */
public class PruebaLexer {
    
    /**
     * Prueba la tokenización de una cadena JSON
     */
    public static void probarTokenizacion(String json) {
        System.out.println("\n=== Probando Tokenización ===");
        System.out.println("Entrada: " + json);
        System.out.println("\nTokens generados:");
        System.out.println("----------------------------");
        
        try {
            StringReader reader = new StringReader(json);
            Lexer lexer = new Lexer(reader);
            
            Symbol token;
            int numeroToken = 1;
            
            while ((token = lexer.next_token()) != null && token.sym != sym.EOF) {
                System.out.printf("%2d. Token: %-20s Tipo: %-15d Valor: %s\n",
                    numeroToken,
                    getNombreToken(token.sym),
                    token.sym,
                    token.value != null ? token.value : "(sin valor)");
                numeroToken++;
            }
            
            // Token EOF
            System.out.printf("%2d. Token: %-20s Tipo: %-15d\n",
                numeroToken,
                "EOF",
                sym.EOF);
            
            System.out.println("----------------------------");
            System.out.println("Tokenización completada exitosamente.\n");
            
        } catch (Exception e) {
            System.err.println("Error durante la tokenización: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Obtiene el nombre del token basado en su código
     */
    private static String getNombreToken(int tipo) {
        switch (tipo) {
            case sym.NUMERO: return "NUMERO";
            case sym.STRING: return "STRING";
            case sym.IDENTIFICADOR: return "IDENTIFICADOR";
            case sym.LLAVE_ABRE: return "LLAVE_ABRE";
            case sym.LLAVE_CIERRA: return "LLAVE_CIERRA";
            case sym.CORCHETE_ABRE: return "CORCHETE_ABRE";
            case sym.CORCHETE_CIERRA: return "CORCHETE_CIERRA";
            case sym.DOS_PUNTOS: return "DOS_PUNTOS";
            case sym.COMA: return "COMA";
            case sym.VERDADERO: return "VERDADERO";
            case sym.FALSO: return "FALSO";
            case sym.NULO: return "NULO";
            case sym.SUMA: return "SUMA";
            case sym.MULTIPLICACION: return "MULTIPLICACION";
            case sym.DIVISION: return "DIVISION";
            case sym.RESTA: return "RESTA";
            case sym.OPERACION: return "OPERACION";
            case sym.error: return "ERROR";
            default: return "DESCONOCIDO";
        }
    }
    
    /**
     * Método principal para ejecutar pruebas
     */
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║           PRUEBA DEL ANALIZADOR LÉXICO (JFlex)            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        
        // Prueba 1: JSON simple con números
        probarTokenizacion("{ \"numero\" : 42 }");
        
        // Prueba 2: JSON con array
        probarTokenizacion("[ 1 , 2 , 3.5 ]");
        
        // Prueba 3: JSON con palabras clave
        probarTokenizacion("{ \"valor\" : true , \"otro\" : false }");
        
        // Prueba 4: Operaciones aritméticas
        probarTokenizacion("{ \"suma\" : [ 2 , 3 , 5 ] }");
        
        // Prueba 5: JSON complejo
        probarTokenizacion("{ \"operacion 1\" : { \"multiplicacion\" : [ 2 , 3 ] , \"suma\" : [ 2 , 2 , 3 ] } }");
        
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                   PRUEBAS COMPLETADAS                      ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }
}
