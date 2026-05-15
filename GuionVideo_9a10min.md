# Guion de Video (9 a 10 minutos)

Duracion objetivo: 9 minutos 30 segundos.

## 0:00 - 0:35 | Presentacion
Texto para leer:
Hola, en este video presento mi proyecto final de Compiladores. El proyecto consiste en un analizador semantico en Java, usando JFlex y CUP, que procesa entradas JSON con operaciones aritmeticas, calcula resultados y genera reportes HTML con el paso a paso.

En pantalla mostrar:
- Carpeta del proyecto completa en el explorador de VS Code.

Archivo recomendado para mostrar:
- [README.md](README.md)

## 0:35 - 1:30 | Estructura general del proyecto
Texto para leer:
La arquitectura del proyecto tiene cuatro bloques principales. Primero, el analisis lexico con JFlex. Segundo, el analisis sintactico con CUP. Tercero, la evaluacion semantica de operaciones. Cuarto, la generacion del reporte HTML final.

En pantalla mostrar, en este orden:
- [src/main/jflex/analizador.flex](src/main/jflex/analizador.flex)
- [src/main/cup/analizador.cup](src/main/cup/analizador.cup)
- [src/main/java/com/compilador/analizador/EvaluadorSemantico.java](src/main/java/com/compilador/analizador/EvaluadorSemantico.java)
- [src/main/java/com/compilador/analizador/GeneradorReporteHtml.java](src/main/java/com/compilador/analizador/GeneradorReporteHtml.java)

## 1:30 - 2:30 | Explicacion del lexico y sintactico
Texto para leer:
En el lexer, definido con JFlex, se reconocen numeros, strings y operadores como suma, multiplicacion, division y resta. En el parser de CUP se definen terminales y la regla inicial start with json, para construir la estructura parseada desde la entrada JSON.

