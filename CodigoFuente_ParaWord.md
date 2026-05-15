# Código Fuente del Proyecto

## Archivo: pom.xml
``xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.compilador</groupId>
    <artifactId>analizador-semantico</artifactId>
    <version>1.0.0</version>
    <packaging>jar</packaging>

    <name>Analizador SemÃ¡ntico JSON</name>
    <description>Analizador semÃ¡ntico para JSON con operaciones aritmÃ©ticas usando JFlex y CUP</description>

    <properties>
        <maven.compiler.source>11</maven.compiler.source>
        <maven.compiler.target>11</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <!-- JFlex para anÃ¡lisis lÃ©xico -->
        <dependency>
            <groupId>de.jflex</groupId>
            <artifactId>jflex</artifactId>
            <version>1.8.2</version>
        </dependency>

        <!-- CUP para anÃ¡lisis sintÃ¡ctico -->
        <dependency>
            <groupId>com.github.vbmacher</groupId>
            <artifactId>java-cup-runtime</artifactId>
            <version>11b-20160615</version>
        </dependency>

        <dependency>
            <groupId>com.github.vbmacher</groupId>
            <artifactId>java-cup</artifactId>
            <version>11b-20160615</version>
        </dependency>

        <!-- JSON parsing -->
        <dependency>
            <groupId>com.google.code.gson</groupId>
            <artifactId>gson</artifactId>
            <version>2.10.1</version>
        </dependency>

        <!-- Logging -->
        <dependency>
            <groupId>org.slf4j</groupId>
            <artifactId>slf4j-api</artifactId>
            <version>2.0.5</version>
        </dependency>

        <dependency>
            <groupId>org.slf4j</groupId>
            <artifactId>slf4j-simple</artifactId>
            <version>2.0.5</version>
        </dependency>

        <!-- Testing -->
        <dependency>
            <groupId>junit</groupId>
            <artifactId>junit</artifactId>
            <version>4.13.2</version>
            <scope>test</scope>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <!-- Maven Compiler Plugin -->
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-compiler-plugin</artifactId>
                <version>3.10.1</version>
                <configuration>
                    <source>11</source>
                    <target>11</target>
                </configuration>
            </plugin>

            <!-- JFlex Plugin para generar lexer -->
            <plugin>
                <groupId>de.jflex</groupId>
                <artifactId>jflex-maven-plugin</artifactId>
                <version>1.8.2</version>
                <executions>
                    <execution>
                        <phase>generate-sources</phase>
                        <goals>
                            <goal>generate</goal>
                        </goals>
                        <configuration>
                            <outputDirectory>${basedir}/src/main/java</outputDirectory>
                        </configuration>
                    </execution>
                </executions>
            </plugin>

            <plugin>
                <groupId>org.codehaus.mojo</groupId>
                <artifactId>exec-maven-plugin</artifactId>
                <version>3.5.0</version>
                <executions>
                    <execution>
                        <id>generate-cup-parser</id>
                        <phase>generate-sources</phase>
                        <goals>
                            <goal>java</goal>
                        </goals>
                        <configuration>
                            <mainClass>java_cup.Main</mainClass>
                            <arguments>
                                <argument>-parser</argument>
                                <argument>Parser</argument>
                                <argument>-symbols</argument>
                                <argument>sym</argument>
                                <argument>-destdir</argument>
                                <argument>${basedir}/src/main/java/com/compilador/analizador</argument>
                                <argument>${basedir}/src/main/cup/analizador.cup</argument>
                            </arguments>
                            <includeProjectDependencies>true</includeProjectDependencies>
                            <classpathScope>compile</classpathScope>
                        </configuration>
                    </execution>
                </executions>
            </plugin>

            <!-- JAR Plugin para crear ejecutable -->
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-jar-plugin</artifactId>
                <version>3.2.2</version>
                <configuration>
                    <archive>
                        <manifest>
                            <mainClass>com.compilador.analizador.Principal</mainClass>
                        </manifest>
                    </archive>
                </configuration>
            </plugin>

            <!-- Shade Plugin para crear JAR con dependencias -->
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-shade-plugin</artifactId>
                <version>3.4.1</version>
                <executions>
                    <execution>
                        <phase>package</phase>
                        <goals>
                            <goal>shade</goal>
                        </goals>
                        <configuration>
                            <createDependencyReducedPom>false</createDependencyReducedPom>
                            <transformers>
                                <transformer implementation="org.apache.maven.plugins.shade.resource.ManifestResourceTransformer">
                                    <mainClass>com.compilador.analizador.Principal</mainClass>
                                </transformer>
                            </transformers>
                            <finalName>analizador-semantico</finalName>
                        </configuration>
                    </execution>
                </executions>
            </plugin>
        </plugins>
    </build>
</project>
````

## Archivo: src/main/jflex/analizador.flex
``jflex
/* ===================================================================
   EspecificaciÃ³n JFlex para el Analizador LÃ©xico JSON
   Proyecto Final - Compiladores
   =================================================================== */

package com.compilador.analizador;

import java_cup.runtime.Symbol;

%%

/* ===================================================================
   OPCIONES Y CONFIGURACIÃ“N DE JFLEX
   =================================================================== */

%class Lexer
%type Symbol
%cup
%line
%column
%unicode
%throws java.io.IOException

/* ===================================================================
   DECLARACIONES DE CÃ“DIGO
   CÃ³digo que se incluye en la clase Lexer generada
   =================================================================== */

