# Tarea 1 - Compiladores

Analizador léxico en **Java 17 o superior con Maven** para un subconjunto de JSON.  
El programa lee un archivo fuente (`fuente.txt`), genera los **tokens léxicos** por cada línea y escribe el resultado en un archivo de salida (`output.txt`), siguiendo las especificaciones de la tarea.

# Integrantes

-Lucas Alfonzo
-César Irala

# Analizador Léxico para JSON Simplificado

## Descripción

Este proyecto implementa un analizador léxico para el lenguaje JSON simplificado. El programa recibe un archivo fuente JSON, realiza un análisis léxico reconociendo tokens, y genera un archivo de salida con la secuencia de componentes léxicos encontrados separados por tabulaciones.

## Requisitos del Sistema

### Software Necesario

1. **Java Development Kit (JDK)**: Versión 17 o superior
   - Verificar instalación: `java -version` y `javac -version`
   - Descargar desde: [https://www.oracle.com/java/technologies/javase-downloads.html](https://www.oracle.com/java/technologies/javase-downloads.html)

2. **Apache Maven**: Versión 3.6 o superior
   - Verificar instalación: `mvn -version`
   - Descargar desde: [https://maven.apache.org/download.cgi](https://maven.apache.org/download.cgi)

### Variables de Entorno

Asegúrese de que las siguientes variables estén configuradas:
- `JAVA_HOME`: Apuntando al directorio de instalación de Java
- `PATH`: Debe incluir `%JAVA_HOME%\bin` y el directorio `bin` de Maven

3. **Git**: Para clonar el repositorio
   - Verificar instalación: `git --version`
   - Descargar desde: [https://git-scm.com/downloads](https://git-scm.com/downloads)

## Instalación

### Clonar el Repositorio

```bash
git clone https://github.com/lucasalfonzo11/analizador_lexico.git
cd analizador_lexico
```

### Instalación Completa desde GitHub

#### Paso 1: Clonar el repositorio
```bash
git clone https://github.com/lucasalfonzo11/analizador_lexico.git
```

#### Paso 2: Navegar al directorio del proyecto
```bash
cd analizador_lexico
```

#### Paso 3: Instalar y compilar el proyecto
```bash
mvn clean install
```

#### Paso 4: Ejecutar con archivos de ejemplo
```bash
java -cp target/classes fpuna.edu.py.Main fuente_ejemplo.txt output.txt
```

## Tokens Reconocidos

| Lexema | Componente Léxico | Expresión Regular |
|--------|-------------------|-------------------|
| `[` | L_CORCHETE | `[` |
| `]` | R_CORCHETE | `]` |
| `{` | L_LLAVE | `{` |
| `}` | R_LLAVE | `}` |
| `,` | COMA | `,` |
| `:` | DOS_PUNTOS | `:` |
| string | LITERAL_CADENA | `".*"` |
| number | LITERAL_NUM | `[0-9]+(\.[0-9]+)?((e\|E)(+\|-)?[0-9]+)?` |
| true | PR_TRUE | `true \| TRUE` |
| false | PR_FALSE | `false \| FALSE` |
| null | PR_NULL | `null \| NULL` |
| eof | EOF | fin de archivo |

## Estructura del Proyecto

```
analizador_lexico/
├── .gitignore                  # Archivos a ignorar en Git
├── pom.xml                     # Configuración de Maven
├── README.md                   # Este archivo
├── fuente_ejemplo.txt          # Archivo JSON de ejemplo para pruebas
├── src/
│   └── main/
│       └── java/
│           └── fpuna/
│               └── edu/
│                   └── py/
│                       ├── Main.java      # Clase principal
│                       ├── Lexer.java     # Analizador léxico
│                       └── Token.java     # Enumeración de tokens
└── target/                     # Archivos compilados (ignorado por Git)
```

### Archivos Incluidos en el Repositorio:
- **Código fuente**: Todos los archivos `.java`
- **Configuración**: `pom.xml` y `README.md`
- **Archivo de prueba**: `fuente_ejemplo.txt`
- **Control de versiones**: `.gitignore`

### Archivos Ignorados por Git:
- **Archivos compilados**: `target/` y `*.class`
- **Archivos de salida**: `*.txt` generados por el programa
- **Configuración de IDEs**: `.vscode/`, `.idea/`, etc.
- **Archivos temporales**: `*.tmp`, `*.log`, etc.
- **Archivos del sistema**: `.DS_Store`, `Thumbs.db`, etc.

## Compilación

### Paso 1: Navegar al Directorio del Proyecto

```bash
cd "ruta/a/analizador_lexico"
```

### Paso 1: Limpiar e instalar dependencias

```bash
mvn clean install
```

### Paso 2: Compilar con Maven (opcional después de install)

```bash
mvn compile
```

**Recomendación**: En la primera instalación usa `mvn clean install` que incluye la compilación.

Este comando:
- Limpia archivos compilados anteriores (`clean`)
- Descarga las dependencias necesarias (si las hubiera)
- Compila todos los archivos `.java`
- Ejecuta tests (si los hubiera)
- Empaqueta el proyecto
- Instala en el repositorio local
- Genera los archivos `.class` en el directorio `target/classes`

### Verificación de Compilación

Si la compilación es exitosa, verá un mensaje similar a:
```
[INFO] BUILD SUCCESS
[INFO] Total time: X.XXX s
```

## Ejecución

### Sintaxis

```bash
java -cp target/classes fpuna.edu.py.Main <archivo_entrada> <archivo_salida>
```

### Parámetros

- `<archivo_entrada>`: Ruta al archivo JSON que se desea analizar
- `<archivo_salida>`: Ruta donde se generará el archivo con los tokens encontrados

### Ubicación de Archivos

#### Archivos de Entrada
Los archivos de entrada pueden ubicarse en cualquier ruta accesible del sistema. Se recomienda:
- **Ruta relativa**: Colocar en el directorio raíz del proyecto para facilidad
- **Ruta absoluta**: Especificar la ruta completa al archivo

#### Archivos de Salida
Los archivos de salida se generarán en la ubicación especificada:
- **Ruta relativa**: Se creará en el directorio actual (raíz del proyecto)
- **Ruta absoluta**: Se creará en la ruta especificada
- **Directorio inexistente**: El programa creará los directorios necesarios

### Ejemplos de Ejecución

#### Ejemplo 1: Archivos en el directorio del proyecto
```bash
java -cp target/classes fpuna.edu.py.Main fuente.json salida.txt
```

#### Ejemplo 2: Con rutas específicas
```bash
java -cp target/classes fpuna.edu.py.Main "C:\datos\mi_json.json" "C:\resultados\tokens.txt"
```

#### Ejemplo 3: Archivo de entrada en subcarpeta
```bash
java -cp target/classes fpuna.edu.py.Main ejemplos/test.json resultado.txt
```

## Formato de Salida

### Salida Normal
Cada línea del archivo de entrada genera una línea en el archivo de salida con los tokens encontrados separados por tabulaciones:

```
L_LLAVE
LITERAL_CADENA	DOS_PUNTOS	L_CORCHETE
LITERAL_CADENA	DOS_PUNTOS	LITERAL_NUM	COMA
...
EOF
```

### Manejo de Errores

Si se encuentra un error léxico en una línea, esa línea se marca como:
```
ERROR_LEXICO
```

#### Comportamiento ante Errores:
- **Detección por línea**: Cada línea se analiza independientemente
- **Continuación**: Después de un error, el analizador continúa con la siguiente línea
- **Sin interrupción**: El programa no se detiene por errores léxicos
- **Marcado completo**: Toda la línea con error se marca como `ERROR_LEXICO`

#### Tipos de Errores Léxicos Detectados:

| Tipo de Error | Ejemplo | Descripción |
|---------------|---------|-------------|
| **Números malformados** | `25abc`, `12.34.56` | Caracteres inválidos en números o formato incorrecto |
| **Símbolos no reconocidos** | `@#$%`, `&*` | Caracteres que no forman parte de la gramática JSON |
| **Strings sin cerrar** | `"texto sin cerrar,` | Cadenas que no terminan con comillas |
| **Identificadores sin comillas** | `variable`, `válido` | Texto sin comillas que no sea palabra reservada |

#### Ejemplo de Manejo de Errores:

**Archivo de entrada con errores (`errores.json`):**
```json
{
  "nombre": "Juan",
  "edad": 25abc,
  "activo": true,
  "simbolo": @#$%,
  "cadena_mal": "sin cerrar,
  "otro": válido
}
```

**Archivo de salida generado (`salida_errores.txt`):**
```
L_LLAVE
LITERAL_CADENA	DOS_PUNTOS	LITERAL_CADENA	COMA
ERROR_LEXICO
LITERAL_CADENA	DOS_PUNTOS	PR_TRUE	COMA
ERROR_LEXICO
ERROR_LEXICO
ERROR_LEXICO
R_LLAVE
EOF
```

**Análisis línea por línea:**
- Línea 1: `{` → ✅ `L_LLAVE` (correcto)
- Línea 2: `"nombre": "Juan",` → ✅ Tokens válidos (correcto)
- Línea 3: `"edad": 25abc,` → ❌ `ERROR_LEXICO` (número malformado)
- Línea 4: `"activo": true,` → ✅ Tokens válidos (correcto)
- Línea 5: `"simbolo": @#$%,` → ❌ `ERROR_LEXICO` (símbolos inválidos)
- Línea 6: `"cadena_mal": "sin cerrar,` → ❌ `ERROR_LEXICO` (string sin cerrar)
- Línea 7: `"otro": válido` → ❌ `ERROR_LEXICO` (identificador sin comillas)
- Línea 8: `}` → ✅ `R_LLAVE` (correcto)

## Ejemplo Completo

### Archivo de entrada (`ejemplo.json`):
```json
{
  "nombre": "Juan",
  "edad": 25,
  "activo": true
}
```

### Comando de ejecución:
```bash
mvn clean install
java -cp target/classes fpuna.edu.py.Main ejemplo.json resultado.txt
```

### Archivo de salida esperado (`resultado.txt`):
```
L_LLAVE
LITERAL_CADENA	DOS_PUNTOS	LITERAL_CADENA	COMA
LITERAL_CADENA	DOS_PUNTOS	LITERAL_NUM	COMA
LITERAL_CADENA	DOS_PUNTOS	PR_TRUE
R_LLAVE
EOF
```

## Solución de Problemas

### Error: "java: command not found"
- Verificar que Java esté instalado: `java -version`
- Verificar que `JAVA_HOME` esté configurado
- Agregar Java al PATH del sistema

### Error: "mvn: command not found"
- Verificar que Maven esté instalado: `mvn -version`
- Agregar Maven al PATH del sistema

### Error: "Could not find or load main class"
- Verificar que el proyecto esté compilado correctamente: `mvn clean install`
- Si persiste, probar solo: `mvn compile`
- Verificar la ruta del classpath: `-cp target/classes`
- Verificar el nombre completo de la clase: `fpuna.edu.py.Main`

### Error de compilación o dependencias
- Limpiar y reinstalar: `mvn clean install`
- Si hay problemas de cache: `mvn clean compile -U`
- Verificar que `target/` esté siendo generado correctamente

### Error: "Uso: java Main <entrada> <salida>"
- Verificar que se proporcionen ambos argumentos (archivo de entrada y salida)
- Verificar que las rutas sean correctas y accesibles

### Error de permisos en archivos
- Verificar permisos de lectura en el archivo de entrada
- Verificar permisos de escritura en el directorio de salida

### Error: "git: command not found"
- Verificar que Git esté instalado: `git --version`
- Descargar e instalar Git desde el sitio oficial
- Reiniciar la terminal después de la instalación

## Comandos Git Útiles

### Obtener la última versión del proyecto
```bash
git pull origin main
```

### Ver el estado del repositorio
```bash
git status
```

### Ver el historial de commits
```bash
git log --oneline
```

### Cambiar a una versión específica (opcional)
```bash
git checkout [hash-del-commit]
```

### Volver a la versión principal
```bash
git checkout main
```

## Inicio Rápido (Resumen)

Para usuarios que ya tienen Java, Maven y Git instalados:

```bash
# 1. Clonar el repositorio
git clone https://github.com/lucasalfonzo11/analizador_lexico.git

# 2. Entrar al directorio
cd analizador_lexico

# 3. Instalar y compilar
mvn clean install

# 4. Ejecutar con ejemplo
java -cp target/classes fpuna.edu.py.Main fuente_ejemplo.txt output.txt
```

## Notas Adicionales

### Funcionalidades del Analizador:
- El programa maneja archivos con codificación UTF-8
- Los espacios en blanco entre tokens son ignorados automáticamente
- Los espacios dentro de strings se conservan correctamente
- El token EOF se agrega automáticamente al final del archivo de salida

### Manejo Robusto de Errores:
- En caso de error léxico, el análisis continúa con la siguiente línea
- Las líneas con errores se marcan como `ERROR_LEXICO` sin detener el programa
- Cada línea se analiza de forma independiente
- El programa es tolerante a errores y procesa todo el archivo

### Archivos de Prueba Incluidos:
- `fuente_ejemplo.txt`: Archivo JSON válido para pruebas básicas

### Archivos de Prueba Adicionales (se pueden crear):
- Archivos con errores léxicos para testing
- Archivos que mezclen líneas correctas e incorrectas

### Casos de Uso:
- **Desarrollo**: Verificar sintaxis de archivos JSON
- **Debugging**: Identificar errores léxicos específicos línea por línea
- **Educación**: Entender el funcionamiento de analizadores léxicos
- **Validación**: Comprobar que archivos JSON cumplen con la gramática definida