Lineas exactas a señalar:
- Clase lexer: [%class Lexer](src/main/jflex/analizador.flex#L16)
- Regla de numero: [Numero = ...](src/main/jflex/analizador.flex#L83)
- Token suma: ["suma"](src/main/jflex/analizador.flex#L115)
- Token multiplicacion: ["multiplicacion"](src/main/jflex/analizador.flex#L116)
- Token division: ["division"](src/main/jflex/analizador.flex#L117)
- Token resta: ["resta"](src/main/jflex/analizador.flex#L118)
- Token string: [regla STRING](src/main/jflex/analizador.flex#L136)
- Terminal NUMERO: [terminal Double NUMERO;](src/main/cup/analizador.cup#L35)
- Terminal STRING: [terminal String STRING;](src/main/cup/analizador.cup#L36)
- Terminal SUMA: [terminal String SUMA;](src/main/cup/analizador.cup#L53)
- Terminal MULTIPLICACION: [terminal String MULTIPLICACION;](src/main/cup/analizador.cup#L54)
- Terminal DIVISION: [terminal String DIVISION;](src/main/cup/analizador.cup#L55)
- Terminal RESTA: [terminal String RESTA;](src/main/cup/analizador.cup#L56)
- Inicio de gramatica: [start with json;](src/main/cup/analizador.cup#L85)

## 2:30 - 4:20 | Explicacion de la evaluacion semantica
Texto para leer:
La parte central del proyecto esta en EvaluadorSemantico. Primero se parsea el JSON. Luego se evalua recursivamente el arbol. Cuando encuentra una operacion, calcula el resultado y registra cada paso para el reporte. Esto permite manejar estructuras anidadas y producir un historial completo.

Lineas exactas a explicar:
- Clase principal semantica: [class EvaluadorSemantico](src/main/java/com/compilador/analizador/EvaluadorSemantico.java#L14)
- Parseo del JSON: [parsearJson](src/main/java/com/compilador/analizador/EvaluadorSemantico.java#L24)
- Inicio de evaluacion: [evaluar(Object arbol)](src/main/java/com/compilador/analizador/EvaluadorSemantico.java#L31)
- Recorrido recursivo: [evaluarNodo](src/main/java/com/compilador/analizador/EvaluadorSemantico.java#L42)
- Evaluacion de operaciones: [evaluarOperacion](src/main/java/com/compilador/analizador/EvaluadorSemantico.java#L115)
- Extraccion de operandos: [extraerOperandos](src/main/java/com/compilador/analizador/EvaluadorSemantico.java#L156)

Tambien mostrar en la misma seccion:
- Estructuras de apoyo para historial: [HistorialOperaciones](src/main/java/com/compilador/analizador/HistorialOperaciones.java) y [PasoOperacion](src/main/java/com/compilador/analizador/PasoOperacion.java)

## 4:20 - 5:05 | Explicacion de generacion HTML
Texto para leer:
Despues de evaluar, el sistema genera automaticamente un HTML en la carpeta salida. El generador construye una vista con expresion, resultado final y una tabla paso a paso para evidenciar la semantica aplicada.

Lineas exactas a señalar:
- Clase de reporte: [class GeneradorReporteHtml](src/main/java/com/compilador/analizador/GeneradorReporteHtml.java#L13)
- Metodo de escritura del archivo: [generarReporte](src/main/java/com/compilador/analizador/GeneradorReporteHtml.java#L17)
- Construccion del contenido HTML: [construirHtml](src/main/java/com/compilador/analizador/GeneradorReporteHtml.java#L25)

## 5:05 - 5:35 | Flujo principal de la aplicacion
Texto para leer:
En Principal esta el flujo del programa por menu. Desde aqui se procesan archivos o entradas de prueba y se invoca la evaluacion semantica y la generacion del reporte.

Lineas exactas a señalar:
- Clase principal: [class Principal](src/main/java/com/compilador/analizador/Principal.java#L14)
- Metodo main: [main](src/main/java/com/compilador/analizador/Principal.java#L19)
- Metodo de ejecucion completa: [procesarJson](src/main/java/com/compilador/analizador/Principal.java#L147)

## 5:35 - 6:10 | Mostrar archivos de entrada
Texto para leer:
Ahora voy a mostrar las dos entradas de prueba oficiales que usa la demostracion.

Archivos a abrir:
- [entrada/entrada1.json](entrada/entrada1.json)
- [entrada/entrada2.json](entrada/entrada2.json)

## 6:10 - 8:40 | Demostracion en terminal (comandos exactos)
Texto para leer antes de ejecutar:
A continuacion ejecutare compilacion, pruebas y validacion de integracion para comprobar funcionamiento completo hasta fase 6.

Comandos exactos a ejecutar en cmd, en este orden:
1) cd /d "h:\5 SEMESTRE\Compiladores\Final\AnalizadorSemantico"
2) mvn clean package -DskipTests
3) java -cp target/analizador-semantico.jar com.compilador.analizador.PruebaLexer
4) java -cp target/analizador-semantico.jar com.compilador.analizador.PruebaParser
5) java -cp target/analizador-semantico.jar com.compilador.analizador.PruebaSemantica
6) java -cp target/analizador-semantico.jar com.compilador.analizador.PruebaIntegracionFase6
7) dir salida

Texto para leer mientras se ejecuta:
- En PruebaLexer validamos tokenizacion.
- En PruebaParser validamos analisis sintactico.
- En PruebaSemantica validamos calculo y pasos.
- En PruebaIntegracionFase6 validamos escenario completo y generacion de reportes.

Archivo de prueba de integracion para mostrar y explicar:
- [PruebaIntegracionFase6](src/main/java/com/compilador/analizador/PruebaIntegracionFase6.java#L7)
- Main de integracion: [main](src/main/java/com/compilador/analizador/PruebaIntegracionFase6.java#L9)
- Metodo por caso: [ejecutarCaso](src/main/java/com/compilador/analizador/PruebaIntegracionFase6.java#L33)

## 8:40 - 9:20 | Mostrar reportes HTML generados
Texto para leer:
Finalmente muestro los reportes HTML generados automaticamente en la carpeta salida. Cada reporte incluye expresion, resultado y tabla paso a paso.

Archivos a abrir en navegador (doble clic):
- [salida/reporte_integracion_entrada1.html](salida/reporte_integracion_entrada1.html)
- [salida/reporte_integracion_entrada2.html](salida/reporte_integracion_entrada2.html)

## 9:20 - 9:50 | Cierre
Texto para leer:
Con esto concluye la demostracion. El proyecto implementa analisis lexico con JFlex, analisis sintactico con CUP, evaluacion semantica recursiva de operaciones en JSON y generacion automatica de reportes HTML. Gracias.

---

## Checklist rapido antes de grabar
1. Tener abierta la carpeta del proyecto en VS Code.
2. Tener lista una terminal cmd en la ruta del proyecto.
3. Verificar que existan [entrada/entrada1.json](entrada/entrada1.json) y [entrada/entrada2.json](entrada/entrada2.json).
4. Si ya hay reportes viejos en salida, no pasa nada; en video mostrar los nuevos tras ejecutar comandos.
5. Hablar pausado y leer el guion como esta para mantenerte dentro de 9 a 10 minutos.
