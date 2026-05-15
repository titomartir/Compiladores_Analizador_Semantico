# Manual de Usuario
## Analizador Semantico JSON

Version: 1.0
Fecha: 2026-05-11

## 1. Introduccion
Este programa permite leer archivos JSON con operaciones aritmeticas, calcular el resultado y generar un reporte HTML con el paso a paso de cada operacion.

Este manual esta escrito para usuarios sin conocimientos de programacion.

## 2. Que hace el sistema
El sistema realiza tres tareas principales:
1. Lee una entrada en formato JSON.
2. Evalua operaciones aritmeticas (suma, multiplicacion, division y resta), incluyendo estructuras anidadas.
3. Genera un reporte HTML en la carpeta salida con el detalle de cada paso.

## 3. Requisitos previos
Antes de usar el sistema, asegurese de tener:
1. Java 11 o superior instalado.
2. Maven instalado (solo si desea ejecutar desde codigo fuente).
3. Acceso a la carpeta del proyecto AnalizadorSemantico.

## 4. Estructura de carpetas importante
- entrada: aqui se colocan los archivos JSON a procesar.
- salida: aqui se guardan los reportes HTML generados.
- target: aqui se genera el archivo ejecutable .jar despues de compilar.

## 5. Como ejecutar el sistema
Puede ejecutar el sistema de dos formas.

### Opcion A: Ejecutar con Maven (recomendada en desarrollo)
1. Abra una terminal dentro de la carpeta AnalizadorSemantico.
2. Ejecute este comando para compilar:

```bash
mvn clean package -DskipTests
```

3. Ejecute el programa:

```bash
java -cp target/analizador-semantico.jar com.compilador.analizador.Principal
```

### Opcion B: Ejecutar directamente con JAR
1. Compile una vez con Maven (paso anterior).
2. Ejecute el archivo generado:

```bash
java -jar target/analizador-semantico.jar
```

## 6. Uso del menu principal
Al iniciar el programa, aparecera este menu:
1. Procesar archivo JSON
2. Procesar entrada de prueba
3. Ver configuracion
4. Salir

### 6.1 Procesar archivo JSON
1. Seleccione la opcion 1.
2. Escriba el nombre del archivo, por ejemplo: entrada1.json
3. El sistema leera el archivo desde la carpeta entrada.
4. Mostrara el resultado en consola y generara un reporte HTML en salida.

### 6.2 Procesar entradas de prueba
1. Seleccione la opcion 2.
2. Elija:
- 1: Entrada de prueba simple.
- 2: Entrada de prueba compleja (anidada).
3. El sistema procesa la entrada y genera reporte HTML automaticamente.

### 6.3 Ver configuracion
Muestra rutas de trabajo actuales:
- Directorio base
- Carpeta entrada
- Carpeta salida
- Carpeta recursos

## 7. Formato de entrada JSON esperado
El sistema acepta operaciones con estas claves:
- suma
- multiplicacion
- division o dividir
- resta o restar

Tambien permite anidar operaciones dentro de objetos JSON.

### Ejemplo de entrada simple
Archivo: entrada/entrada1.json

```json
{
  "operacion 1": {
    "multiplicacion": [2, 3],
    "suma": [2, 2, 3]
  }
}
```

### Ejemplo de entrada compleja
Archivo: entrada/entrada2.json

```json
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
```

## 8. Salidas del sistema
El sistema produce:
1. Resultado en consola.
2. Reporte HTML con:
- Expresion evaluada.
- Resultado final.
- Tabla paso a paso (operando, operador, resultado parcial).

Archivos de salida ejemplo:
- salida/reporte_integracion_entrada1.html
- salida/reporte_integracion_entrada2.html
- salida/reporte_prueba_entrada_1.html
- salida/reporte_prueba_entrada_2.html

## 9. Errores comunes y solucion
### Error: No existe el archivo en entrada
Causa: el archivo JSON no esta en la carpeta entrada o el nombre esta mal escrito.
Solucion: coloque el archivo en entrada y vuelva a escribir el nombre exacto.

### Error de sintaxis JSON
Causa: JSON invalido (llaves, comas o comillas incorrectas).
Solucion: valide el formato del archivo JSON.

### Error de division por cero
Causa: operacion de division con un operando 0.
Solucion: corrija el valor en el JSON.

### Error al ejecutar Java
Causa: Java no instalado o version incompatible.
Solucion: instalar Java 11 o superior y verificar con:

```bash
java -version
```

## 10. Guia de capturas para el entregable PDF
Para cumplir con el requisito de imagenes con descripcion, incluya como minimo estas capturas en el PDF final:
1. Pantalla del menu principal.
2. Ejecucion de entrada1.json.
3. Ejecucion de entrada2.json.
4. Reporte HTML abierto en navegador (entrada 1).
5. Reporte HTML abierto en navegador (entrada 2).
6. Estructura de carpetas entrada y salida.

Sugerencia: guarde las capturas en recursos/capturas y luego insertelas en el PDF con descripcion breve debajo de cada imagen.

## 11. Recomendaciones de uso
1. Use nombres de archivo simples, por ejemplo: entrada1.json.
2. No modifique manualmente archivos dentro de target.
3. Revise siempre el reporte HTML para validar el paso a paso.
4. Guarde una copia de los JSON de entrada usados en la presentacion.

## 12. Soporte rapido
Si algo falla:
1. Ejecute de nuevo:

```bash
mvn clean package -DskipTests
```

2. Verifique que existan las carpetas entrada y salida.
3. Vuelva a intentar con una entrada de prueba del menu.

---
Fin del manual de usuario.