%{
    // MÃ©todo auxiliar para crear sÃ­mbolos con valor
    private Symbol symbol(int type, Object value) {
        return new Symbol(type, yyline, yycolumn, value);
    }
    
    // MÃ©todo auxiliar para crear sÃ­mbolos sin valor
    private Symbol symbol(int type) {
        return symbol(type, null);
    }
    
    // MÃ©todo para reportar errores
    public void error(String mensaje) {
        System.err.println("Error lÃ©xico en lÃ­nea " + (yyline + 1) + 
                         ", columna " + (yycolumn + 1) + ": " + mensaje);
    }
    
    // MÃ©todo para procesar escapes en strings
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

// NÃºmeros: enteros y decimales
Entero = [0-9]+
Decimal = [0-9]+\.[0-9]+
Numero = "-"? ({Decimal} | {Entero})

// Identificadores y palabras clave
Identificador = [a-zA-Z_][a-zA-Z0-9_]*

/* ===================================================================
   REGLAS LÃ‰XICAS
   PatrÃ³n -> AcciÃ³n
   =================================================================== */

%%

/* Ignorar espacios en blanco y saltos de lÃ­nea */
{WhiteSpace}                    { /* Se ignoran */ }

/* Comentarios (opcional, para mayor flexibilidad) */
"//".*                          { /* Comentario de lÃ­nea */ }

/* SÃ­mbolos de estructura JSON */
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

/* Operadores de operaciones aritmÃ©ticas */
"suma"                          { return symbol(sym.SUMA, "suma"); }
"multiplicacion"                { return symbol(sym.MULTIPLICACION, "multiplicacion"); }
"divisiÃ³n" | "division"         { return symbol(sym.DIVISION, "division"); }
"restar" | "resta"              { return symbol(sym.RESTA, "resta"); }
"dividir"                       { return symbol(sym.DIVISION, "dividir"); }

/* Palabras clave para operaciones */
"operacion"                     { return symbol(sym.OPERACION, "operacion"); }

/* NÃºmeros */
{Numero}                        { 
                                    try {
                                        double valor = Double.parseDouble(yytext());
                                        return symbol(sym.NUMERO, valor);
                                    } catch (NumberFormatException e) {
                                        error("NÃºmero invÃ¡lido: " + yytext());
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

/* Error: carÃ¡cter no reconocido */
.                               { 
                                    error("CarÃ¡cter no esperado: " + yytext());
                                    return symbol(sym.error);
                                }

/* EOF (Fin de archivo) */
<<EOF>>                         { return symbol(sym.EOF); }

````

## Archivo: src/main/cup/analizador.cup
``cup
/* ===================================================================
   EspecificaciÃ³n CUP para el Analizador SintÃ¡ctico JSON
   Proyecto Final - Compiladores
   =================================================================== */

package com.compilador.analizador;

import java_cup.runtime.*;
import java.util.*;

/* ===================================================================
   DECLARACIONES PARA CUP
   =================================================================== */

parser code {:
    // MÃ©todo para reportar errores sintÃ¡cticos
    public void report_error(String message, Object info) {
        System.err.println("Error sintÃ¡ctico: " + message);
        if (info instanceof Symbol) {
            Symbol sym = (Symbol)info;
            System.err.println("En lÃ­nea " + sym.left + ", columna " + sym.right);
        }
    }
    
    public void report_fatal_error(String message, Object info) {
        report_error(message, info);
        System.exit(1);
    }
:};

/* ===================================================================
   TERMINALES (Tokens generados por JFlex)
   =================================================================== */

terminal Double NUMERO;
terminal String STRING;
terminal String IDENTIFICADOR;

// SÃ­mbolos de estructura JSON
terminal LLAVE_ABRE;        // {
terminal LLAVE_CIERRA;      // }
terminal CORCHETE_ABRE;     // [
terminal CORCHETE_CIERRA;   // ]
terminal DOS_PUNTOS;        // :
terminal COMA;              // ,

// Palabras clave JSON
terminal Boolean VERDADERO; // true
terminal Boolean FALSO;     // false
terminal Object NULO;       // null

// Operadores aritmÃ©ticos
terminal String SUMA;
terminal String MULTIPLICACION;
terminal String DIVISION;
terminal String RESTA;

// Palabras clave para operaciones
terminal String OPERACION;

/* ===================================================================
   NO-TERMINALES (SÃ­mbolos derivados)
   =================================================================== */

non terminal Object json;
non terminal Object valor;
non terminal Object objeto;
non terminal Object array;
non terminal List<Object> pares;
non terminal Object par;
non terminal List<Object> elementos;
non terminal Object operacion;
non terminal List<Double> numeros;

/* ===================================================================
   PRECEDENCIA Y ASOCIATIVIDAD
   =================================================================== */

/* Sin necesidad especial de precedencia en este contexto */

/* ===================================================================
   REGLAS DE PRODUCCIÃ“N
   =================================================================== */

start with json;

/* Regla inicial: JSON puede ser un objeto, array o valor simple */
json ::= valor:v
            {:
                RESULT = v;
            :}
        ;

/* Objeto JSON: { pares } o {} */
objeto ::= LLAVE_ABRE pares:p LLAVE_CIERRA
            {:
                LinkedHashMap<String, Object> obj = new LinkedHashMap<>();
                if (p != null) {
                    for (Object item : p) {
                        if (item instanceof LinkedHashMap) {
                            LinkedHashMap<String, Object> par = (LinkedHashMap<String, Object>)item;
                            obj.putAll(par);
                        }
                    }
                }
                RESULT = obj;
            :}
        | LLAVE_ABRE LLAVE_CIERRA
            {:
                RESULT = new LinkedHashMap<String, Object>();
            :}
        ;

/* Lista de pares clave-valor */
pares ::= par:p
            {:
                List<Object> lista = new ArrayList<>();
                lista.add(p);
                RESULT = lista;
            :}
        | pares:ps COMA par:p
            {:
                ps.add(p);
                RESULT = ps;
            :}
        ;

/* Un par clave-valor */
par ::= STRING:s DOS_PUNTOS valor:v
            {:
                LinkedHashMap<String, Object> par = new LinkedHashMap<>();
                par.put(s, v);
                RESULT = par;
            :}
        ;

/* Array JSON: [elementos] o [] */
array ::= CORCHETE_ABRE elementos:e CORCHETE_CIERRA
            {:
                RESULT = e;
            :}
        | CORCHETE_ABRE CORCHETE_CIERRA
            {:
                RESULT = new ArrayList<>();
            :}
        ;

/* Lista de elementos en un array */
elementos ::= valor:v
            {:
                List<Object> lista = new ArrayList<>();
                lista.add(v);
                RESULT = lista;
            :}
            | elementos:es COMA valor:v
            {:
                es.add(v);
                RESULT = es;
            :}
            ;

/* Valores JSON vÃ¡lidos */
valor ::= objeto:o
            {:
                RESULT = o;
            :}
        | array:a
            {:
                RESULT = a;
            :}
        | STRING:s
            {:
                RESULT = s;
            :}
        | NUMERO:n
            {:
                RESULT = n;
            :}
        | VERDADERO:v
            {:
                RESULT = v;
            :}
        | FALSO:f
            {:
                RESULT = f;
            :}
        | NULO
            {:
                RESULT = null;
            :}
        | operacion:op
            {:
                RESULT = op;
            :}
        ;

/* OperaciÃ³n aritmÃ©tica: suma, multiplicaciÃ³n, etc. */
operacion ::= SUMA:s CORCHETE_ABRE numeros:nums CORCHETE_CIERRA
            {:
                double[] operandos = new double[nums.size()];
                for (int i = 0; i < nums.size(); i++) {
                    operandos[i] = nums.get(i);
                }
                RESULT = new Suma(operandos);
            :}
            | MULTIPLICACION:m CORCHETE_ABRE numeros:nums CORCHETE_CIERRA
            {:
                double[] operandos = new double[nums.size()];
                for (int i = 0; i < nums.size(); i++) {
                    operandos[i] = nums.get(i);
                }
                RESULT = new Multiplicacion(operandos);
            :}
            | DIVISION:d CORCHETE_ABRE numeros:nums CORCHETE_CIERRA
            {:
                double[] operandos = new double[nums.size()];
                for (int i = 0; i < nums.size(); i++) {
                    operandos[i] = nums.get(i);
                }
                RESULT = new Division(operandos);
            :}
            | RESTA:r CORCHETE_ABRE numeros:nums CORCHETE_CIERRA
            {:
                double[] operandos = new double[nums.size()];
                for (int i = 0; i < nums.size(); i++) {
                    operandos[i] = nums.get(i);
                }
                RESULT = new Resta(operandos);
            :}
            ;

/* Lista de nÃºmeros para operaciones */
numeros ::= NUMERO:n
            {:
                List<Double> lista = new ArrayList<>();
                lista.add(n);
                RESULT = lista;
            :}
            | numeros:ns COMA NUMERO:n
            {:
                ns.add(n);
                RESULT = ns;
            :}
            ;
````

## Archivo: src/main/java/com/compilador/analizador/Principal.java
``java
package com.compilador.analizador;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 * Clase principal del analizador semÃ¡ntico.
 * Punto de entrada de la aplicaciÃ³n.
 */
public class Principal {
    
    private static Configuracion config;
    private static final DateTimeFormatter REPORTE_TS = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
    
    public static void main(String[] args) {
        // Inicializar configuraciÃ³n
        config = new Configuracion();
        config.mostrarConfiguracion();
        
        // Mostrar menÃº
        mostrarMenu();
    }
    
    /**
     * Muestra el menÃº principal de la aplicaciÃ³n
     */
    private static void mostrarMenu() {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;
        
        while (!salir) {
            System.out.println("=== ANALIZADOR SEMÃNTICO JSON ===");
            System.out.println("1. Procesar archivo JSON");
            System.out.println("2. Procesar entrada de prueba");
            System.out.println("3. Ver configuraciÃ³n");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opciÃ³n: ");
            
            String opcion = scanner.nextLine().trim();
            
            switch (opcion) {
                case "1":
                    procesarArchivo(scanner);
                    break;
                case "2":
                    procesarEntradaPrueba(scanner);
                    break;
                case "3":
                    config.mostrarConfiguracion();
                    break;
                case "4":
                    salir = true;
                    System.out.println("Â¡Hasta luego!");
                    break;
                default:
                    System.out.println("OpciÃ³n no vÃ¡lida. Intente de nuevo.\n");
            }
        }
        scanner.close();
    }
    
    /**
     * Procesa un archivo JSON
     */
    private static void procesarArchivo(Scanner scanner) {
        System.out.print("Ingrese el nombre del archivo JSON: ");
        String nombreArchivo = scanner.nextLine().trim();
        
        File archivo = new File(config.getRutaEntrada(nombreArchivo));
        if (!archivo.exists()) {
            System.out.println("Error: El archivo no existe en " + config.getDirectorioEntrada() + "\n");
            return;
        }
        
        try {
            String contenido = Files.readString(archivo.toPath(), StandardCharsets.UTF_8);
            procesarJson(contenido, "archivo " + nombreArchivo);
        } catch (Exception e) {
            System.out.println("Error al procesar el archivo: " + e.getMessage() + "\n");
        }
    }
    
    /**
     * Procesa entradas de prueba predefinidas
     */
    private static void procesarEntradaPrueba(Scanner scanner) {
        System.out.println("\n=== ENTRADAS DE PRUEBA ===");
        System.out.println("1. Entrada 1 (Simple)");
        System.out.println("2. Entrada 2 (Compleja)");
        System.out.print("Seleccione una entrada: ");
        
        String opcion = scanner.nextLine().trim();
        
        switch (opcion) {
            case "1":
                procesarEntrada1();
                break;
            case "2":
                procesarEntrada2();
                break;
            default:
                System.out.println("OpciÃ³n no vÃ¡lida.\n");
        }
    }
    
    /**
     * Procesa la primera entrada de prueba
     */
    private static void procesarEntrada1() {
        String json = "{\n"
            + "  \"operacion 1\": {\n"
            + "    \"multiplicacion\": [2,3],\n"
            + "    \"suma\": [2,2,3]\n"
            + "  }\n"
            + "}";

        procesarJson(json, "entrada de prueba 1");
    }
    
    /**
     * Procesa la segunda entrada de prueba
     */
    private static void procesarEntrada2() {
        String json = "{\n"
            + "  \"operacion 1\": {\n"
            + "    \"suma\": {\n"
            + "      \"operacion 2\": {\n"
            + "        \"multiplicacion\": [14,9],\n"
            + "        \"suma\": [17,62,21]\n"
            + "      },\n"
            + "      \"operacion 3\": {\n"
            + "        \"suma\": [56,22.45,9],\n"
            + "        \"dividir\": [10],\n"
            + "        \"restar\": [64,26]\n"
            + "      }\n"
            + "    }\n"
            + "  }\n"
            + "}";

        procesarJson(json, "entrada de prueba 2");
    }

    private static void procesarJson(String json, String origen) {
        System.out.println("\nProcesando " + origen + ":");
        System.out.println(json);

        try {
            EvaluadorSemantico evaluador = new EvaluadorSemantico();
            Object arbol = evaluador.parsearJson(json);
            HistorialOperaciones historial = evaluador.evaluar(arbol);

            System.out.println("\nResultado semantico:");
            System.out.println(historial.getExpresionOriginal() + " = " + historial.getResultadoFinal());

            if (!historial.getPasos().isEmpty()) {
                System.out.println("\nPasos de evaluacion:");
                for (PasoOperacion paso : historial.getPasos()) {
                    System.out.printf("%d) %.6f %s %.6f = %.6f%n",
                        paso.getNumeroOperacion(),
                        paso.getOperando1(),
                        paso.getOperador(),
                        paso.getOperando2(),
                        paso.getResultado());
                }
            }

            GeneradorReporteHtml generador = new GeneradorReporteHtml();
            String nombreReporte = "reporte_" + limpiarNombre(origen) + "_" + LocalDateTime.now().format(REPORTE_TS) + ".html";
            String rutaReporte = config.getRutaSalida(nombreReporte);
            String rutaGenerada = generador.generarReporte(historial, rutaReporte, "Reporte semantico - " + origen);
            System.out.println("Reporte HTML generado en: " + rutaGenerada);

            System.out.println();
        } catch (Exception e) {
            System.out.println("Error en evaluacion semantica: " + e.getMessage() + "\n");
        }
    }

    private static String limpiarNombre(String texto) {
        return texto.toLowerCase()
            .replaceAll("[^a-z0-9]+", "_")
            .replaceAll("^_+|_+$", "");
    }
}
````

## Archivo: src/main/java/com/compilador/analizador/Configuracion.java
``java
package com.compilador.analizador;

import java.io.File;
import java.nio.file.Paths;

/**
 * Clase para gestionar la configuraciÃ³n del proyecto.
 * Maneja directorios de entrada, salida y recursos.
 */
public class Configuracion {
    
    private static final String DIRECTORIO_BASE = System.getProperty("user.dir");
    
    // Directorios
    private String directorioEntrada;
    private String directorioSalida;
    private String directorioRecursos;
    
    // Configuraciones
    private boolean mostrarDetalles;
    private boolean generarHTML;
    
    public Configuracion() {
        this.directorioEntrada = crearDirectorioSiNoExiste("entrada");
        this.directorioSalida = crearDirectorioSiNoExiste("salida");
        this.directorioRecursos = crearDirectorioSiNoExiste("recursos");
        this.mostrarDetalles = true;
        this.generarHTML = true;
    }
    
    /**
     * Crea un directorio si no existe
     */
    private String crearDirectorioSiNoExiste(String nombreDirectorio) {
        File dir = new File(DIRECTORIO_BASE + File.separator + nombreDirectorio);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir.getAbsolutePath();
    }
    
    public String getDirectorioEntrada() {
        return directorioEntrada;
    }
    
    public void setDirectorioEntrada(String ruta) {
        this.directorioEntrada = ruta;
    }
    
    public String getDirectorioSalida() {
        return directorioSalida;
    }
    
    public void setDirectorioSalida(String ruta) {
        this.directorioSalida = ruta;
    }
    
    public String getDirectorioRecursos() {
        return directorioRecursos;
    }
    
    public void setDirectorioRecursos(String ruta) {
        this.directorioRecursos = ruta;
    }
    
    public boolean isMostrarDetalles() {
        return mostrarDetalles;
    }
    
    public void setMostrarDetalles(boolean mostrar) {
        this.mostrarDetalles = mostrar;
    }
    
    public boolean isGenerarHTML() {
        return generarHTML;
    }
    
    public void setGenerarHTML(boolean generar) {
        this.generarHTML = generar;
    }
    
    public static String getDirectorioBase() {
        return DIRECTORIO_BASE;
    }
    
    /**
     * Obtiene la ruta completa de un archivo en el directorio de entrada
     */
    public String getRutaEntrada(String nombreArchivo) {
        return Paths.get(directorioEntrada, nombreArchivo).toString();
    }
    
    /**
     * Obtiene la ruta completa de un archivo en el directorio de salida
     */
    public String getRutaSalida(String nombreArchivo) {
        return Paths.get(directorioSalida, nombreArchivo).toString();
    }
    
    /**
     * Imprime la configuraciÃ³n actual
     */
    public void mostrarConfiguracion() {
        System.out.println("=== ConfiguraciÃ³n del Analizador ===");
        System.out.println("Directorio Base: " + DIRECTORIO_BASE);
        System.out.println("Directorio Entrada: " + directorioEntrada);
        System.out.println("Directorio Salida: " + directorioSalida);
        System.out.println("Directorio Recursos: " + directorioRecursos);
        System.out.println("Mostrar Detalles: " + mostrarDetalles);
        System.out.println("Generar HTML: " + generarHTML);
        System.out.println("=====================================\n");
    }
}
````

## Archivo: src/main/java/com/compilador/analizador/Operacion.java
``java
package com.compilador.analizador;

/**
 * Clase abstracta que representa una operaciÃ³n aritmÃ©tica.
 * Sirve como base para todas las operaciones especÃ­ficas.
 */
public abstract class Operacion {
    
    protected String tipoOperacion;
    protected double[] operandos;
    
    public Operacion(String tipoOperacion, double[] operandos) {
        this.tipoOperacion = tipoOperacion;
        this.operandos = operandos;
    }
    
    /**
     * EvalÃºa la operaciÃ³n y retorna el resultado
     */
    public abstract double evaluar();
    
    /**
     * Retorna el tipo de operaciÃ³n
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
````

## Archivo: src/main/java/com/compilador/analizador/Suma.java
``java
package com.compilador.analizador;

/**
 * Clase que representa una operaciÃ³n de suma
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
````

## Archivo: src/main/java/com/compilador/analizador/Multiplicacion.java
``java
package com.compilador.analizador;

/**
 * Clase que representa una operaciÃ³n de multiplicaciÃ³n
 */
public class Multiplicacion extends Operacion {
    
    public Multiplicacion(double[] operandos) {
        super("MultiplicaciÃ³n", operandos);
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
````

## Archivo: src/main/java/com/compilador/analizador/Division.java
``java
package com.compilador.analizador;

/**
 * Clase que representa una operaciÃ³n de divisiÃ³n
 */
public class Division extends Operacion {
    
    public Division(double[] operandos) {
        super("DivisiÃ³n", operandos);
    }
    
    @Override
    public double evaluar() {
        if (operandos.length == 0) {
            throw new IllegalArgumentException("DivisiÃ³n requiere al menos un operando");
        }
        
        double resultado = operandos[0];
        for (int i = 1; i < operandos.length; i++) {
            if (operandos[i] == 0) {
                throw new ArithmeticException("DivisiÃ³n por cero no permitida");
            }
            resultado /= operandos[i];
        }
        return resultado;
    }
    
    public String getOperadorStr() {
        return "/";
    }
}
````

## Archivo: src/main/java/com/compilador/analizador/Resta.java
``java
package com.compilador.analizador;

/**
 * Clase que representa una operaciÃ³n de resta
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
````

## Archivo: src/main/java/com/compilador/analizador/PasoOperacion.java
``java
package com.compilador.analizador;

/**
 * Clase que representa un paso en la evaluaciÃ³n de una operaciÃ³n.
 * Almacena la informaciÃ³n necesaria para generar el reporte HTML.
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
````

## Archivo: src/main/java/com/compilador/analizador/HistorialOperaciones.java
``java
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
     * Establece la expresiÃ³n original (en notaciÃ³n infija)
     */
    public void setExpresionOriginal(String expresion) {
        this.expresionOriginal = expresion;
    }
    
    /**
     * Retorna la expresiÃ³n original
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
     * Retorna el nÃºmero total de pasos registrados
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
````

## Archivo: src/main/java/com/compilador/analizador/EvaluadorSemantico.java
``java
package com.compilador.analizador;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java_cup.runtime.DefaultSymbolFactory;
import java_cup.runtime.Symbol;

/**
 * Evalua semanticamente el arbol parseado desde JSON.
 */
public class EvaluadorSemantico {

    private final HistorialOperaciones historial;
    private int contadorPaso;

    public EvaluadorSemantico() {
        this.historial = new HistorialOperaciones();
        this.contadorPaso = 1;
    }

    public Object parsearJson(String contenidoJson) throws Exception {
        Lexer lexer = new Lexer(new StringReader(contenidoJson));
        Parser parser = new Parser(lexer, new DefaultSymbolFactory());
        Symbol result = parser.parse();
        return result.value;
    }

    public HistorialOperaciones evaluar(Object arbol) {
        historial.limpiar();
        contadorPaso = 1;

        ResultadoOperacion resultado = evaluarNodo(arbol);
        historial.setExpresionOriginal(resultado.expresion);
        historial.setResultadoFinal(resultado.valor);

        return historial;
    }

    private ResultadoOperacion evaluarNodo(Object nodo) {
        if (nodo == null) {
            return new ResultadoOperacion(0.0, "0");
        }

        if (nodo instanceof Number) {
            double valor = ((Number) nodo).doubleValue();
            return new ResultadoOperacion(valor, formatearNumero(valor));
        }

        if (nodo instanceof List<?>) {
            List<?> lista = (List<?>) nodo;
            if (lista.isEmpty()) {
                return new ResultadoOperacion(0.0, "0");
            }
            if (lista.size() == 1) {
                return evaluarNodo(lista.get(0));
            }

            double acumulado = 0.0;
            StringBuilder expresion = new StringBuilder();
            for (int i = 0; i < lista.size(); i++) {
                ResultadoOperacion r = evaluarNodo(lista.get(i));
                if (i == 0) {
                    acumulado = r.valor;
                    expresion.append(r.expresion);
                } else {
                    double anterior = acumulado;
                    acumulado += r.valor;
                    registrarPaso(anterior, r.valor, "+", acumulado);
                    expresion.append("+").append(r.expresion);
                }
            }
            return new ResultadoOperacion(acumulado, expresion.toString());
        }

        if (nodo instanceof Map<?, ?>) {
            Map<?, ?> mapa = (Map<?, ?>) nodo;
            if (mapa.isEmpty()) {
                return new ResultadoOperacion(0.0, "0");
            }

            Double acumulado = null;
            String expresionAcumulada = null;

            for (Map.Entry<?, ?> entry : mapa.entrySet()) {
                String clave = String.valueOf(entry.getKey());
                Object valor = entry.getValue();
                ResultadoOperacion parcial;

                if (esClaveOperacion(clave)) {
                    parcial = evaluarOperacion(clave, valor);
                } else {
                    parcial = evaluarNodo(valor);
                }

                if (acumulado == null) {
                    acumulado = parcial.valor;
                    expresionAcumulada = parcial.expresion;
                } else {
                    double anterior = acumulado;
                    acumulado += parcial.valor;
                    registrarPaso(anterior, parcial.valor, "+", acumulado);
                    expresionAcumulada = "(" + expresionAcumulada + ")+(" + parcial.expresion + ")";
                }
            }

            return new ResultadoOperacion(acumulado, expresionAcumulada);
        }

        throw new IllegalArgumentException("Tipo no soportado en evaluacion: " + nodo.getClass().getName());
    }

    private ResultadoOperacion evaluarOperacion(String nombreOperacion, Object valorOperacion) {
        List<Double> operandos = extraerOperandos(valorOperacion);
        if (operandos.isEmpty()) {
            return new ResultadoOperacion(0.0, "0");
        }

        String operador = obtenerSimboloOperacion(nombreOperacion);
        double acumulado = operandos.get(0);
        StringBuilder expresion = new StringBuilder(formatearNumero(acumulado));

        for (int i = 1; i < operandos.size(); i++) {
            double siguiente = operandos.get(i);
            double anterior = acumulado;

            switch (operador) {
                case "+":
                    acumulado += siguiente;
                    break;
                case "*":
                    acumulado *= siguiente;
                    break;
                case "/":
                    if (siguiente == 0.0) {
                        throw new ArithmeticException("Division por cero no permitida");
                    }
                    acumulado /= siguiente;
                    break;
                case "-":
                    acumulado -= siguiente;
                    break;
                default:
                    throw new IllegalArgumentException("Operador no soportado: " + operador);
            }

            registrarPaso(anterior, siguiente, operador, acumulado);
            expresion.append(operador).append(formatearNumero(siguiente));
        }

        return new ResultadoOperacion(acumulado, expresion.toString());
    }

    private List<Double> extraerOperandos(Object valorOperacion) {
        List<Double> operandos = new ArrayList<>();

        if (valorOperacion instanceof List<?>) {
            for (Object item : (List<?>) valorOperacion) {
                operandos.add(evaluarNodo(item).valor);
            }
            return operandos;
        }

        if (valorOperacion instanceof Map<?, ?>) {
            Map<?, ?> mapa = (Map<?, ?>) valorOperacion;
            for (Map.Entry<?, ?> entry : mapa.entrySet()) {
                Object subvalor = entry.getValue();
                operandos.add(evaluarNodo(subvalor).valor);
            }
            return operandos;
        }

        operandos.add(evaluarNodo(valorOperacion).valor);
        return operandos;
    }

    private void registrarPaso(double op1, double op2, String operador, double resultado) {
        historial.agregarPaso(new PasoOperacion(op1, op2, operador, resultado, contadorPaso));
        contadorPaso++;
    }

    private boolean esClaveOperacion(String clave) {
        String k = clave.toLowerCase(Locale.ROOT);
        return k.equals("suma")
            || k.equals("multiplicacion")
            || k.equals("division")
            || k.equals("dividir")
            || k.equals("resta")
            || k.equals("restar");
    }

    private String obtenerSimboloOperacion(String clave) {
        String k = clave.toLowerCase(Locale.ROOT);
        if (k.equals("suma")) {
            return "+";
        }
        if (k.equals("multiplicacion")) {
            return "*";
        }
        if (k.equals("division") || k.equals("dividir")) {
            return "/";
        }
        if (k.equals("resta") || k.equals("restar")) {
            return "-";
        }
        throw new IllegalArgumentException("Operacion no soportada: " + clave);
    }

    private String formatearNumero(double numero) {
        if (Math.abs(numero - Math.rint(numero)) < 1e-9) {
            return String.valueOf((long) Math.rint(numero));
        }
        String formato = String.format(Locale.US, "%.6f", numero);
        formato = formato.replaceAll("0+$", "");
        return formato.replaceAll("\\.$", "");
    }

    private static class ResultadoOperacion {
        private final double valor;
        private final String expresion;

        private ResultadoOperacion(double valor, String expresion) {
            this.valor = valor;
            this.expresion = expresion;
        }
    }
}
````

## Archivo: src/main/java/com/compilador/analizador/GeneradorReporteHtml.java
``java
package com.compilador.analizador;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Genera reportes HTML con el detalle paso a paso de la evaluacion semantica.
 */
public class GeneradorReporteHtml {

    private static final DateTimeFormatter FECHA_FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public String generarReporte(HistorialOperaciones historial, String rutaSalida, String titulo) throws IOException {
        String html = construirHtml(historial, titulo);
        Path archivoSalida = Path.of(rutaSalida);
        Files.createDirectories(archivoSalida.getParent());
        Files.writeString(archivoSalida, html, StandardCharsets.UTF_8);
        return archivoSalida.toAbsolutePath().toString();
    }

    private String construirHtml(HistorialOperaciones historial, String titulo) {
        StringBuilder sb = new StringBuilder();
        sb.append("<!DOCTYPE html>\n");
        sb.append("<html lang=\"es\">\n");
        sb.append("<head>\n");
        sb.append("  <meta charset=\"UTF-8\">\n");
        sb.append("  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
        sb.append("  <title>Reporte Semantico</title>\n");
        sb.append("  <style>\n");
        sb.append("    :root { --bg:#f4f7fb; --card:#ffffff; --text:#1c2431; --muted:#5d6b82; --line:#d8e0ee; --accent:#0f766e; }\n");
        sb.append("    * { box-sizing:border-box; }\n");
        sb.append("    body { margin:0; padding:24px; font-family: 'Segoe UI', Tahoma, sans-serif; background: radial-gradient(circle at top left,#e6eefc,#f4f7fb 55%); color:var(--text); }\n");
        sb.append("    .contenedor { max-width:980px; margin:0 auto; background:var(--card); border:1px solid var(--line); border-radius:14px; overflow:hidden; box-shadow:0 10px 30px rgba(22,34,64,0.08); }\n");
        sb.append("    .cabecera { padding:20px 24px; border-bottom:1px solid var(--line); background:linear-gradient(120deg,#0f766e,#0b4f6c); color:#fff; }\n");
        sb.append("    .cabecera h1 { margin:0; font-size:22px; }\n");
        sb.append("    .cabecera p { margin:8px 0 0; opacity:0.9; }\n");
        sb.append("    .bloque { padding:18px 24px; border-bottom:1px solid var(--line); }\n");
        sb.append("    .etiqueta { color:var(--muted); font-size:13px; margin-bottom:6px; }\n");
        sb.append("    .valor { font-size:18px; font-weight:600; }\n");
        sb.append("    table { width:100%; border-collapse:collapse; }\n");
        sb.append("    th, td { border-bottom:1px solid var(--line); padding:10px 8px; text-align:left; }\n");
        sb.append("    th { background:#eef3fb; color:#29415e; font-size:13px; letter-spacing:0.3px; text-transform:uppercase; }\n");
        sb.append("    tr:hover td { background:#f9fbff; }\n");
        sb.append("    .resultado-final { display:inline-block; padding:8px 12px; border-radius:8px; background:#e6fffa; color:#134e4a; border:1px solid #99f6e4; }\n");
        sb.append("    .pie { padding:12px 24px; color:var(--muted); font-size:12px; }\n");
        sb.append("  </style>\n");
        sb.append("</head>\n");
        sb.append("<body>\n");
        sb.append("  <div class=\"contenedor\">\n");
        sb.append("    <div class=\"cabecera\">\n");
        sb.append("      <h1>").append(escapeHtml(titulo)).append("</h1>\n");
        sb.append("      <p>Reporte de evaluacion semantica de operaciones aritmeticas</p>\n");
        sb.append("    </div>\n");

        sb.append("    <div class=\"bloque\">\n");
        sb.append("      <div class=\"etiqueta\">Expresion evaluada</div>\n");
        sb.append("      <div class=\"valor\">").append(escapeHtml(historial.getExpresionOriginal())).append("</div>\n");
        sb.append("    </div>\n");

        sb.append("    <div class=\"bloque\">\n");
        sb.append("      <div class=\"etiqueta\">Resultado final</div>\n");
        sb.append("      <div class=\"resultado-final\">")
            .append(escapeHtml(historial.getExpresionOriginal()))
            .append(" = ")
            .append(formatearNumero(historial.getResultadoFinal()))
            .append("</div>\n");
        sb.append("    </div>\n");

        sb.append("    <div class=\"bloque\">\n");
        sb.append("      <div class=\"etiqueta\">Paso a paso</div>\n");
        sb.append("      <table>\n");
        sb.append("        <thead><tr><th>Paso</th><th>Operando 1</th><th>Operador</th><th>Operando 2</th><th>Resultado</th></tr></thead>\n");
        sb.append("        <tbody>\n");

        for (PasoOperacion paso : historial.getPasos()) {
            sb.append("          <tr>")
                .append("<td>").append(paso.getNumeroOperacion()).append("</td>")
                .append("<td>").append(formatearNumero(paso.getOperando1())).append("</td>")
                .append("<td>").append(escapeHtml(paso.getOperador())).append("</td>")
                .append("<td>").append(formatearNumero(paso.getOperando2())).append("</td>")
                .append("<td>").append(formatearNumero(paso.getResultado())).append("</td>")
                .append("</tr>\n");
        }

        if (historial.getPasos().isEmpty()) {
            sb.append("          <tr><td colspan=\"5\">No se registraron pasos.</td></tr>\n");
        }

        sb.append("        </tbody>\n");
        sb.append("      </table>\n");
        sb.append("    </div>\n");

        sb.append("    <div class=\"pie\">Generado el ")
            .append(LocalDateTime.now().format(FECHA_FORMATO))
            .append("</div>\n");
        sb.append("  </div>\n");
        sb.append("</body>\n");
        sb.append("</html>\n");

        return sb.toString();
    }

    private String escapeHtml(String valor) {
        if (valor == null) {
            return "";
        }
        return valor
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&#39;");
    }

    private String formatearNumero(double numero) {
        if (Math.abs(numero - Math.rint(numero)) < 1e-9) {
            return String.valueOf((long) Math.rint(numero));
        }
        String s = String.format(java.util.Locale.US, "%.6f", numero);
        s = s.replaceAll("0+$", "");
        return s.replaceAll("\\.$", "");
    }
}
````

## Archivo: src/main/java/com/compilador/analizador/PruebaLexer.java
``java
package com.compilador.analizador;

import java.io.StringReader;
import java_cup.runtime.Symbol;

/**
 * Clase para probar el analizador lÃ©xico (Lexer) generado por JFlex.
 * Demuestra la tokenizaciÃ³n de JSON y operaciones aritmÃ©ticas.
 */
public class PruebaLexer {
    
    /**
     * Prueba la tokenizaciÃ³n de una cadena JSON
     */
    public static void probarTokenizacion(String json) {
        System.out.println("\n=== Probando TokenizaciÃ³n ===");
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
            System.out.println("TokenizaciÃ³n completada exitosamente.\n");
            
        } catch (Exception e) {
            System.err.println("Error durante la tokenizaciÃ³n: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Obtiene el nombre del token basado en su cÃ³digo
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
     * MÃ©todo principal para ejecutar pruebas
     */
    public static void main(String[] args) {
        System.out.println("â•”â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•—");
        System.out.println("â•‘           PRUEBA DEL ANALIZADOR LÃ‰XICO (JFlex)            â•‘");
        System.out.println("â•šâ•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•");
        
        // Prueba 1: JSON simple con nÃºmeros
        probarTokenizacion("{ \"numero\" : 42 }");
        
        // Prueba 2: JSON con array
        probarTokenizacion("[ 1 , 2 , 3.5 ]");
        
        // Prueba 3: JSON con palabras clave
        probarTokenizacion("{ \"valor\" : true , \"otro\" : false }");
        
        // Prueba 4: Operaciones aritmÃ©ticas
        probarTokenizacion("{ \"suma\" : [ 2 , 3 , 5 ] }");
        
        // Prueba 5: JSON complejo
        probarTokenizacion("{ \"operacion 1\" : { \"multiplicacion\" : [ 2 , 3 ] , \"suma\" : [ 2 , 2 , 3 ] } }");
        
        System.out.println("\nâ•”â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•—");
        System.out.println("â•‘                   PRUEBAS COMPLETADAS                      â•‘");
        System.out.println("â•šâ•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•");
    }
}
````

## Archivo: src/main/java/com/compilador/analizador/PruebaParser.java
``java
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
````

## Archivo: src/main/java/com/compilador/analizador/PruebaSemantica.java
``java
package com.compilador.analizador;

import java.nio.file.Path;

public class PruebaSemantica {

    public static void main(String[] args) {
        String entrada1 = "{\"operacion 1\":{\"multiplicacion\":[2,3],\"suma\":[2,2,3]}}";

        String entrada2 = "{"
            + "\"operacion 1\":{"
            + "\"suma\":{"
            + "\"operacion 2\":{"
            + "\"multiplicacion\":[14,9],"
            + "\"suma\":[17,62,21]"
            + "},"
            + "\"operacion 3\":{"
            + "\"suma\":[56,22.45,9],"
            + "\"dividir\":[10],"
            + "\"restar\":[64,26]"
            + "}"
            + "}"
            + "}"
            + "}";

        ejecutarCaso("Entrada 1", entrada1);
        ejecutarCaso("Entrada 2", entrada2);
    }

    private static void ejecutarCaso(String nombre, String json) {
        System.out.println("\n===== " + nombre + " =====");
        try {
            EvaluadorSemantico evaluador = new EvaluadorSemantico();
            Object arbol = evaluador.parsearJson(json);
            HistorialOperaciones historial = evaluador.evaluar(arbol);

            System.out.println("Expresion: " + historial.getExpresionOriginal());
            System.out.println("Resultado: " + historial.getResultadoFinal());
            System.out.println("Total pasos: " + historial.getTotalPasos());

            GeneradorReporteHtml generador = new GeneradorReporteHtml();
            String nombreArchivo = "reporte_prueba_" + nombre.toLowerCase().replaceAll("[^a-z0-9]+", "_") + ".html";
            String ruta = Path.of("salida", nombreArchivo).toString();
            String generado = generador.generarReporte(historial, ruta, "Reporte " + nombre);
            System.out.println("Reporte generado: " + generado);
        } catch (Exception e) {
            System.err.println("Fallo el caso " + nombre + ": " + e.getMessage());
            e.printStackTrace();
        }
    }
}
````

## Archivo: src/main/java/com/compilador/analizador/PruebaIntegracionFase6.java
``java
package com.compilador.analizador;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class PruebaIntegracionFase6 {

    public static void main(String[] args) {
        try {
            ejecutarCaso(
                "entrada1",
                Path.of("entrada", "entrada1.json"),
                13.0,
                1e-9
            );

            ejecutarCaso(
                "entrada2",
                Path.of("entrada", "entrada2.json"),
                361.45,
                1e-9
            );

            System.out.println("\nFASE 6: Integracion y pruebas completas -> OK");
        } catch (Exception e) {
            System.err.println("\nFASE 6: Fallo en pruebas de integracion: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }

    private static void ejecutarCaso(String nombreCaso, Path entrada, double esperado, double tolerancia) throws Exception {
        if (!Files.exists(entrada)) {
            throw new IllegalStateException("No existe archivo de entrada: " + entrada.toString());
        }

        String contenido = Files.readString(entrada, StandardCharsets.UTF_8);
        EvaluadorSemantico evaluador = new EvaluadorSemantico();
        Object arbol = evaluador.parsearJson(contenido);
        HistorialOperaciones historial = evaluador.evaluar(arbol);

        if (historial.getTotalPasos() == 0) {
            throw new IllegalStateException("No se registraron pasos para el caso " + nombreCaso);
        }

        double obtenido = historial.getResultadoFinal();
        if (Math.abs(obtenido - esperado) > tolerancia) {
            throw new IllegalStateException(
                "Resultado inesperado en " + nombreCaso + ": esperado=" + esperado + ", obtenido=" + obtenido
            );
        }

        GeneradorReporteHtml generador = new GeneradorReporteHtml();
        Path salida = Path.of("salida", "reporte_integracion_" + nombreCaso + ".html");
        generador.generarReporte(historial, salida.toString(), "Reporte Integracion " + nombreCaso);

        if (!Files.exists(salida)) {
            throw new IllegalStateException("No se genero reporte HTML para " + nombreCaso);
        }

        System.out.println("Caso " + nombreCaso + " OK -> resultado=" + obtenido + ", pasos=" + historial.getTotalPasos());
    }
}
````

## Archivo: entrada/entrada1.json
``json
{
  "operacion 1": {
    "multiplicacion": [2, 3],
    "suma": [2, 2, 3]
  }
}
````

## Archivo: entrada/entrada2.json
``json
{
  "operacion 1": {
    "suma": {
      "operacion 2": {
        "multiplicacion": [14, 9],
        "suma": [17, 62, 21]
      },
      "operacion 3": {
        "suma": [56, 22.45, 9],
        "dividir": [10],
        "restar": [64, 26]
      }
    }
  }
}
````
