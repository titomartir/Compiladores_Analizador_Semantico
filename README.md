# Analizador Semántico JSON - Proyecto Final Compiladores

## Descripción
Analizador semántico para procesar archivos JSON con operaciones aritméticas anidadas. El proyecto utiliza JFlex para análisis léxico y CUP para análisis sintáctico, generando reportes HTML con el paso a paso de las operaciones.

## Estructura del Proyecto

```
AnalizadorSemantico/
├── src/
│   ├── main/
│   │   ├── java/com/compilador/analizador/
│   │   │   ├── Principal.java                 # Punto de entrada
│   │   │   ├── Operacion.java                 # Clase abstracta para operaciones
│   │   │   ├── Suma.java                      # Operación de suma
│   │   │   ├── Multiplicacion.java            # Operación de multiplicación
│   │   │   ├── Division.java                  # Operación de división
│   │   │   ├── Resta.java                     # Operación de resta
│   │   │   ├── PasoOperacion.java             # Registro de un paso en la operación
│   │   │   ├── HistorialOperaciones.java      # Historial de pasos
│   │   │   └── Configuracion.java             # Configuración del proyecto
│   │   ├── jflex/
│   │   │   └── analizador.flex                # Especificación del lexer
│   │   ├── cup/
│   │   │   └── analizador.cup                 # Especificación del parser
│   │   └── resources/
│   └── test/
│       └── java/
├── entrada/                                    # Archivos de entrada JSON
├── salida/                                     # Reportes HTML generados
├── recursos/                                   # Recursos adicionales
├── pom.xml                                     # Configuración Maven
└── README.md

```

## Clases Creadas

### Clases Base
- **Operacion.java**: Clase abstracta que define la interfaz para todas las operaciones
  - Métodos: `evaluar()`, `getTipoOperacion()`, `getOperandos()`

### Operaciones Específicas
- **Suma.java**: Suma de múltiples operandos
- **Multiplicacion.java**: Multiplicación de múltiples operandos
- **Division.java**: División secuencial con validación de división por cero
- **Resta.java**: Resta secuencial de operandos

### Gestión de Historial
- **PasoOperacion.java**: Representa un paso individual en la evaluación
  - Almacena: operandos, operador, resultado
  
- **HistorialOperaciones.java**: Colección de pasos y información de la operación
  - Métodos: `agregarPaso()`, `getPasos()`, `setResultadoFinal()`, etc.

### Configuración
- **Configuracion.java**: Gestiona directorios y configuraciones del proyecto
  - Directorios: entrada, salida, recursos
  - Crea automáticamente directorios si no existen

- **Principal.java**: Punto de entrada de la aplicación
  - Menú interactivo
  - Procesamiento de archivos
  - Entradas de prueba predefinidas

## Directorios del Proyecto

### src/main/java/com/compilador/analizador/
Código fuente principal del analizador

### src/main/jflex/
Especificación del analizador léxico (será llenado en Fase 2)

### src/main/cup/
Especificación del analizador sintáctico (será llenado en Fase 3)

### entrada/
Dirección donde se colocan los archivos JSON de entrada

### salida/
Dirección donde se generan los reportes HTML

### recursos/
Recursos adicionales (estilos CSS, etc.)

## Dependencias Maven

- **JFlex 1.8.2**: Generador de analizadores léxicos
- **CUP 11b-20160615**: Generador de analizadores sintácticos
- **GSON 2.10.1**: Parsing y manejo de JSON
- **SLF4J 2.0.5**: Logging
- **JUnit 4.13.2**: Testing

## Compilación y Ejecución

### Compilar el proyecto
```bash
cd AnalizadorSemantico
mvn clean compile
```

### Generar JAR ejecutable
```bash
mvn clean package
```

### Ejecutar
```bash
java -jar target/analizador-semantico.jar
```

## Fases del Proyecto

### FASE 1 (Completada) ✓
- Estructura Maven del proyecto
- Configuración de dependencias
- Clases base para operaciones
- Gestión de configuración y directorios

### FASE 2 (Próxima)
- Especificación del lexer con JFlex
- Tokenización de JSON

### FASE 3
- Especificación del parser con CUP
- Análisis sintáctico

### FASE 4
- Evaluación semántica
- Cálculo de operaciones

### FASE 5
- Generador de reportes HTML

### FASE 6
- Integración y pruebas completas

### FASE 7
- Documentación y entregables finales

## Notas
- El proyecto está configurado para Java 11+
- Utiliza codificación UTF-8
- Las salidas incluirán reporte HTML con tabla de operaciones paso a paso
