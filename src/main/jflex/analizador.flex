/* ===================================================================
   Especificación JFlex para el Analizador Léxico JSON
   Proyecto Final - Compiladores
   =================================================================== */

package com.compilador.analizador;

import java_cup.runtime.Symbol;

%%

/* ===================================================================
   OPCIONES Y CONFIGURACIÓN DE JFLEX
   =================================================================== */

%class Lexer
%type Symbol
%cup
%line
%column
%unicode
%throws java.io.IOException

/* ===================================================================
   DECLARACIONES DE CÓDIGO
   Código que se incluye en la clase Lexer generada
   =================================================================== */

%{
    // Método auxiliar para crear símbolos con valor
    private Symbol symbol(int type, Object value) {
        return new Symbol(type, yyline, yycolumn, value);
    }
    
    // Método auxiliar para crear símbolos sin valor
    private Symbol symbol(int type) {
        return symbol(type, null);
    }
    
    // Método para reportar errores
    public void error(String mensaje) {
        System.err.println("Error léxico en línea " + (yyline + 1) + 
                         ", columna " + (yycolumn + 1) + ": " + mensaje);
    }
    
    // Método para procesar escapes en strings
    private String procesarEscapes(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '\\' && i + 1 < s.length()) {
                char siguiente = s.charAt(i + 1);
                switch (siguiente) {
                    case 'n': sb.append('\n'); i++; break;
                    case 't': sb.append('\t'); i++; break;
                    case 'r': sb.append('\r'); i++; break;
                    case '\\': sb.append('\\'); i++; break;
                    case '"': sb.append('"'); i++; break;
                    case '/': sb.append('/'); i++; break;
                    case 'b': sb.append('\b'); i++; break;
                    case 'f': sb.append('\f'); i++; break;
                    default: sb.append(c);
                }
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
%}

/* ===================================================================
   EXPRESIONES REGULARES (MACROS)
   Patrones reutilizables
   =================================================================== */

LineTerminator = \r|\n|\r\n
WhiteSpace = {LineTerminator} | [ \t\f]

// Números: enteros y decimales
Entero = [0-9]+
Decimal = [0-9]+\.[0-9]+
Numero = "-"? ({Decimal} | {Entero})

// Identificadores y palabras clave
Identificador = [a-zA-Z_][a-zA-Z0-9_]*

/* ===================================================================
   REGLAS LÉXICAS
   Patrón -> Acción
   =================================================================== */

%%

/* Ignorar espacios en blanco y saltos de línea */
{WhiteSpace}                    { /* Se ignoran */ }

/* Comentarios (opcional, para mayor flexibilidad) */
"//".*                          { /* Comentario de línea */ }

/* Símbolos de estructura JSON */
"{"                             { return symbol(sym.LLAVE_ABRE, "{"); }
"}"                             { return symbol(sym.LLAVE_CIERRA, "}"); }
"["                             { return symbol(sym.CORCHETE_ABRE, "["); }
"]"                             { return symbol(sym.CORCHETE_CIERRA, "]"); }
":"                             { return symbol(sym.DOS_PUNTOS, ":"); }
","                             { return symbol(sym.COMA, ","); }

/* Palabras clave JSON */
"true"                          { return symbol(sym.VERDADERO, true); }
"false"                         { return symbol(sym.FALSO, false); }
"null"                          { return symbol(sym.NULO, null); }

/* Operadores de operaciones aritméticas */
"suma"                          { return symbol(sym.SUMA, "suma"); }
"multiplicacion"                { return symbol(sym.MULTIPLICACION, "multiplicacion"); }
"división" | "division"         { return symbol(sym.DIVISION, "division"); }
"restar" | "resta"              { return symbol(sym.RESTA, "resta"); }
"dividir"                       { return symbol(sym.DIVISION, "dividir"); }

/* Palabras clave para operaciones */
"operacion"                     { return symbol(sym.OPERACION, "operacion"); }

/* Números */
{Numero}                        { 
                                    try {
                                        double valor = Double.parseDouble(yytext());
                                        return symbol(sym.NUMERO, valor);
                                    } catch (NumberFormatException e) {
                                        error("Número inválido: " + yytext());
                                        return symbol(sym.error);
                                    }
                                }

/* Cadenas de texto (strings entre comillas) */
\"([^\"\\]|\\.)*\"             {
                                    // Remover las comillas y procesar escapes
                                    String contenido = yytext().substring(1, yytext().length() - 1);
                                    contenido = procesarEscapes(contenido);
                                    return symbol(sym.STRING, contenido);
                                }

/* Identificadores generales */
{Identificador}                { 
                                    return symbol(sym.IDENTIFICADOR, yytext()); 
                                }

/* Error: carácter no reconocido */
.                               { 
                                    error("Carácter no esperado: " + yytext());
                                    return symbol(sym.error);
                                }

/* EOF (Fin de archivo) */
<<EOF>>                         { return symbol(sym.EOF); }

