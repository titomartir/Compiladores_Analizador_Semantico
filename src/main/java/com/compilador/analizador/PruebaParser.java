package com.compilador.analizador;

import java.io.StringReader;
import java_cup.runtime.DefaultSymbolFactory;
import java_cup.runtime.Symbol;

public class PruebaParser {

    public static void main(String[] args) {
        String json = "{\"operacion 1\":{\"multiplicacion\":[2,3],\"suma\":[2,2,3]}}";

        try {
            Lexer lexer = new Lexer(new StringReader(json));
            Parser parser = new Parser(lexer, new DefaultSymbolFactory());
            Symbol result = parser.parse();

            System.out.println("Parseo exitoso.");
            System.out.println("Tipo de resultado: " +
                (result.value == null ? "null" : result.value.getClass().getName()));
            System.out.println("Contenido: " + result.value);
        } catch (Exception e) {
            System.err.println("Error durante parseo: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
