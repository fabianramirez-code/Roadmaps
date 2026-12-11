# Java 00 - Índice

> Objetivo: dominar Java de forma total, desde la sintaxis básica hasta la última versión, con Java 8, 11, 17, 21 y 25 como versiones de primera clase (son las que aparecen en bases de código reales).

Contraparte de frontend: [[Angular 00 - Indice]].

## Propósito

- Mapa ordenado y completo de temas, con casillas `- [ ]` para marcar avance durante meses.
- Es una hoja de ruta (qué aprender, en qué orden, cómo saber que se domina), no un tutorial: una línea por tema.
- Las notas propias del autor se enlazan desde cada fase.
- Convención de nombres: `Java 08 - Concurrencia` es la fase 8 de la hoja de ruta; `Java LTS 8` es el release Java 8. No confundir.
- Marca `(sin verificar)`: dato específico de versión que no está en la hoja de hechos verificada; confirmar en https://openjdk.org/jeps/ antes de citarlo.

## Estado verificado al 2026-11-11

| Elemento | Valor | Fuente |
|---|---|---|
| Último JDK GA | Java 27, GA 2026-09-15, no LTS, 9 JEPs | https://aliteq.com/jdk-27-whats-new-for-developers |
| GA anterior | Java 26, GA 2026-03-17, no LTS, 10 JEPs | https://www.infoq.com/news/2026/03/java26-released |
| LTS actual | Java 25 (GA 2025-09-16). Oracle Premier hasta sept 2030, Extended hasta sept 2033 | https://aliteq.com/jdk-27-whats-new-for-developers |
| Próximo LTS | Java 29, previsto sept 2027 (cadencia LTS de 2 años: 17, 21, 25, 29) | https://aliteq.com/jdk-27-whats-new-for-developers |
| JDK en desarrollo | JDK 28: Rampdown One 2026-12-03, Rampdown Two 2027-01-14, RC 2027-02-04, GA previsto 2027-03-09 (lista de JEPs aún móvil) | https://www.happycoders.eu/java/java-28-features/ |
| Spring Boot | 4.1.2 estable; 4.2.0-RC2 (GA ~2026-11-30, sin confirmar) | https://repo1.maven.org/maven2/org/springframework/boot/spring-boot/maven-metadata.xml |
| Spring Framework | 7.0.10 estable; 7.1.0-RC2 | Maven Central `spring-core` |
| Hibernate ORM | 7.4.15.Final; 8.0.0.Beta4 (no GA) | https://in.relation.to/2026/05/26/orm-74/ |
| JUnit | 6.1.3 (6.0.0 GA 2025-09-30, base Java 17) | https://docs.junit.org/6.1.0/release-notes/ |
| Maven | 3.9.16 estable; 4.0.0-rc-7 (no GA) | Maven Central `apache-maven` |
| Gradle | 9.9.1 | https://services.gradle.org/versions/current |
| Jakarta EE | 11 (junio 2025, dato secundario); Jakarta EE 12 NO publicada (JDK mínimo 21 previsto) | https://jakartaee.github.io/platform/jakartaee12/JakartaEE12ReleasePlan |

Contradicciones conocidas: la fecha práctica de fin de actualizaciones gratuitas de Oracle JDK 21 es conflictiva entre fuentes (Oracle: sept 2026; Azul: julio 2026). Confirmar en https://www.oracle.com/java/technologies/java-se-support-roadmap.html.

## Qué versión estudiar y por qué

| Versión | Por qué | Nota |
|---|---|---|
| 8 | Todavía abundante en código legado empresarial; base de lambdas, streams y `java.time` | [[Java LTS 8]] |
| 11 | LTS de transición tras 9 y 10: módulos, `var`, HTTP Client, eliminación de Java EE/CORBA | [[Java LTS 11]] |
| 17 | Línea base de Spring Boot 3/4 y JUnit 6; records, sealed, text blocks, encapsulación fuerte | [[Java LTS 17]] |
| 21 | Virtual threads, pattern matching para `switch`, Sequenced Collections | [[Java LTS 21]] |
| 25 | LTS actual: Scoped Values, Compact Source Files, Flexible Constructor Bodies, AOT | [[Java LTS 25]] |
| Última (27) y futuro | Rumbo de la plataforma: Valhalla, Lazy Constants, G1 por defecto, Structured Concurrency | [[Java 26-27 y futuro]] |

Hub de cronología y migración: [[Java 07 - Versiones y migracion]].

## Dependencias entre fases

```mermaid
flowchart TD
  F01[01 Plataforma] --> F02[02 Fundamentos]
  F02 --> F03[03 POO]
  F03 --> F04[04 APIs esenciales]
  F03 --> F05[05 Genéricos y colecciones]
  F05 --> F06[06 Funcional y Streams]
  F04 --> F07[07 Versiones y migración]
  F06 --> F07
  F06 --> F08[08 Concurrencia]
  F08 --> F09[09 JVM por dentro]
  F09 --> F10[10 Plataforma avanzada]
  F07 --> F11[11 Build y testing]
  F10 --> F11
  F11 --> F12[12 Persistencia]
  F12 --> F13[13 Spring]
  F13 --> F14[14 Arquitectura y distribuidos]
  F14 --> F15[15 Producción]
  F15 --> F16[16 Proyectos]
```

## Fases

| Nº | Resultado esperado | Tiempo aprox. | Nota |
|---|---|---|---|
| 01 | Instalar, cambiar y usar JDKs y herramientas de línea de comandos | 1-2 semanas | [[Java 01 - Plataforma, JDK y herramientas]] |
| 02 | Escribir programas procedurales correctos en Java | 4-6 semanas | [[Java 02 - Fundamentos del lenguaje]] |
| 03 | Modelar dominios con POO moderna (records, sealed, patterns) | 6-8 semanas | [[Java 03 - Programacion orientada a objetos]] |
| 04 | Dominar las APIs de uso diario (strings, tiempo, I/O, excepciones) | 6-8 semanas | [[Java 04 - APIs esenciales]] |
| 05 | Elegir y razonar sobre genéricos y colecciones | 4-6 semanas | [[Java 05 - Genericos y colecciones]] |
| 06 | Programar en estilo funcional con Streams | 3-4 semanas | [[Java 06 - Programacion funcional y Streams]] |
| 07 | Ubicar cada característica por versión y planificar migraciones | 2-3 semanas | [[Java 07 - Versiones y migracion]] |
| 08 | Escribir código concurrente correcto, incluidos virtual threads | 8-10 semanas | [[Java 08 - Concurrencia]] |
| 09 | Entender y diagnosticar la JVM (GC, JIT, memoria) | 6-8 semanas | [[Java 09 - JVM por dentro]] |
| 10 | Usar módulos, reflexión, FFM y manipulación de bytecode | 6-8 semanas | [[Java 10 - Plataforma avanzada]] |
| 11 | Construir, probar y mantener calidad con Maven/Gradle | 4-6 semanas | [[Java 11 - Build, testing y calidad]] |
| 12 | Persistir datos con SQL, JDBC, JPA y migraciones | 8-10 semanas | [[Java 12 - Persistencia y bases de datos]] |
| 13 | Construir backends con Spring Boot y Jakarta EE | 8-12 semanas | [[Java 13 - Spring y ecosistema backend]] |
| 14 | Diseñar arquitecturas y sistemas distribuidos | 8-12 semanas | [[Java 14 - Arquitectura, APIs y sistemas distribuidos]] |
| 15 | Operar, asegurar y observar Java en producción | 6-8 semanas | [[Java 15 - Produccion]] |
| 16 | Consolidar con proyectos, certificación y lectura | continuo | [[Java 16 - Proyectos y dominio]] |

Total orientativo: 12 a 18 meses a ritmo parcial. Las fases 07 y las notas por versión se pueden consultar en paralelo desde la fase 02.

## Cómo usar la hoja de ruta

1. Seguir el orden de las fases 01 a 06; después alternar según el trabajo real (8 a 10 son profundización, 11 a 15 son ecosistema).
2. Marcar cada `- [ ]` solo tras responder las preguntas de dominio sin apuntes y completar las prácticas de la fase.
3. Mantener el JDK de práctica en 25 (LTS) y un JDK 8 y 17 a mano con [[Jabba]] o [[Scoop]] para reproducir código legado.
4. Cada tema lleva etiqueta de versión (`Java 16+`) para saber si existe en 8, 11, 17, 21 o 25.
5. Consultar la nota `Java LTS N` correspondiente cuando se trabaje en un proyecto de esa versión.

## Fase terminada cuando

- [x] Todas las casillas de temas están marcadas.
- [x] Las preguntas de dominio se responden sin apuntes.
- [x] Cada práctica tiene código ejecutable en un repositorio propio.
- [x] Se puede explicar un error común de la fase con un ejemplo propio.

## Mantener la hoja al día (cada seis meses)

Con cada JDK nuevo (marzo y septiembre):

| Archivo | Qué actualizar |
|---|---|
| Este índice | Tabla "Estado verificado" (JDK GA, LTS, JDK en desarrollo, frameworks) y fecha |
| [[Java 26-27 y futuro]] | Nueva versión, JEPs, estado de proyectos OpenJDK |
| [[Java 07 - Versiones y migracion]] | Cronología y matriz "característica a release final"; fechas de soporte |
| `Java LTS N` correspondiente | Solo si el release es LTS (siguiente: Java 29, sept 2027) |
| [[Java 09 - JVM por dentro]] | Cambios de GC, valores por defecto, flags |
| [[Java 13 - Spring y ecosistema backend]] | Versiones de Spring, línea base de Java |
| [[Java 11 - Build, testing y calidad]] | Maven, Gradle, JUnit |

Retirar la marca `(sin verificar)` solo tras confirmar en https://openjdk.org/projects/jdk/NN/.

## Notas propias del autor

[[Java 8 - Notas|Java 8]] · [[Java 25 - Notas]] · [[Java 8 vs Java 25]] · [[Resumen Bugs]]

## Guías de apoyo

- Diseño (independiente del lenguaje): [[POO]] · [[Guia SOLID - Principios con ejemplos Java y Spring]] · [[Guia GRASP - Principios de asignacion de responsabilidades]] · [[Guia Arquitecturas de Software - Comparativa y Usos]] · [[Guia Arquitectura de APIs - DTOs, capas y responsabilidades]] · [[Guia CRUD - Conceptos, capas y buenas practicas]]
- Java y Spring: [[Guia Spring Boot - Anotaciones y Ventajas]] · [[Guia Lombok - Anotaciones y Buenas Practicas]]


---

# Java 01 - Plataforma, JDK y herramientas

> Resultado: instalar varios JDKs, cambiar entre ellos, compilar, ejecutar, empaquetar y depurar con las herramientas del JDK sin depender de un IDE.

**Requisitos:** ninguno · **Siguiente:** [[Java 02 - Fundamentos del lenguaje]]

## Temas

### 01_1 Historia y ediciones
- [x] 1.1 Historia de Java (Sun, Oracle, OpenJDK) — hitos desde JDK 1.0 hasta hoy; ver [[Java 07 - Versiones y migracion]]
- [x] 1.2 Ediciones: Java SE, Java EE renombrado a Jakarta EE, Java ME — qué cubre cada una
- [x] 1.3 JDK vs JRE vs JVM — qué contiene cada uno y por qué el JRE ya no se distribuye por separado
- [x] 1.4 WORA (write once, run anywhere) — cómo lo logran bytecode y JVM; sus límites reales
- [ ] 1.5 Compilación a bytecode y ejecución — ciclo fuente, `.class`, carga, interpretación y JIT
- [ ] 1.6 Cadencia de releases — un release cada seis meses (marzo y septiembre), JEP 322 (Java 10)
- [ ] 1.6 Política LTS — LTS cada dos años: 8, 11, 17, 21, 25, próximo 29 (sept 2027)
- [ ] 1.6 Proceso JEP / JCP / OpenJDK — quién propone, quién aprueba, qué es una JSR
- [ ] 1.7 Preview e incubator — qué son, cómo se habilitan (`--enable-preview --release N`, módulos `jdk.incubator.*`)
- [ ] 1.7 Ciclo de vida de una característica — incubator, preview 1..N, final, deprecación, eliminación

### 01_2 Distribuciones y licencias
- [ ] 2.1 Oracle JDK vs OpenJDK — diferencias de licencia (NFTC) y soporte
- [ ] 2.1 Eclipse Temurin — distribución comunitaria de referencia
- [ ] 2.1 Amazon Corretto — soporte a largo plazo gratuito
- [ ] 2.2 Azul Zulu — builds y soporte comercial
- [ ] 2.2 BellSoft Liberica — incluye variantes con JavaFX
- [ ] 2.2 Microsoft Build of OpenJDK
- [ ] 2.3 GraalVM — JIT Graal y native image; la línea 25.x sigue a JDK 25
- [ ] 2.3 Criterios para elegir distribución — soporte, fecha de fin de actualizaciones, licencia, certificación TCK
- [ ] 2.4 Fin de actualizaciones gratuitas por versión — Oracle JDK 17 gratis terminó en oct 2024; Temurin 17 al menos hasta oct 2027; Temurin 21 al menos hasta dic 2029

### 01_3 Instalación y gestión de versiones
- [ ] 3.1 Instalar un JDK manualmente — `JAVA_HOME` y `PATH`
- [ ] 3.1 SDKMAN — instalar, listar y cambiar JDKs (Linux/macOS/WSL)
- [ ] 3.1 [[Jabba]] — gestor de JDKs en Windows
- [ ] 3.2 [[Scoop]] — instalar JDKs en Windows con buckets
- [ ] 3.2 Verificar versión activa — `java -version`, `javac -version`, `java --version`
- [ ] 3.2 Mantener JDK 8, 11, 17, 21 y 25 en paralelo — para reproducir código legado
- [ ] 3.3 Formato de número de versión — `Runtime.version()`, esquema `feature.interim.update.patch`

### 01_4 Herramientas de línea de comandos
- [ ] 4.1 `javac` — opciones `-d`, `-cp`, `--release`, `-Xlint`, `-parameters`
- [ ] 4.1 `java` — lanzar clase, JAR (`-jar`), módulo (`-m`)
- [ ] 4.1 Lanzamiento de archivo fuente único — `java Hola.java` (Java 11+, JEP 330)
- [ ] 4.2 Lanzamiento de múltiples archivos fuente — Java 22+ (JEP 458)
- [ ] 4.2 `jshell` — REPL (Java 9+, JEP 222)
- [ ] 4.2 `jar` — crear, listar y extraer JARs; manifest
- [ ] 4.3 `javadoc` — generar documentación, snippets (Java 18+, JEP 413), comentarios Markdown (Java 23+, JEP 467)
- [ ] 4.3 `javap` — desensamblar bytecode (`-c -v -p`)
- [ ] 4.3 `jdeps` — análisis de dependencias entre módulos y paquetes
- [ ] 4.4 `jdeprscan` — detectar uso de APIs deprecadas
- [ ] 4.4 `jlink` — runtime a medida (Java 9+, JEP 282)
- [ ] 4.4 `jpackage` — instaladores nativos (incubator en 14, final en 16, JEP 392)
- [ ] 4.5 `jcmd` — comando de diagnóstico universal de la JVM
- [ ] 4.5 `jps`, `jstack`, `jmap`, `jstat`, `jinfo` — diagnóstico básico
- [ ] 4.5 `jfr` y `jconsole`/`jvisualvm` (este último ya no está en el JDK)
- [ ] 4.6 `jarsigner`, `keytool` — firma y almacenes de claves
- [ ] 4.6 `jmod`, `jimage` — formatos internos de módulos
- [ ] 4.6 `jwebserver` — Simple Web Server (Java 18+, JEP 408)
- [ ] 4.7 `jhsdb` y `serialver` — usos puntuales
- [ ] 4.8 Herramientas retiradas — `javah` (eliminado en 10), `jjs`/Nashorn (eliminado en 15, JEP 372), Pack200 (eliminado en 14, JEP 367)

### 01_5 Código, paquetes y módulos
- [ ] 5.1 Classpath — resolución y orden, wildcard `lib/*`
- [ ] 5.1 Module path — diferencia con classpath; ver [[Java 10 - Plataforma avanzada]]
- [ ] 5.1 Paquetes y estructura de directorios — convención dominio inverso
- [ ] 5.2 JAR, manifest — `Main-Class`, `Class-Path`, `Multi-Release`
- [ ] 5.2 JAR ejecutable y "fat JAR" — cuándo usarlos
- [ ] 5.2 Opciones `-X`, `-XX` y archivos `@argfiles`; variable `JAVA_TOOL_OPTIONS`

### 01_6 IDEs y depuración
- [ ] 6.1 IntelliJ IDEA — proyectos, SDK por módulo, inspecciones, atajos
- [ ] 6.1 Eclipse — workspace, perfiles de compilador
- [ ] 6.1 VS Code con Extension Pack for Java
- [ ] 6.2 Depurador — breakpoints condicionales, watch, evaluate, step into/over/out
- [ ] 6.2 Depuración remota — `-agentlib:jdwp`
- [ ] 6.2 Hot swap y limitaciones — qué cambios admite la JVM sin reiniciar
- [ ] 6.3 Convenciones de estilo — Google Java Style, Oracle Code Conventions, nombres

## Preguntas de dominio
1. ¿Qué diferencia hay entre JDK, JRE y JVM y qué se instala hoy en producción?
2. ¿Cuándo sale la próxima versión LTS y cuál es el ciclo?
3. ¿Qué significa preview y cómo se compila y ejecuta código con una característica preview?
4. ¿Qué diferencia hay entre Oracle JDK, Temurin y Corretto en licencia y soporte?
5. ¿Qué hace `--release 17` que no hace `-source 17 -target 17`?
6. ¿Cómo se ejecuta un archivo `.java` sin compilar explícitamente y desde qué versión?
7. ¿Qué diferencia hay entre classpath y module path?
8. ¿Qué contiene un JAR ejecutable y cómo declara su clase principal?
9. ¿Para qué sirven `jlink` y `jpackage` y qué los diferencia?
10. ¿Cómo se inspecciona el bytecode de una clase?
11. ¿Cómo se cambia de JDK en una sesión sin tocar variables del sistema?
12. ¿Qué es un JEP y quién lo aprueba?

## Prácticas
1. Instalar JDK 8, 17 y 25 con [[Scoop]] o [[Jabba]] y alternar entre ellos.
2. Compilar un "Hola mundo" con `javac`, empaquetarlo con `jar` y ejecutarlo con `-jar`.
3. Ejecutar un archivo fuente único y uno multi-archivo en JDK 25.
4. Desensamblar con `javap -c` un bucle `for` y un `switch`.
5. Usar `jshell` para probar `List.of`, `var` y text blocks.
6. Crear un runtime mínimo con `jlink` y medir su tamaño.
7. Generar un instalador con `jpackage`.
8. Depurar un programa con un breakpoint condicional en IntelliJ IDEA.

## Errores comunes
- Confundir la versión de `java` con la de `javac` por un `PATH` mal ordenado.
- Compilar con JDK nuevo sin `--release` y ejecutar en un JRE antiguo (`UnsupportedClassVersionError`).
- Usar un JRE/JDK sin `JAVA_HOME` en herramientas de build.
- Asumir que `-source/-target` valida la API disponible (no lo hace; `--release` sí).
- Habilitar preview en producción.
- Mezclar classpath y module path sin entender los módulos automáticos.
- Elegir una distribución sin revisar el fin de soporte gratuito.
- Ignorar `java -Xlog` y `jcmd` al diagnosticar.

## Notas relacionadas
[[Jabba]] · [[Scoop]] · [[Java 8 - Notas|Java 8]] · [[Java 25 - Ejecutar Java25Showcase]]

## Fuentes
- https://openjdk.org/jeps/
- https://openjdk.org/projects/jdk/
- https://docs.oracle.com/en/java/javase/25/docs/specs/man/index.html
- https://www.oracle.com/java/technologies/java-se-support-roadmap.html
- https://sdkman.io/


---

# Java 02 - Fundamentos del lenguaje

> Resultado: escribir programas procedurales correctos en Java, razonando sobre tipos, memoria, flujo de control y complejidad.

**Requisitos:** [[Java 01 - Plataforma, JDK y herramientas]] · **Siguiente:** [[Java 03 - Programacion orientada a objetos]]

## Temas

### 02_1 Estructura de un programa
- [ ] 1.1 Clase, método `main` clásico — `public static void main(String[] args)`
- [ ] 1.1 Archivos fuente compactos e instance main — Preview 21 (JEP 445), 22, 23, 24; Final en Java 25 (JEP 512)
- [ ] 1.1 Orden de elementos en un archivo — package, imports, tipo
- [ ] 1.2 Una clase pública por archivo — regla de nombre de archivo
- [ ] 1.2 Código de salida — `System.exit`, valor de retorno del proceso

### 02_2 Tipos primitivos y conversiones
- [ ] 2.1 Los ocho primitivos — `byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`
- [ ] 2.1 Rangos y tamaños — constantes `MIN_VALUE`/`MAX_VALUE`
- [ ] 2.1 Literales — decimal, hexadecimal, octal, binario (`0b`), guiones bajos, sufijos `L`, `f`, `d`
- [ ] 2.2 Casting explícito y promoción numérica — reglas de `byte + byte` a `int`
- [ ] 2.2 Conversiones con pérdida — `long` a `int`, `double` a `int`
- [ ] 2.2 Tipos envoltorio — `Integer`, `Long`, `Double`, `Boolean`, `Character`
- [ ] 2.3 Autoboxing y unboxing — `NullPointerException` al desempaquetar `null`
- [ ] 2.3 Caché de enteros — `Integer.valueOf` cachea -128 a 127; `==` vs `equals`
- [ ] 2.3 Aritmética sin signo — `Integer.toUnsignedString`, `divideUnsigned` (Java 8+)
- [ ] 2.4 `char` y Unicode — code points, surrogate pairs

### 02_3 Variables y alcance
- [ ] 3.1 Declaración, inicialización y valores por defecto de campos
- [ ] 3.1 Alcance — bloque, método, clase
- [ ] 3.1 Inferencia `var` — locales Java 10+ (JEP 286); en parámetros de lambda Java 11+ (JEP 323)
- [ ] 3.2 Restricciones de `var` — sin inicializador, `null`, campos, parámetros de método
- [ ] 3.2 `final` — variables, parámetros, constantes
- [ ] 3.2 Constantes `static final` y convención de nombres

### 02_4 Operadores
- [ ] 4.1 Aritméticos, relacionales, lógicos, bit a bit y desplazamientos (`>>`, `>>>`)
- [ ] 4.1 Precedencia y asociatividad
- [ ] 4.1 Cortocircuito `&&` / `||` frente a `&` / `|`
- [ ] 4.2 Operador ternario y asignación compuesta (conversión implícita)
- [ ] 4.2 Incremento y decremento — pre y post
- [ ] 4.2 Desbordamiento de enteros — `Math.addExact`, `multiplyExact`, `toIntExact`
- [ ] 4.3 Trampas de coma flotante — `0.1 + 0.2`, `NaN`, `Infinity`, comparación con epsilon
- [ ] 4.3 Semántica estricta de coma flotante — siempre estricta desde Java 17 (JEP 306)
- [ ] 4.3 División entera y módulo con negativos — `%` vs `Math.floorMod`

### 02_5 Cadenas (básico)
- [ ] 5.1 `String` como objeto inmutable — literales vs `new String`
- [ ] 5.1 Concatenación — `+`, `concat`, `StringBuilder`
- [ ] 5.1 Comparación — `equals`, `equalsIgnoreCase`, `compareTo`
- [ ] 5.2 Métodos básicos — `length`, `charAt`, `substring`, `indexOf`, `split`, `trim`
- [ ] 5.2 Text blocks — Final en Java 15 (JEP 378); ver [[Java 04 - APIs esenciales]]

### 02_6 Control de flujo
- [ ] 6.1 `if` / `else if` / `else`
- [ ] 6.1 `switch` sentencia clásica — fall-through y `break`
- [ ] 6.1 `switch` expresión con `->` y `yield` — Final en Java 14 (JEP 361)
- [ ] 6.2 `switch` sobre `String` y `enum`; exhaustividad en expresiones
- [ ] 6.2 `for`, `for` mejorado, `while`, `do-while`
- [ ] 6.2 `break` y `continue` etiquetados
- [ ] 6.3 Bucles infinitos y condiciones de salida
- [ ] 6.3 Pattern matching en `switch` — adelanto; ver [[Java 03 - Programacion orientada a objetos]]

### 02_7 Arrays
- [ ] 7.1 Declaración, creación e inicialización, `length`
- [ ] 7.1 Arrays multidimensionales y arrays irregulares (jagged)
- [ ] 7.1 Covarianza de arrays y `ArrayStoreException`
- [ ] 7.2 `java.util.Arrays` — `sort`, `binarySearch`, `fill`, `copyOf`, `copyOfRange`, `equals`, `deepEquals`, `toString`, `deepToString`, `asList`, `stream`
- [ ] 7.3 `Arrays.mismatch` y `Arrays.compare` — Java 9+
- [ ] 7.3 `Arrays.parallelSort` y `parallelPrefix` — Java 8+
- [ ] 7.3 Arrays y varargs

### 02_8 Métodos
- [ ] 8.1 Declaración, parámetros, retorno, firma
- [ ] 8.1 Sobrecarga — resolución en tiempo de compilación, ambigüedades con boxing
- [ ] 8.1 Varargs — reglas y trampas con `null`
- [ ] 8.2 Paso por valor — referencias se copian; efecto sobre objetos mutables
- [ ] 8.2 Recursión — caso base, profundidad, `StackOverflowError`
- [ ] 8.2 Métodos `static` — cuándo usarlos

### 02_9 Memoria (modelo mental)
- [ ] 9.1 Stack (pila) y Heap (montón) — variables locales, frames, objetos
- [ ] 9.1 Referencias, `null` y alias
- [ ] 9.1 Garbage Collection (recolección de basura) — idea general; detalle en [[Java 09 - JVM por dentro]]
- [ ] 9.2 Identidad vs igualdad (`==` vs `equals`)

### 02_10 Paquetes e imports
- [ ] 10.1 `package`, `import`, imports estáticos, conflicto de nombres
- [ ] 10.1 Declaraciones de import de módulo — Final en Java 25 (JEP 511)
- [ ] 10.1 `java.lang` implícito

### 02_11 Comentarios y documentación
- [ ] 11.1 Comentarios de línea y bloque
- [ ] 11.1 Javadoc — `@param`, `@return`, `@throws`, `{@code}`, `{@link}`
- [ ] 11.1 Comentarios de documentación en Markdown — Final en Java 23 (JEP 467)
- [ ] 11.2 Convenciones de nombres — `CamelCase`, `camelCase`, `UPPER_SNAKE`, paquetes en minúsculas

### 02_12 Entrada y salida de consola
- [ ] 12.1 `System.out`, `System.err`, `printf` y `String.format`
- [ ] 12.1 `Scanner` sobre `System.in`
- [ ] 12.1 `System.console()` y `IO` de consola — `java.lang.IO` en Java 25 (JEP 512)
- [ ] 12.2 Argumentos de línea de comandos

### 02_13 Algoritmos y complejidad básica
- [ ] 13.1 Notación Big-O — constante, logarítmica, lineal, `n log n`, cuadrática
- [ ] 13.1 Búsqueda lineal y binaria
- [ ] 13.1 Ordenamientos — burbuja, inserción, selección, merge, quick
- [ ] 13.2 Recursión vs iteración
- [ ] 13.2 Manipulación de cadenas y arrays — palíndromos, anagramas, two-pointers
- [ ] 13.2 Números — primos, MCD, Fibonacci, factorial con desbordamiento

## Preguntas de dominio
1. ¿Por qué `Integer a = 127, b = 127; a == b` es `true` y con 128 puede ser `false`?
2. ¿Qué imprime `0.1 + 0.2 == 0.3` y por qué?
3. ¿Qué diferencia hay entre `a++` y `++a` dentro de una expresión?
4. ¿Qué ocurre al hacer `byte b = 10; b += 5;` y por qué compila?
5. ¿Por qué Java es "paso por valor" también para objetos?
6. ¿Qué diferencia hay entre `switch` sentencia y `switch` expresión?
7. ¿Qué es el desbordamiento de `int` y cómo detectarlo?
8. ¿Dónde viven en memoria variables locales, objetos y estáticos?
9. ¿Qué restricciones tiene `var`?
10. ¿Qué hace `>>>` frente a `>>`?
11. ¿Cuál es la complejidad de `Arrays.sort` para primitivos y para objetos?
12. ¿Cuándo es válido un `main` sin `public static void`?

## Prácticas
1. Implementar una calculadora de consola con validación de entrada.
2. Escribir FizzBuzz, factorial y Fibonacci de forma iterativa y recursiva; medir el desbordamiento.
3. Implementar búsqueda binaria y tres ordenamientos propios; comparar con `Arrays.sort`.
4. Provocar y explicar `StackOverflowError`, `ArrayIndexOutOfBoundsException` y `NumberFormatException`.
5. Reproducir las trampas del caché de `Integer` y de coma flotante en `jshell`.
6. Reescribir un `switch` clásico a `switch` expresión.
7. Documentar un método con Javadoc y generar el HTML con `javadoc`.
8. Resolver 20 ejercicios de algoritmos básicos en un archivo fuente compacto (JDK 25).

## Errores comunes
- Comparar `String` y wrappers con `==`.
- Olvidar `break` en un `switch` clásico (fall-through).
- Usar `float`/`double` para dinero.
- Ignorar el desbordamiento silencioso de enteros.
- Modificar un array mientras se itera con índice equivocado.
- Confundir `=` con `==` en condiciones booleanas.
- Usar `var` donde el tipo deja de ser evidente.
- Dividir enteros esperando un resultado decimal.
- Variables no inicializadas en ramas condicionales.

## Notas relacionadas
[[Resumen Bugs]] · [[Java 8 - Notas|Java 8]] · [[Java 25 - Ejecutar Java25Showcase]]

## Fuentes
- https://docs.oracle.com/javase/specs/jls/se25/html/index.html
- https://docs.oracle.com/javase/tutorial/java/
- https://openjdk.org/jeps/286
- https://openjdk.org/jeps/361
- https://openjdk.org/jeps/512


---

# Java 03 - Programación orientada a objetos

> Resultado: modelar dominios con clases, interfaces, enums, records y sealed types, aplicando principios de diseño y patrones con modismos Java modernos.

**Requisitos:** [[Java 02 - Fundamentos del lenguaje]] · **Siguiente:** [[Java 04 - APIs esenciales]]

## Temas

### 03_1 Clases y objetos
- [ ] 1.1 Clase, objeto, instancia, estado y comportamiento
- [ ] 1.1 Campos, métodos y miembros `static`
- [ ] 1.1 Constructores — por defecto, sobrecarga, encadenamiento con `this(...)`
- [ ] 1.2 Cuerpos de constructor flexibles — sentencias antes de `super(...)`: P1 en 22 (JEP 447), P2 23, P3 24, Final en Java 25 (JEP 513)
- [ ] 1.3 Orden de inicialización — campos estáticos, bloques estáticos, campos de instancia, bloques de instancia, constructor
- [ ] 1.4 `this` y `super`
- [ ] 1.4 Encapsulación y modificadores de acceso — `private`, package-private, `protected`, `public`
- [ ] 1.4 `static` — miembros, bloques, clases anidadas estáticas
- [ ] 1.5 Métodos factoría estáticos y patrón builder

### 03_2 Herencia y polimorfismo
- [ ] 2.1 Herencia simple de clases — `extends`
- [ ] 2.1 Reglas de sobrescritura (`@Override`) — visibilidad, tipo de retorno covariante, excepciones
- [ ] 2.1 Polimorfismo y despacho dinámico — resolución en tiempo de ejecución
- [ ] 2.2 Ocultamiento de campos y métodos estáticos (hiding)
- [ ] 2.2 Clases abstractas — cuándo usarlas
- [ ] 2.2 Interfaces — contrato, herencia múltiple de tipo
- [ ] 2.3 Métodos `default` y `static` en interfaces — Java 8
- [ ] 2.3 Métodos `private` en interfaces — Java 9
- [ ] 2.3 Problema del diamante con `default` — `Interface.super.metodo()`
- [ ] 2.4 Composición vs herencia — preferir composición
- [ ] 2.4 `final` en clases y métodos
- [ ] 2.4 Acoplamiento y cohesión

### 03_3 Métodos de `Object`
- [ ] 3.1 Contrato de `equals` — reflexivo, simétrico, transitivo, consistente, `null`
- [ ] 3.1 Contrato de `hashCode` — consistente con `equals`
- [ ] 3.1 `toString` útil
- [ ] 3.2 `clone` y por qué suele evitarse — constructor de copia, factoría
- [ ] 3.2 `finalize` — deprecado para eliminación en Java 18 (JEP 421); usar `Cleaner` o try-with-resources
- [ ] 3.2 `getClass`, `wait`, `notify` — ver [[Java 08 - Concurrencia]]
- [ ] 3.3 `compareTo` y consistencia con `equals`

### 03_4 Clases anidadas
- [ ] 4.1 Clase interna (inner) — referencia implícita a la externa, fugas de memoria
- [ ] 4.1 Clase anidada estática
- [ ] 4.1 Clase local
- [ ] 4.2 Clase anónima — vs lambda
- [ ] 4.2 Clases internas e interfaces — control de acceso con "nest-based access" (Java 11, JEP 181)

### 03_5 Enums
- [ ] 5.1 Enum básico — constantes, `values`, `valueOf`, `ordinal`, `name`
- [ ] 5.1 Campos, constructores y métodos en enums
- [ ] 5.1 Cuerpos específicos por constante
- [ ] 5.2 Enums que implementan interfaces
- [ ] 5.2 `EnumSet` y `EnumMap`
- [ ] 5.2 `switch` sobre enums y exhaustividad
- [ ] 5.3 Enum como singleton y máquina de estados

### 03_6 Records
- [ ] 6.1 Record — Preview 14 (JEP 359), 15; Final en Java 16 (JEP 395)
- [ ] 6.1 Constructor compacto y canónico
- [ ] 6.1 Métodos adicionales, campos estáticos, interfaces
- [ ] 6.2 Limitaciones — sin herencia, campos finales
- [ ] 6.2 Records genéricos y anidados
- [ ] 6.2 Records como DTOs y claves de mapa
- [ ] 6.3 Serialización de records

### 03_7 Sealed classes e interfaces
- [ ] 7.1 `sealed`, `permits`, `non-sealed`, `final` — P1 en 15 (JEP 360), P2 16, Final en Java 17 (JEP 409)
- [ ] 7.1 Jerarquías cerradas y tipos de datos algebraicos con records
- [ ] 7.1 Exhaustividad en `switch` sobre jerarquías selladas

### 03_8 Pattern matching
- [ ] 8.1 `instanceof` con patrón — P1 14 (JEP 305), P2 15; Final en Java 16 (JEP 394)
- [ ] 8.1 `switch` con patrones — P1 17 (JEP 406); Final en Java 21 (JEP 441)
- [ ] 8.1 Guardas `when` y dominancia de patrones
- [ ] 8.2 Patrones de record — Final en Java 21 (JEP 440)
- [ ] 8.2 Patrones anidados y `null` en `switch`
- [ ] 8.2 Variables y patrones sin nombre (`_`) — Preview 21 (JEP 443); Final en Java 22 (JEP 456)
- [ ] 8.3 Tipos primitivos en patrones — Preview 23 (JEP 455), P2 24, P3 25, P4 26, P5 27; según una única fuente, retirado y se eliminará en 28 (sin verificar). No es final en ninguna versión
- [ ] 8.4 String Templates — Preview 21/22 y retirada antes de 23 (no usar)

### 03_9 Inmutabilidad
- [ ] 9.1 Objetos inmutables — campos `final`, sin setters, copias defensivas
- [ ] 9.1 Records e inmutabilidad superficial
- [ ] 9.1 Colecciones inmutables — ver [[Java 05 - Genericos y colecciones]]
- [ ] 9.2 Clases basadas en valor (value-based) — advertencias en Java 16 (JEP 390)
- [ ] 9.3 Project Valhalla — JEP 401 Value Classes en Preview, objetivo JDK 28 (en desarrollo); ver [[Java 26-27 y futuro]]

### 03_10 Anotaciones (básico)
- [ ] 10.1 Anotaciones estándar — `@Override`, `@Deprecated`, `@SuppressWarnings`, `@FunctionalInterface`, `@SafeVarargs`
- [ ] 10.1 Definir anotaciones propias — retención y destino
- [ ] 10.1 Anotaciones de tipo y repetibles — Java 8
- [ ] 10.2 Detalle de procesamiento — ver [[Java 10 - Plataforma avanzada]]

### 03_11 Principios de diseño
- [ ] 11.1 SOLID — ver [[Guia SOLID - Principios con ejemplos Java y Spring]]
- [ ] 11.1 GRASP — ver [[Guia GRASP - Principios de asignacion de responsabilidades]]
- [ ] 11.1 DRY, KISS, YAGNI, ley de Demeter
- [ ] 11.2 Programar contra interfaces, "tell, don't ask"
- [ ] 11.2 Más conceptos de POO — [[POO]]

### 03_12 Patrones de diseño GoF
Cada patrón con su modismo Java.

| Categoría | Patrones y modismo Java |
|---|---|
| Creacionales | Singleton (enum), Factory Method (método estático), Abstract Factory, Builder (clase anidada o record), Prototype (constructor de copia) |
| Estructurales | Adapter (clase o lambda), Bridge, Composite (sealed + record), Decorator (`InputStream` wrappers), Facade, Flyweight (`Integer.valueOf`), Proxy (`java.lang.reflect.Proxy`) |
| Comportamiento | Chain of Responsibility, Command (`Runnable`), Interpreter, Iterator (`Iterable`), Mediator, Memento, Observer (`Flow`), State (enum), Strategy (lambda), Template Method, Visitor (switch con patrones sobre sealed) |

- [ ] 12.1 Creacionales — implementar los cinco
- [ ] 12.1 Estructurales — implementar los siete
- [ ] 12.1 De comportamiento — implementar los once
- [ ] 12.2 Reemplazar Visitor por `switch` con patrones sobre jerarquía sellada — Java 21+
- [ ] 12.2 Antipatrones — God object, Anemic domain model, Singleton global mutable

## Preguntas de dominio
1. ¿Cuál es el orden exacto de inicialización al instanciar una subclase?
2. ¿Qué contrato deben cumplir `equals` y `hashCode`?
3. ¿Cuándo preferir interfaz o clase abstracta?
4. ¿Qué diferencia hay entre sobrecarga y sobrescritura?
5. ¿Qué es un record y qué NO es (qué restricciones tiene)?
6. ¿Para qué sirve `sealed` y cómo habilita `switch` exhaustivo?
7. ¿Qué diferencia hay entre clase interna, anidada estática y anónima?
8. ¿Por qué `clone` es problemático?
9. ¿Qué hace `non-sealed`?
10. ¿Qué es una clase value-based y qué implica para `synchronized`?
11. ¿Cuándo es mejor composición que herencia?
12. ¿Cómo se expresa un tipo de dato algebraico en Java 21?
13. ¿Qué cambia entre `instanceof` clásico y con patrón?

## Prácticas
1. Modelar un sistema de figuras con interfaz sellada y records, y calcular áreas con `switch` con patrones.
2. Implementar `equals`/`hashCode` a mano y verificar el contrato con pruebas.
3. Reescribir una jerarquía con herencia profunda usando composición.
4. Implementar 6 patrones GoF distintos con lambdas donde corresponda.
5. Crear una máquina de estados con enum y cuerpos por constante.
6. Convertir un DTO mutable con Lombok ([[Guia Lombok - Anotaciones y Buenas Practicas]]) a record.
7. Escribir una clase inmutable con copias defensivas y probar que no se rompe.
8. Aplicar SOLID a un diseño existente y documentar la violación corregida.

## Errores comunes
- Sobrescribir `equals` sin `hashCode`.
- Herencia para reutilizar código en lugar de composición.
- Exponer colecciones mutables internas.
- Llamar métodos sobrescribibles desde el constructor.
- Usar `clone()` o `finalize()` en código nuevo.
- Abusar de getters/setters (modelo anémico).
- Singleton con estado mutable global.
- Creer que un record es profundamente inmutable.
- Usar `instanceof` en cascada en vez de polimorfismo o `switch` con patrones.

## Notas relacionadas
[[POO]] · [[Guia SOLID - Principios con ejemplos Java y Spring]] · [[Guia GRASP - Principios de asignacion de responsabilidades]] · [[Guia Lombok - Anotaciones y Buenas Practicas]] · [[Guia Arquitecturas de Software - Comparativa y Usos]]

## Fuentes
- https://docs.oracle.com/javase/specs/jls/se25/html/index.html
- https://openjdk.org/jeps/395
- https://openjdk.org/jeps/409
- https://openjdk.org/jeps/441
- https://openjdk.org/jeps/440
- https://openjdk.org/jeps/456
- https://openjdk.org/jeps/513
- Effective Java, Joshua Bloch


---

# Java 04 - APIs esenciales

> Resultado: usar con criterio las APIs estándar de uso diario (cadenas, tiempo, números, excepciones, I/O, red, logging, criptografía) y conocer sus trampas.

**Requisitos:** [[Java 03 - Programacion orientada a objetos]] · **Siguiente:** [[Java 05 - Genericos y colecciones]]

## Temas

### 04_1 Cadenas en profundidad
- [ ] 1.1 Internals de `String` — pool de literales, inmutabilidad, `intern`
- [ ] 1.1 Compact Strings — Java 9 (JEP 254): representación Latin-1 o UTF-16
- [ ] 1.1 `StringBuilder` vs `StringBuffer` — cuándo cada uno; capacidad inicial
- [ ] 1.2 Concatenación con `invokedynamic` — Java 9+
- [ ] 1.2 Text blocks — Final en Java 15 (JEP 378): indentación, escapes, `\s`, `\<newline>`
- [ ] 1.2 Métodos de `String` añadidos en 11 — `isBlank`, `lines`, `strip`, `stripLeading`, `stripTrailing`, `repeat`
- [ ] 1.3 Métodos añadidos en 12 a 15 — `indent`, `transform`, `stripIndent`, `translateEscapes`, `formatted`
- [ ] 1.3 Métodos añadidos en 21 — `indexOf` con rango, `splitWithDelimiters`, `StringBuilder.repeat`
- [ ] 1.3 `String.format`, `printf`, `Formatter` — especificadores y `Locale`
- [ ] 1.4 Unicode, code points y normalización — `Normalizer`
- [ ] 1.4 UTF-8 por defecto — Java 18 (JEP 400): efecto en `Charset.defaultCharset()`
- [ ] 1.4 `HexFormat` — Java 17
- [ ] 1.5 Base64 — `java.util.Base64`, variantes URL y MIME (Java 8)

### 04_2 Expresiones regulares
- [ ] 2.1 `Pattern`, `Matcher`, `find`, `matches`, `group`, grupos con nombre
- [ ] 2.1 Flags, cuantificadores voraces, perezosos y posesivos
- [ ] 2.1 Lookahead y lookbehind
- [ ] 2.2 Rendimiento y ReDoS (backtracking catastrófico)
- [ ] 2.2 `replaceAll` con lambdas — `Matcher.replaceAll(Function)` (Java 9)

### 04_3 Números
- [ ] 3.1 `Math`, `StrictMath`, funciones exactas (`addExact`, etc.)
- [ ] 3.1 `BigInteger` — operaciones, primalidad, rendimiento
- [ ] 3.1 `BigDecimal` — escala, precisión, `MathContext`, `RoundingMode`
- [ ] 3.2 Manejo de dinero — `BigDecimal` con escala fija o unidades menores; no `double`
- [ ] 3.2 `equals` vs `compareTo` en `BigDecimal`
- [ ] 3.2 `Math.clamp` — Java 21

### 04_4 Fecha y hora
- [ ] 4.1 `java.time` — Java 8 (JEP 150): `LocalDate`, `LocalTime`, `LocalDateTime`
- [ ] 4.1 `Instant`, `ZonedDateTime`, `OffsetDateTime`, `ZoneId`, `ZoneOffset`
- [ ] 4.1 `Duration` vs `Period`
- [ ] 4.2 `DateTimeFormatter` y parseo (ISO-8601)
- [ ] 4.2 `TemporalAdjusters`, `ChronoUnit`, `Clock` para pruebas
- [ ] 4.2 Zonas horarias y horario de verano — trampas
- [ ] 4.3 API legada — `Date`, `Calendar`, `SimpleDateFormat` (no thread-safe); conversión con `toInstant`
- [ ] 4.3 `java.sql.Timestamp` y mapeo JDBC 4.2 de `java.time`

### 04_5 Optional
- [ ] 5.1 `Optional` — Java 8: `map`, `flatMap`, `filter`, `orElse`, `orElseGet`, `orElseThrow`
- [ ] 5.1 `ifPresentOrElse`, `or`, `stream` — Java 9
- [ ] 5.1 `isEmpty` — Java 11
- [ ] 5.2 `Optional` como tipo de retorno, no en campos ni parámetros
- [ ] 5.2 `OptionalInt`, `OptionalLong`, `OptionalDouble`

### 04_6 Excepciones
- [ ] 6.1 Jerarquía — `Throwable`, `Error`, `Exception`, `RuntimeException`
- [ ] 6.1 Checked vs unchecked — criterio de diseño
- [ ] 6.1 `try`/`catch`/`finally` — orden, multi-catch, rethrow preciso
- [ ] 6.2 `try-with-resources` — `AutoCloseable`, orden de cierre; recursos efectivamente finales (Java 9)
- [ ] 6.2 Excepciones suprimidas — `getSuppressed`, `addSuppressed`
- [ ] 6.2 Excepciones personalizadas — cuándo crearlas, causa encadenada
- [ ] 6.3 Mensajes útiles de `NullPointerException` — Final en Java 14 (JEP 358)
- [ ] 6.3 Buenas prácticas — no tragar excepciones, no usar para control de flujo, fail fast
- [ ] 6.3 `StackOverflowError`, `OutOfMemoryError` — qué se puede y qué no recuperar
- [ ] 6.4 `Objects.requireNonNull` y validación de argumentos
- [ ] 6.4 `assert` — habilitación con `-ea`
- [ ] 6.4 `StackWalker` — Java 9

### 04_7 Entrada/salida clásica
- [ ] 7.1 Streams de bytes — `InputStream`, `OutputStream`, buffering
- [ ] 7.1 Readers y Writers — codificaciones, `InputStreamReader`
- [ ] 7.1 `File` (legado), `RandomAccessFile`
- [ ] 7.2 `PrintStream`, `Scanner`, `Console`
- [ ] 7.2 `InputStream.transferTo` y `readAllBytes` — Java 9

### 04_8 NIO y NIO.2
- [ ] 8.1 `Path`, `Paths`, `Path.of` — Java 11 para `Path.of`
- [ ] 8.1 `Files` — `readString`, `writeString` (Java 11), `lines`, `walk`, `list`, `copy`, `move`
- [ ] 8.1 Atributos de archivo, enlaces simbólicos, permisos
- [ ] 8.2 Canales y buffers — `ByteBuffer`, `FileChannel`, direct buffers
- [ ] 8.2 `MappedByteBuffer` y buffers mapeados no volátiles (Java 14, JEP 352)
- [ ] 8.2 `WatchService`
- [ ] 8.3 `AsynchronousFileChannel` y NIO selector (`Selector`, `SocketChannel`)
- [ ] 8.3 Canales de socket de dominio Unix — Java 16 (JEP 380)
- [ ] 8.3 Reimplementación de la API de sockets legados — Java 13 (JEP 353) y `DatagramSocket` en 15 (JEP 373)

### 04_9 Serialización
- [ ] 9.1 `Serializable`, `serialVersionUID`, `transient`
- [ ] 9.1 Peligros de la deserialización — gadget chains, no deserializar datos no confiables
- [ ] 9.1 Filtros de deserialización — Java 9; específicos de contexto en Java 17 (JEP 415)
- [ ] 9.2 Alternativas — JSON (Jackson), Protobuf, Avro; ver [[Java 14 - Arquitectura, APIs y sistemas distribuidos]]

### 04_10 Red y HTTP
- [ ] 10.1 `java.net` — `URI`, `URL`, `Socket`, `ServerSocket`, `InetAddress`
- [ ] 10.1 SPI de resolución de direcciones — Java 18 (JEP 418)
- [ ] 10.1 `HttpClient` — incubator en 9, estándar en Java 11 (JEP 321): sync, async, HTTP/2, WebSocket
- [ ] 10.2 HTTP/3 en `HttpClient` — Final en Java 26 (JEP 517)
- [ ] 10.2 Simple Web Server — Java 18 (JEP 408)
- [ ] 10.2 TLS 1.3 — Java 11 (JEP 332)
- [ ] 10.3 `HttpURLConnection` (legado)

### 04_11 Utilidades
- [ ] 11.1 `Objects` — `equals`, `hash`, `toString`, `requireNonNullElse`, `checkIndex`
- [ ] 11.1 `Random`, `ThreadLocalRandom`, `SecureRandom`
- [ ] 11.1 API de generadores aleatorios — Java 17 (JEP 356): `RandomGenerator`, `RandomGeneratorFactory`
- [ ] 11.2 `UUID` — versiones, `randomUUID`
- [ ] 11.2 `Locale`, i18n, `ResourceBundle`, `NumberFormat`, `MessageFormat`, `Collator`
- [ ] 11.2 `Properties` y `java.util.prefs`
- [ ] 11.3 `Runtime`, `System` — `getProperty`, `getenv`, `nanoTime`, `currentTimeMillis`, `gc`
- [ ] 11.3 `ProcessBuilder` y `ProcessHandle` — Java 9 para `ProcessHandle`
- [ ] 11.3 `Timer`/`TimerTask` y `ScheduledExecutorService` — ver [[Java 08 - Concurrencia]]
- [ ] 11.4 Stable Values / Lazy Constants — Preview 25 (JEP 502) renombrado en 26; Preview 26 (JEP 526) y 27 (JEP 531)

### 04_12 Logging
- [ ] 12.1 `java.util.logging`
- [ ] 12.1 `System.Logger` — Java 9
- [ ] 12.1 SLF4J como fachada
- [ ] 12.2 Logback y Log4j2 — configuración, appenders, niveles
- [ ] 12.2 Logging estructurado y MDC — ver [[Java 15 - Produccion]]
- [ ] 12.2 No registrar datos sensibles; costo de construir mensajes

### 04_13 Criptografía (visión general)
- [ ] 13.1 JCA/JCE — `MessageDigest`, `Cipher`, `Signature`, `KeyStore`, `SecureRandom`
- [ ] 13.1 Curve25519/448 — Java 11 (JEP 324); ChaCha20-Poly1305 — Java 11 (JEP 329)
- [ ] 13.1 EdDSA — Java 15 (JEP 339)
- [ ] 13.2 API de Key Encapsulation Mechanism — Final en Java 21 (JEP 452)
- [ ] 13.2 Key Derivation Function API — P1 en 24 (JEP 478), Final en Java 25 (JEP 510)
- [ ] 13.3 Criptografía poscuántica — ML-KEM y ML-DSA Final en Java 24 (JEP 496, 497); intercambio híbrido en TLS 1.3 Final en Java 27 (JEP 527)
- [ ] 13.4 Codificación PEM — P1 en 25 (JEP 470), P2 26 (JEP 524), P3 27 (JEP 538); Final objetivo JDK 28 (JEP 542, en desarrollo)
- [ ] 13.5 Hash de contraseñas — bcrypt, Argon2 (no `MessageDigest` directo)

## Preguntas de dominio
1. ¿Por qué `String` es inmutable y qué implica `intern`?
2. ¿Cuándo usar `StringBuilder` y cuándo basta `+`?
3. ¿Qué diferencia hay entre `LocalDateTime`, `ZonedDateTime` e `Instant`?
4. ¿Por qué no usar `double` para dinero y qué alternativa usar?
5. ¿Cuándo usar checked vs unchecked exceptions?
6. ¿Qué ocurre si `close()` lanza excepción dentro de un try-with-resources?
7. ¿Por qué es peligrosa la deserialización y cómo se mitiga?
8. ¿Qué diferencia hay entre `Files.walk` y `Files.list`?
9. ¿Qué ventajas ofrece `HttpClient` sobre `HttpURLConnection`?
10. ¿Cuándo usar `Optional` y cuándo no?
11. ¿Cómo evitar ReDoS en regex?
12. ¿Cómo conseguir un número aleatorio criptográficamente seguro?
13. ¿Qué cambió con UTF-8 por defecto en Java 18?

## Prácticas
1. Implementar un procesador de texto con regex (extracción de logs con grupos con nombre).
2. Calcular facturas con `BigDecimal` y reglas de redondeo; probar con casos límite.
3. Escribir utilidades de fechas que manejen cambios de horario de verano; probarlas con `Clock` fijo.
4. Copiar un árbol de directorios con NIO.2 y observarlo con `WatchService`.
5. Crear una jerarquía de excepciones de dominio con causa encadenada y pruebas.
6. Consumir una API REST con `HttpClient` de forma síncrona y asíncrona.
7. Configurar SLF4J + Logback con MDC y salida JSON.
8. Cifrar y descifrar con AES-GCM y firmar con Ed25519.

## Errores comunes
- `new BigDecimal(0.1)` en lugar de `BigDecimal.valueOf` o el constructor con `String`.
- `SimpleDateFormat` compartido entre hilos.
- `catch (Exception e) {}` vacío.
- Concatenar `String` en bucles.
- Usar `Optional.get()` sin comprobar.
- Confiar en `Charset.defaultCharset()` en versiones previas a 18.
- Deserializar datos no confiables con `ObjectInputStream`.
- Usar `LocalDateTime` para instantes absolutos.
- Registrar contraseñas, tokens o datos personales.
- Usar `Random` para tokens de seguridad.

## Notas relacionadas
[[Java 8 - Notas|Java 8]] · [[Resumen Bugs]] · [[Guia Arquitectura de APIs - DTOs, capas y responsabilidades]]

## Fuentes
- https://docs.oracle.com/en/java/javase/25/docs/api/index.html
- https://openjdk.org/jeps/321
- https://openjdk.org/jeps/517
- https://openjdk.org/jeps/415
- https://openjdk.org/jeps/510
- https://docs.oracle.com/javase/tutorial/datetime/


---

# Java 05 - Genéricos y colecciones

> Resultado: diseñar con genéricos, elegir la colección correcta según su estructura interna y complejidad, e implementar estructuras de datos clásicas a mano.

**Requisitos:** [[Java 03 - Programacion orientada a objetos]] · **Siguiente:** [[Java 06 - Programacion funcional y Streams]]

## Temas

### 05_1 Genéricos
- [ ] 1.1 Clases, interfaces y métodos genéricos — parámetros de tipo
- [ ] 1.1 Inferencia de tipos y diamante `<>` — diamante con clases anónimas en Java 9
- [ ] 1.1 Tipos acotados — `<T extends Number & Comparable<T>>`
- [ ] 1.2 Wildcards — `?`, `? extends`, `? super`
- [ ] 1.2 PECS (Producer Extends, Consumer Super)
- [ ] 1.3 Borrado de tipos (type erasure) y consecuencias — sin `new T()`, sin `instanceof List<String>`, sobrecarga ambigua
- [ ] 1.4 Métodos puente (bridge methods)
- [ ] 1.4 Contaminación del heap (heap pollution) — `@SafeVarargs`
- [ ] 1.4 Tipos reificables — qué son y por qué importan para arrays
- [ ] 1.5 Cotas recursivas — `<T extends Comparable<T>>`, `Enum<E extends Enum<E>>`
- [ ] 1.5 Genéricos y arrays — por qué no se pueden crear arrays genéricos
- [ ] 1.5 Reglas de subtipado — `List<Object>` no es supertipo de `List<String>`
- [ ] 1.6 Captura de wildcard (wildcard capture)
- [ ] 1.6 Futuro: genéricos especializados (Valhalla); no incluidos en JDK 28 (ver [[Java 26-27 y futuro]])

### 05_2 Jerarquía del framework
- [ ] 2.1 `Iterable` y `Collection`
- [ ] 2.1 `List`, `Set`, `Queue`, `Deque`, `Map` — contratos
- [ ] 2.1 `SortedSet`/`NavigableSet`, `SortedMap`/`NavigableMap`
- [ ] 2.2 Colecciones secuenciadas — `SequencedCollection`, `SequencedSet`, `SequencedMap`: Final en Java 21 (JEP 431)
- [ ] 2.2 `Collection.toArray`, `removeIf` (Java 8), `stream`

### 05_3 Implementaciones e internals
| Implementación | Estructura | Operaciones clave |
|---|---|---|
| `ArrayList` | Array redimensionable | get O(1), add amortizado O(1), insert/remove medio O(n) |
| `LinkedList` | Lista doblemente enlazada | acceso O(n), add/remove en extremos O(1) |
| `ArrayDeque` | Array circular | push/pop/offer/poll O(1) |
| `PriorityQueue` | Heap binario | offer/poll O(log n), peek O(1) |
| `HashMap` | Tabla hash + árboles | get/put O(1) medio, O(log n) con treeificación |
| `LinkedHashMap` | Hash + lista enlazada | orden de inserción o acceso (LRU) |
| `TreeMap` | Árbol rojo-negro | O(log n), orden natural |
| `HashSet` / `TreeSet` | Respaldados por `HashMap`/`TreeMap` | igual que su mapa |
| `EnumMap` | Array indexado por ordinal | O(1) |
| `IdentityHashMap` | Compara por `==` | O(1) |
| `WeakHashMap` | Claves débiles | limpieza por GC |

- [ ] 3.1 `ArrayList` — capacidad, crecimiento, `ensureCapacity`, `trimToSize`
- [ ] 3.1 `LinkedList` — cuándo realmente conviene (casi nunca)
- [ ] 3.1 `ArrayDeque` — preferida a `Stack` y `LinkedList` como pila/cola
- [ ] 3.2 `PriorityQueue` — orden con `Comparator`, no es ordenada al iterar
- [ ] 3.2 `HashMap` — función hash, colisiones, factor de carga 0.75, redimensionamiento (resize)
- [ ] 3.2 Treeificación — bucket pasa de lista a árbol (umbral 8, tabla mínima 64)
- [ ] 3.3 `LinkedHashMap` — `accessOrder` y `removeEldestEntry` para caché LRU
- [ ] 3.3 `TreeMap` y `TreeSet` — `NavigableMap`: `floorKey`, `ceilingKey`, `subMap`
- [ ] 3.3 `HashSet` y `LinkedHashSet`
- [ ] 3.4 `EnumMap` y `EnumSet`
- [ ] 3.4 `IdentityHashMap`, `WeakHashMap`
- [ ] 3.4 Legadas — `Vector`, `Stack`, `Hashtable`, `Enumeration`: por qué evitarlas
- [ ] 3.5 `BitSet`

### 05_4 Ordenación y comparación
- [ ] 4.1 `Comparable` y `compareTo`
- [ ] 4.1 `Comparator` — `comparing`, `thenComparing`, `reversed`, `nullsFirst`, `naturalOrder` (Java 8)
- [ ] 4.1 Consistencia entre `compareTo` y `equals`
- [ ] 4.2 Estabilidad del ordenamiento (TimSort para objetos, dual-pivot quicksort para primitivos)

### 05_5 Iteración
- [ ] 5.1 `Iterator` y `ListIterator`
- [ ] 5.1 `Spliterator` — Java 8; base de los streams paralelos
- [ ] 5.1 Fail-fast vs fail-safe — `ConcurrentModificationException`, `modCount`
- [ ] 5.2 Eliminar durante la iteración — `Iterator.remove`, `removeIf`
- [ ] 5.2 `forEach`, `forEachRemaining`

### 05_6 Colecciones inmutables y utilidades
- [ ] 6.1 Vistas no modificables — `Collections.unmodifiableList`
- [ ] 6.1 Fábricas inmutables — `List.of`, `Set.of`, `Map.of`, `Map.entry`, `Map.ofEntries` (Java 9, JEP 269)
- [ ] 6.1 `List.copyOf`, `Set.copyOf`, `Map.copyOf` — Java 10
- [ ] 6.2 Diferencia entre vista no modificable e inmutable
- [ ] 6.2 Hostilidad a `null` en fábricas inmutables
- [ ] 6.3 `Collections` — `sort`, `shuffle`, `reverse`, `binarySearch`, `frequency`, `nCopies`, `synchronizedList`, `emptyList`
- [ ] 6.4 `Arrays.asList` — vista de tamaño fijo
- [ ] 6.5 Métodos de `Map` de Java 8 — `getOrDefault`, `putIfAbsent`, `computeIfAbsent`, `compute`, `merge`, `replaceAll`
- [ ] 6.6 `reversed()`, `getFirst`, `getLast`, `addFirst`, `removeLast` en `List` — Java 21 (JEP 431)

### 05_7 Colecciones concurrentes (puntero)
- [ ] 7.1 `ConcurrentHashMap`, `CopyOnWriteArrayList`, `ConcurrentLinkedQueue`, `BlockingQueue` — detalle en [[Java 08 - Concurrencia]]

### 05_8 Elección y estructuras a mano
- [ ] 8.1 Árbol de decisión para elegir colección — acceso, orden, duplicados, concurrencia
- [ ] 8.1 Implementar lista enlazada, pila, cola y deque
- [ ] 8.1 Implementar tabla hash con encadenamiento
- [ ] 8.2 Implementar heap binario y `PriorityQueue`
- [ ] 8.2 Implementar árbol binario de búsqueda y recorridos (pre, in, post, nivel)
- [ ] 8.2 Árbol AVL o rojo-negro (conceptual)
- [ ] 8.3 Grafo — lista de adyacencia, BFS, DFS, Dijkstra
- [ ] 8.3 Trie y union-find
- [ ] 8.3 Algoritmos: ordenamientos, búsqueda binaria, programación dinámica básica, backtracking
- [ ] 8.4 Caché LRU con `LinkedHashMap`

## Preguntas de dominio
1. ¿Cómo funciona `HashMap.put` desde el hash hasta la treeificación?
2. ¿Qué pasa en el redimensionamiento y cuál es su costo?
3. ¿Qué es PECS y cuándo se aplica?
4. ¿Qué consecuencias tiene el borrado de tipos?
5. ¿Por qué no se puede crear `new List<String>[10]`?
6. ¿Cuándo usar `LinkedList` frente a `ArrayList`?
7. ¿Qué diferencia hay entre `unmodifiableList` y `List.of`?
8. ¿Qué es fail-fast y cómo se evita `ConcurrentModificationException`?
9. ¿Qué contrato exige `TreeMap` a sus claves?
10. ¿Qué agregan las Sequenced Collections y desde qué versión?
11. ¿Qué es la contaminación del heap?
12. ¿Cómo se implementa un LRU con `LinkedHashMap`?

## Prácticas
1. Implementar `MiArrayList<T>` y `MiHashMap<K,V>` con pruebas.
2. Escribir un método genérico `max` con cota recursiva y otro con wildcards (PECS).
3. Medir `ArrayList` vs `LinkedList` vs `ArrayDeque` con JMH (ver [[Java 09 - JVM por dentro]]).
4. Crear una clave de `HashMap` con `hashCode` malo y observar el efecto en rendimiento.
5. Implementar un LRU cache con `LinkedHashMap`.
6. Resolver 15 problemas de estructuras de datos eligiendo la colección y justificándola.
7. Reproducir `ConcurrentModificationException` y corregirla de tres formas.
8. Implementar Dijkstra con `PriorityQueue`.

## Errores comunes
- Usar tipos crudos (`List` sin parámetro).
- Mutar la clave de un `HashMap` después de insertarla.
- `hashCode` inconsistente con `equals`.
- `Arrays.asList` y luego `add` (lanza excepción).
- Eliminar dentro de un `for` mejorado.
- Asumir que `HashMap` conserva el orden.
- Usar `Stack`/`Vector`/`Hashtable` en código nuevo.
- `List.of` con elementos `null`.
- Usar `LinkedList` por "inserciones rápidas" sin medir.
- Comparador que resta enteros (desbordamiento).

## Notas relacionadas
[[Streams]] · [[Filter]] · [[Java 8 - Notas|Java 8]]

## Fuentes
- https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/package-summary.html
- https://docs.oracle.com/javase/tutorial/java/generics/
- https://openjdk.org/jeps/431
- https://openjdk.org/jeps/269
- Effective Java, Joshua Bloch


---

# Java 06 - Programación funcional y Streams

> Resultado: escribir código declarativo con lambdas, interfaces funcionales y la API de Streams, y saber cuándo no usarlos.

**Requisitos:** [[Java 05 - Genericos y colecciones]] · **Siguiente:** [[Java 07 - Versiones y migracion]]

## Temas

### 06_1 Lambdas y interfaces funcionales
- [ ] 1.1 Sintaxis de lambda — Java 8 (JSR 335, JEP 126); ver [[λ - Lambdas]]
- [ ] 1.1 Interfaz funcional y `@FunctionalInterface`
- [ ] 1.1 Inferencia de tipos en lambdas y `var` en parámetros — Java 11 (JEP 323)
- [ ] 1.2 Paquete `java.util.function` completo: `Function`, `BiFunction`, `UnaryOperator`, `BinaryOperator`, `Supplier`, `Consumer`, `BiConsumer`, `Predicate`, `BiPredicate`
- [ ] 1.3 Variantes primitivas — `IntFunction`, `ToIntFunction`, `IntPredicate`, `IntUnaryOperator`, `IntSupplier`, `LongX`, `DoubleX`, `BooleanSupplier`, `ObjIntConsumer`
- [ ] 1.4 Métodos por defecto — `andThen`, `compose`, `negate`, `and`, `or`, `Function.identity`
- [ ] 1.4 `Predicate.not` — Java 11
- [ ] 1.4 Lambdas vs clases anónimas — `this`, alcance, bytecode con `invokedynamic`
- [ ] 1.5 Interfaces funcionales del JDK fuera de `java.util.function` — `Runnable`, `Callable`, `Comparator`

### 06_2 Referencias a métodos
- [ ] 2.1 Cuatro tipos — estática, de instancia ligada, de instancia no ligada, de constructor (`Clase::new`); ver [[Method references]]
- [ ] 2.2 Referencias a constructores de arrays (`int[]::new`)
- [ ] 2.2 Cuándo preferir referencia a lambda

### 06_3 Closures y funciones de orden superior
- [ ] 3.1 Variables capturadas — efectivamente finales; ver [[Closures]]
- [ ] 3.1 Captura de `this` y fugas de memoria
- [ ] 3.1 Funciones de orden superior — recibir y devolver funciones; ver [[Callbacks - HOF]]
- [ ] 3.2 Composición de funciones y currying en Java
- [ ] 3.2 Lambdas reutilizables — ver [[Reusable Lambdas]]
- [ ] 3.2 Firmas funcionales — ver [[Firmas]]
- [ ] 3.3 Paradigma — ver [[Functional Programming]]

### 06_4 Optional (modismos)
- [ ] 4.1 Encadenar con `map`/`flatMap`/`filter`; evitar `isPresent` + `get`
- [ ] 4.1 `orElseThrow()` sin argumentos — Java 10
- [ ] 4.1 Anti-patrones: `Optional` en campos, parámetros y colecciones

### 06_5 Stream API
- [ ] 5.1 Concepto — pipeline: fuente, operaciones intermedias, terminal; ver [[Streams]]
- [ ] 5.2 Creación — `collection.stream()`, `Stream.of`, `Arrays.stream`, `Stream.generate`, `Stream.iterate`, `Stream.empty`, `Stream.concat`, `Stream.builder`, `Files.lines`, `String.chars`
- [ ] 5.3 `Stream.iterate` con predicado y `Stream.ofNullable` — Java 9
- [ ] 5.4 Intermedias sin estado — `filter` ([[Filter]]), `map`, `flatMap` ([[FlatMap, sum]]), `peek`, `mapToInt`, `mapToObj`, `boxed`
- [ ] 5.5 Intermedias con estado — `distinct`, `sorted`, `limit`, `skip`
- [ ] 5.5 `takeWhile` y `dropWhile` — Java 9
- [ ] 5.5 `mapMulti` — Java 16
- [ ] 5.6 Terminales — `forEach` ([[forEach()]]), `forEachOrdered`, `collect`, `reduce`, `count`, `min`, `max`, `toArray`
- [ ] 5.7 Terminales de cortocircuito — `findFirst`, `findAny`, `anyMatch`, `allMatch`, `noneMatch`
- [ ] 5.7 `Stream.toList()` — Java 16; lista inmutable
- [ ] 5.7 Pereza (laziness) — nada se ejecuta sin terminal
- [ ] 5.8 Cortocircuito y orden de evaluación elemento a elemento
- [ ] 5.8 Orden de encuentro (encounter order), `unordered`
- [ ] 5.8 Reutilización — un stream se consume una vez
- [ ] 5.9 `flatMapToInt`, `Stream.flatMap` con optionals
- [ ] 5.9 Efectos secundarios y requisitos de no interferencia, `stateless` y `associativity`

### 06_6 Collectors
- [ ] 6.1 `toList`, `toSet`, `toCollection`, `joining`, `counting`, `summingX`, `averagingX`, `summarizingX`, `minBy`, `maxBy`
- [ ] 6.2 `groupingBy` — clasificador, mapa downstream, colector downstream
- [ ] 6.2 `partitioningBy`
- [ ] 6.2 `toMap` — claves duplicadas lanzan excepción, función de mezcla, tipo de mapa
- [ ] 6.3 `mapping`, `filtering`, `flatMapping` — Java 9 para `filtering`/`flatMapping`
- [ ] 6.3 `reducing`, `collectingAndThen`
- [ ] 6.3 `teeing` — Java 12
- [ ] 6.4 `toUnmodifiableList/Set/Map` — Java 10
- [ ] 6.4 Colectores personalizados — `Collector.of`, características
- [ ] 6.4 `Collectors.groupingByConcurrent`

### 06_7 Streams primitivos
- [ ] 7.1 `IntStream`, `LongStream`, `DoubleStream` — `range`, `rangeClosed`, `sum`, `average`, `summaryStatistics`
- [ ] 7.1 Conversiones — `boxed`, `mapToObj`, `asLongStream`
- [ ] 7.1 Evitar boxing en rutas calientes

### 06_8 Streams paralelos
- [ ] 8.1 `parallel()`/`parallelStream()` y `ForkJoinPool.commonPool`
- [ ] 8.1 Cuándo ayudan — datos grandes, operaciones costosas y sin estado, fuentes que se dividen bien
- [ ] 8.1 Riesgos — I/O bloqueante, estado compartido, orden, contención en el pool común
- [ ] 8.2 Medir con JMH antes de paralelizar; ver [[Java 09 - JVM por dentro]]

### 06_9 Stream Gatherers
- [ ] 9.1 `Gatherer` — P1 en 22 (JEP 461), P2 23 (JEP 473), Final en Java 24 (JEP 485)
- [ ] 9.1 Gatherers integrados — `windowFixed`, `windowSliding`, `fold`, `scan`, `mapConcurrent`
- [ ] 9.1 Escribir un gatherer propio con estado

### 06_10 Diseño funcional en Java
- [ ] 10.1 Funciones puras y efectos laterales
- [ ] 10.1 Inmutabilidad y estructuras de datos persistentes (concepto)
- [ ] 10.1 Records y sealed types como tipos de datos algebraicos
- [ ] 10.2 Manejo de errores sin excepciones — `Optional`, tipos `Result` propios
- [ ] 10.2 Evaluación perezosa con `Supplier`
- [ ] 10.2 Librerías: Vavr (visión general)

### 06_11 Cuándo no usar streams
- [ ] 11.1 Bucles simples con índices o mutación — un `for` es más legible
- [ ] 11.1 Excepciones checked dentro de lambdas
- [ ] 11.1 Depuración difícil y stack traces opacos
- [ ] 11.2 Streams anidados complejos y `peek` para lógica
- [ ] 11.2 Rendimiento en rutas críticas pequeñas

### 06_12 Disponibilidad por versión
| Característica | Final en |
|---|---|
| Lambdas, streams, `Optional`, `java.time` | 8 |
| `takeWhile`/`dropWhile`, `Collectors.filtering/flatMapping` | 9 |
| `Collectors.toUnmodifiable*` | 10 |
| `var` en lambda | 11 |
| `Predicate.not` | 11 |
| `Collectors.teeing` | 12 |
| `Stream.toList`, `mapMulti` | 16 |
| Gatherers | 24 |

## Preguntas de dominio
1. ¿Qué diferencia hay entre operación intermedia y terminal y por qué importa la pereza?
2. ¿Por qué las variables capturadas deben ser efectivamente finales?
3. ¿Qué cuatro tipos de referencia a método existen? Dar un ejemplo de cada uno.
4. ¿Qué pasa con `toMap` si hay claves duplicadas?
5. ¿Cuándo un stream paralelo empeora el rendimiento?
6. ¿Qué diferencia hay entre `map` y `flatMap`?
7. ¿Qué hace `reduce` y qué condiciones debe cumplir el acumulador en paralelo?
8. ¿Qué problema resuelven los Gatherers que los Collectors no?
9. ¿Qué diferencia hay entre `Stream.toList()` y `collect(Collectors.toList())`?
10. ¿Qué es currying y cómo se emula en Java?
11. ¿Por qué `peek` no debe usarse para lógica?
12. ¿Cuándo un `for` clásico es mejor que un stream?

## Prácticas
1. Reescribir 10 bucles imperativos como streams y comparar legibilidad.
2. Implementar un colector personalizado (por ejemplo, percentiles).
3. Agrupar ventas por mes y producto con `groupingBy` anidado y `teeing`.
4. Escribir un `Gatherer` de ventana deslizante.
5. Medir un `parallelStream` con JMH frente a secuencial.
6. Crear una biblioteca pequeña de funciones componibles (`Function`, `Predicate`).
7. Repetir los ejercicios de [[Java 8 - Notas|Java 8]] y reescribirlos con características posteriores (`toList`, `takeWhile`).
8. Manejar excepciones checked en lambdas con un wrapper propio.

## Errores comunes
- Reusar un stream ya consumido (`IllegalStateException`).
- Modificar la fuente durante el pipeline.
- Usar `forEach` con estado compartido en un stream paralelo.
- `Collectors.toMap` sin función de mezcla.
- Encadenar `sorted` antes de `limit` sin necesidad.
- Boxing excesivo en lugar de streams primitivos.
- Usar `parallelStream` con I/O bloqueante en el pool común.
- Abusar de streams para lógica con efectos laterales.

## Notas relacionadas
[[Java 8 - Notas|Java 8]] · [[λ - Lambdas]] · [[Functional Programming]] · [[Firmas]] · [[Closures]] · [[Callbacks - HOF]] · [[Method references]] · [[Reusable Lambdas]] · [[Streams]] · [[Filter]] · [[FlatMap, sum]] · [[forEach()]] · [[Java LTS 8]]

## Fuentes
- https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/stream/package-summary.html
- https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/function/package-summary.html
- https://openjdk.org/jeps/485
- https://openjdk.org/jeps/126


---

# Java 07 - Versiones y migración

> Resultado: ubicar cualquier característica en el release que la hizo final, leer la cronología de Java y planificar una migración entre LTS con herramientas concretas.

**Requisitos:** [[Java 06 - Programacion funcional y Streams]] · **Siguiente:** [[Java 08 - Concurrencia]]

Notas por versión: [[Java LTS 8]] · [[Java LTS 11]] · [[Java LTS 17]] · [[Java LTS 21]] · [[Java LTS 25]] · [[Java 26-27 y futuro]]

## Temas

### 07_1 Cronología de releases
| Release | GA | LTS |
|---|---|---|
| JDK 1.0 | 1996 | no |
| 1.1, 1.2, 1.3, 1.4 | 1997 a 2002 | no |
| 5 | 2004 | no |
| 6 | 2006 | no |
| 7 | 2011 | no |
| 8 | 2014-03-18 | sí |
| 9 | 2017-09-21 | no |
| 10 | 2018-03-20 | no |
| 11 | 2018-09-25 | sí |
| 12 | 2019-03-19 | no |
| 13 | 2019-09-17 | no |
| 14 | 2020-03-17 | no |
| 15 | 2020-09-16 | no |
| 16 | 2021-03-16 | no |
| 17 | 2021-09-14 | sí |
| 18 | 2022-03-22 | no |
| 19 | 2022-09-20 | no |
| 20 | 2023-03-21 | no |
| 21 | 2023-09-19 | sí |
| 22 | 2024-03-19 | no |
| 23 | 2024-09-17 | no |
| 24 | 2025-03-18 | no |
| 25 | 2025-09-16 | sí |
| 26 | 2026-03-17 | no |
| 27 | 2026-09-15 | no (último GA) |
| 28 | 2027-03-09 (previsto) | no (en desarrollo) |
| 29 | sept 2027 (previsto) | sí (próximo LTS) |

- [ ] 1.1 Memorizar la cadencia — seis meses entre releases y dos años entre LTS desde 17 (antes tres años: 11 a 17)
- [ ] 1.1 Entender el cambio de versionado — JEP 322 (Java 10)
- [ ] 1.1 Saber ubicar cada release en su nota `Java LTS N`

### 07_2 Hitos previos a Java 8
Checklist de los releases 1.2 a 7 en [[Java LTS 8]] (sección "Hitos previos a Java 8").

### 07_3 Matriz: característica a release final
| Característica | Final en | JEP / nota |
|---|---|---|
| Lambdas, default methods | 8 | JEP 126 |
| Streams, `Optional` | 8 | JEP 107 |
| `java.time` | 8 | JEP 150 |
| Anotaciones de tipo y repetibles | 8 | JEP 104, JEP 120 |
| Metaspace (sin PermGen) | 8 | JEP 122 |
| Módulos (JPMS) | 9 | JSR 376 |
| Métodos privados en interfaces | 9 | JEP 213 |
| Fábricas de colecciones | 9 | JEP 269 |
| `jshell` | 9 | JEP 222 |
| `var` local | 10 | JEP 286 |
| Variables `var` en parámetros de lambda | 11 | JEP 323 |
| Lanzamiento de fuente único | 11 | JEP 330 |
| `HttpClient` | 11 | JEP 321 |
| Expresiones `switch` | 14 | JEP 361 |
| Helpful NPE | 14 | JEP 358 |
| Text blocks | 15 | JEP 378 |
| `instanceof` con patrón | 16 | JEP 394 |
| Records | 16 | JEP 395 |
| Clases selladas | 17 | JEP 409 |
| Pattern matching para `switch` | 21 | JEP 441 |
| Patrones de record | 21 | JEP 440 |
| Virtual threads | 21 | JEP 444 |
| Sequenced Collections | 21 | JEP 431 |
| Variables y patrones sin nombre | 22 | JEP 456 |
| FFM API | 22 | JEP 454 |
| Lanzamiento multi-archivo | 22 | JEP 458 |
| Comentarios Markdown | 23 | JEP 467 |
| Class-File API | 24 | JEP 484 |
| Stream Gatherers | 24 | JEP 485 |
| Scoped Values | 25 | JEP 506 |
| Imports de módulo | 25 | JEP 511 |
| Archivos fuente compactos / instance main | 25 | JEP 512 |
| Cuerpos de constructor flexibles | 25 | JEP 513 |
| Structured Concurrency | no final (P7 en 27; Final previsto en 28, JEP 543, en desarrollo) | |
| Tipos primitivos en patrones | no final (retirado según una fuente, sin verificar) | JEP 455 y siguientes |
| String Templates | retirado | JEP 430, 459 |
| Value classes | Preview objetivo 28 | JEP 401 |

Esta matriz es solo un índice de consulta; el detalle de cada JEP y su checklist están en las notas por versión (enlazadas arriba).

- [ ] 3.1 Reproducir esta matriz de memoria
- [ ] 3.1 Explicar el ciclo de vida de una característica preview

### 07_4 Ciclo de vida preview
- [ ] 4.1 Incubator → Preview → Final → deprecación → eliminación
- [ ] 4.1 Un preview puede cambiar entre rondas o retirarse (String Templates)
- [ ] 4.1 Preview requiere `--enable-preview` y compilar con `--release` igual al JDK de ejecución
- [ ] 4.2 El bytecode con preview solo corre en el mismo release

### 07_5 Soporte y fin de vida (por proveedor)
| Versión | Oracle | Otros |
|---|---|---|
| 17 | Premier hasta sept 2026, Extended hasta sept 2029; actualizaciones gratuitas de Oracle JDK 17 terminaron en oct 2024 | Temurin 17 al menos hasta oct 2027 |
| 21 | Actualizaciones gratuitas (NFTC) hasta sept 2026, luego licencia OTN; fecha práctica conflictiva entre fuentes | Temurin 21 al menos hasta dic 2029 |
| 25 | Premier hasta sept 2030, Extended hasta sept 2033; gratis (NFTC) planificado hasta sept 2028 | |
| 27 | Premier hasta marzo 2027, sin Extended | |
| 29 | Premier hasta sept 2032, Extended hasta sept 2035 (previsto) | |
- [ ] 5.1 Revisar fechas en https://www.oracle.com/java/technologies/java-se-support-roadmap.html (datos de terceros en este cuadro)
- [ ] 5.2 Comparar soporte de Temurin, Corretto, Zulu y otros

### 07_6 Playbook 8 a 11
- [ ] 6.1 Reemplazo de módulos Java EE/CORBA eliminados (JEP 320) — añadir dependencias Jakarta/JAXB como bibliotecas
- [ ] 6.1 JavaFX ya no incluido
- [ ] 6.1 Acceso reflectivo ilegal a internos — avisos en 9 a 15
- [ ] 6.2 `sun.misc.*`/`jdk.internal.*` y `--add-opens`
- [ ] 6.2 Cambio de versionado de `java.version`
- [ ] 6.2 Nashorn deprecado (JEP 335), Pack200 deprecado (JEP 336)
- [ ] 6.3 Verificar `jdeps --jdk-internals` y `jdeprscan`
- [ ] 6.3 Actualizar plugins de build y bibliotecas que manipulan bytecode (ASM, ByteBuddy, Lombok, Mockito)
- [ ] 6.3 G1 pasa a GC por defecto (Java 9)
- [ ] 6.4 Adaptar scripts de arranque que usaban `-XX:+UseConcMarkSweepGC`, flags eliminados

### 07_7 Playbook 11 a 17
- [ ] 7.1 Eliminación de CMS (Java 14, JEP 363), Nashorn (15, JEP 372), Pack200 (14, JEP 367)
- [ ] 7.1 Encapsulación fuerte: `--illegal-access=deny` en 16 (JEP 396), flag eliminado en 17 (JEP 403)
- [ ] 7.1 Desactivación de biased locking (JEP 374)
- [ ] 7.2 Eliminación de RMI Activation (JEP 407), del compilador AOT/JIT experimental (JEP 410)
- [ ] 7.2 Security Manager deprecado para eliminación (JEP 411)
- [ ] 7.2 Semántica estricta de coma flotante (JEP 306)
- [ ] 7.3 Bibliotecas que dependen de reflexión profunda (Hibernate, Spring, Jackson, Mockito) — versiones compatibles
- [ ] 7.3 Aprovechar `--release 17`, records, sealed, text blocks

### 07_8 Playbook 17 a 21
- [ ] 8.1 UTF-8 por defecto (JEP 400) — revisar lectura/escritura de archivos
- [ ] 8.1 Finalización deprecada para eliminación (JEP 421)
- [ ] 8.1 Advertencia de carga dinámica de agentes (JEP 451)
- [ ] 8.2 Deprecación del puerto Windows x86 de 32 bits (JEP 449)
- [ ] 8.2 Adoptar virtual threads con cuidado de pinning; Sequenced Collections
- [ ] 8.2 Verificar frameworks (Spring Boot 3.2+ para virtual threads)

### 07_9 Playbook 21 a 25
- [ ] 9.1 Security Manager deshabilitado permanentemente (JEP 486)
- [ ] 9.1 Eliminación del puerto x86 de 32 bits (JEP 479 Windows, JEP 503 Linux)
- [ ] 9.1 `sun.misc.Unsafe` — advertencias (JEP 471, JEP 498)
- [ ] 9.2 JNI: advertencias de acceso nativo no restringido (JEP 472)
- [ ] 9.2 Eliminación de ZGC no generacional (JEP 490); Generational ZGC por defecto (JEP 474)
- [ ] 9.2 Mejora: virtual threads sin pinning en `synchronized` (JEP 491)
- [ ] 9.3 Mejora: Scoped Values, Class-File API, Gatherers finales
- [ ] 9.3 Opcional: AOT cache (JEP 483, 514, 515), Compact Object Headers (JEP 519)
- [ ] 9.4 Mirar hacia delante: "final means final" (JEP 500, Java 26), Applet API eliminada (JEP 504, Java 26), `Thread.stop()` eliminado (26), G1 por defecto en todo entorno (JEP 523, 27)

### 07_10 Herramientas de migración
- [ ] 10.1 `jdeps` — dependencias y uso de APIs internas
- [ ] 10.1 `jdeprscan` — APIs deprecadas
- [ ] 10.1 OpenRewrite — recetas automatizadas (`UpgradeToJava17`, `UpgradeSpringBoot_3_x`)
- [ ] 10.2 `--release N` frente a `-source/-target`
- [ ] 10.2 Multi-release JARs — `Multi-Release: true`, `META-INF/versions/N`
- [ ] 10.2 Toolchains en Maven/Gradle para compilar con distintos JDKs
- [ ] 10.3 Migrar `javax.*` a `jakarta.*` — ver [[Java 13 - Spring y ecosistema backend]]
- [ ] 10.4 Estrategia: compilar con JDK nuevo y `--release` antiguo, subir gradualmente, pruebas de regresión y comparación de rendimiento

## Preguntas de dominio
1. ¿En qué release se hizo final cada una de: records, sealed, pattern matching para `switch`, virtual threads, Scoped Values?
2. ¿Qué dejó de existir en el JDK al pasar de 8 a 11?
3. ¿Qué cambió de la encapsulación de internos entre 9, 16 y 17?
4. ¿Qué diferencia hay entre `--release` y `-source/-target`?
5. ¿Qué es un multi-release JAR?
6. ¿Cuál es el LTS actual y el próximo, y cuándo?
7. ¿Qué características que existieron como preview fueron retiradas?
8. ¿Qué comprobaciones automáticas se hacen antes de migrar?
9. ¿Por qué UTF-8 por defecto puede romper una aplicación?
10. ¿Qué GC es el predeterminado en 8, 9+, 27?
11. ¿Qué librerías suelen bloquear una migración y por qué?
12. ¿Qué es el "estado final" de una característica preview?

## Prácticas
1. Tomar un proyecto en Java 8 y ejecutar `jdeps --jdk-internals` y `jdeprscan`.
2. Migrar 8 a 11 y documentar cada fallo.
3. Migrar 11 a 17 y activar records, text blocks y `instanceof` con patrón.
4. Migrar 17 a 21 y probar virtual threads en un endpoint bloqueante.
5. Migrar 21 a 25 y medir arranque con AOT cache.
6. Construir un JAR multi-release con una clase alternativa para 17.
7. Aplicar OpenRewrite a un proyecto de ejemplo.
8. Mantener una tabla propia de "dependencias bloqueantes" y su versión corregida.

## Errores comunes
- Saltar versiones LTS sin probar.
- Confiar en que compila como prueba de compatibilidad (el fallo es en ejecución).
- Ignorar avisos de acceso reflectivo hasta que rompen en 17.
- Dejar `--add-opens` permanentes en lugar de actualizar la librería.
- Migrar JDK y framework (Spring Boot, `javax` a `jakarta`) en un solo paso.
- No revisar flags de JVM obsoletos en scripts de despliegue.
- Olvidar la imagen base del contenedor al subir de JDK.

## Notas relacionadas
[[Java 8 vs Java 25]] · [[Java 25 - Notas]] · [[Java 25 - Ventajas principales]] · [[Java 8 - Notas|Java 8]]

## Fuentes
- https://openjdk.org/projects/jdk/
- https://en.wikipedia.org/wiki/Java_version_history
- https://www.oracle.com/java/technologies/java-se-support-roadmap.html
- https://docs.openrewrite.org/
- https://docs.oracle.com/en/java/javase/25/migrate/


---

# Java 08 - Concurrencia

> Resultado: escribir código concurrente correcto y eficiente, elegir entre threads de plataforma, virtual threads y estructuras de `java.util.concurrent`, y diagnosticar problemas de concurrencia.

**Requisitos:** [[Java 06 - Programacion funcional y Streams]] · **Siguiente:** [[Java 09 - JVM por dentro]]

## Temas

### 08_1 Fundamentos de hilos
- [ ] 1.1 Proceso vs hilo; concurrencia vs paralelismo
- [ ] 1.1 `Thread`, `Runnable`, `Callable`
- [ ] 1.1 Ciclo de vida — NEW, RUNNABLE, BLOCKED, WAITING, TIMED_WAITING, TERMINATED
- [ ] 1.2 `start` vs `run`, `join`, `sleep`, `yield`, daemon threads
- [ ] 1.2 Interrupción — `interrupt`, `isInterrupted`, `InterruptedException`
- [ ] 1.2 `Thread.stop()` — eliminado en Java 26 (JDK-8368226)
- [ ] 1.3 `UncaughtExceptionHandler`
- [ ] 1.3 `Thread.onSpinWait` — Java 9

### 08_2 Sincronización básica
- [ ] 2.1 `synchronized` — método, bloque, monitor, reentrancia
- [ ] 2.1 `wait`, `notify`, `notifyAll` — condición en bucle
- [ ] 2.1 `volatile` — visibilidad, no atomicidad
- [ ] 2.2 Biased locking deshabilitado y deprecado — Java 15 (JEP 374)

### 08_3 Modelo de memoria de Java
- [ ] 3.1 Java Memory Model — happens-before
- [ ] 3.1 Reordenamiento, visibilidad y atomicidad
- [ ] 3.1 Publicación segura — `final`, `volatile`, inicialización estática, holder idiom
- [ ] 3.2 Double-checked locking correcto
- [ ] 3.2 Inmutabilidad como estrategia de seguridad en hilos
- [ ] 3.2 Estrategias: confinamiento al hilo, inmutabilidad, sincronización, estructuras concurrentes

### 08_4 Problemas de vida
- [ ] 4.1 Condiciones de carrera (race condition) y data race
- [ ] 4.1 Deadlock — condiciones, orden de adquisición de locks
- [ ] 4.1 Livelock y starvation
- [ ] 4.2 Inversión de prioridad

### 08_5 `java.util.concurrent`
- [ ] 5.1 `Executor`, `ExecutorService`, `Executors` — fábricas
- [ ] 5.1 `ThreadPoolExecutor` — tamaños de core/max, cola, política de rechazo
- [ ] 5.1 Dimensionamiento de pools — CPU-bound vs I/O-bound, Little's law
- [ ] 5.2 `ScheduledExecutorService`
- [ ] 5.2 `Future`, cancelación, `invokeAll`, `invokeAny`
- [ ] 5.3 `CompletableFuture` — Java 8: `supplyAsync`, `thenApply`, `thenCompose`, `thenCombine`, `allOf`, `anyOf`, `exceptionally`, `handle`
- [ ] 5.4 `CompletableFuture` posterior — `orTimeout`, `completeOnTimeout`, `delayedExecutor` (Java 9)
- [ ] 5.4 Executors propios para `CompletableFuture`; evitar el pool común para I/O
- [ ] 5.4 Locks — `Lock`, `ReentrantLock`, `tryLock`, `lockInterruptibly`
- [ ] 5.5 `ReadWriteLock` y `ReentrantReadWriteLock`
- [ ] 5.5 `StampedLock` — Java 8: lecturas optimistas
- [ ] 5.5 `Condition`
- [ ] 5.6 Atómicos — `AtomicInteger`, `AtomicReference`, `AtomicLongArray`, CAS
- [ ] 5.6 `LongAdder`, `LongAccumulator` — Java 8; alta contención
- [ ] 5.6 `VarHandle` — Java 9 (JEP 193)
- [ ] 5.7 Sincronizadores — `CountDownLatch`, `CyclicBarrier`, `Semaphore`, `Phaser`, `Exchanger`
- [ ] 5.8 Colecciones concurrentes — `ConcurrentHashMap` (operaciones atómicas, `compute`), `CopyOnWriteArrayList`, `ConcurrentSkipListMap`, `ConcurrentLinkedQueue`
- [ ] 5.9 Colas bloqueantes — `ArrayBlockingQueue`, `LinkedBlockingQueue`, `SynchronousQueue`, `PriorityBlockingQueue`, `DelayQueue`, `LinkedTransferQueue`
- [ ] 5.10 Fork/Join — `ForkJoinPool`, `RecursiveTask`, work stealing, common pool
- [ ] 5.10 `ThreadLocal` y `InheritableThreadLocal` — fugas en pools

### 08_6 Virtual threads
- [ ] 6.1 Concepto — Preview 19 (JEP 425), P2 20 (JEP 436), Final en Java 21 (JEP 444)
- [ ] 6.1 Creación — `Thread.ofVirtual()`, `Executors.newVirtualThreadPerTaskExecutor()`
- [ ] 6.1 Carrier threads y planificador (`ForkJoinPool`)
- [ ] 6.2 Pinning con `synchronized` — corregido en Java 24 (JEP 491)
- [ ] 6.2 Pinning residual tras Java 24 (JEP 491) — llamadas nativas/FFM e inicializadores de clase
- [ ] 6.2 Cuándo ayudan — I/O bloqueante masivo; cuándo no — CPU-bound
- [ ] 6.3 No usar pools de virtual threads; limitar con `Semaphore`
- [ ] 6.3 Diagnóstico — `jcmd Thread.dump_to_file`, eventos JFR de pinning
- [ ] 6.3 Virtual threads y `ThreadLocal`

### 08_7 Concurrencia estructurada y valores con ámbito
- [ ] 7.1 Structured Concurrency — I1 19, I2 20, P1 21 (JEP 453), P2..P6 hasta 26, P7 en 27 (JEP 533); Final previsto en 28 (JEP 543, en desarrollo). No es final aún
- [ ] 7.2 `StructuredTaskScope` y políticas de cierre
- [ ] 7.2 Scoped Values — I1 20, P1 21, P2 22, P3 23, P4 24, Final en Java 25 (JEP 506)
- [ ] 7.2 Scoped Values vs `ThreadLocal`

### 08_8 Flujos reactivos
- [ ] 8.1 Reactive Streams y `java.util.concurrent.Flow` — Java 9 (JEP 266)
- [ ] 8.1 Backpressure
- [ ] 8.1 Project Reactor y RxJava (visión general); ver [[Java 13 - Spring y ecosistema backend]]
- [ ] 8.2 Reactivo vs virtual threads — cuándo elegir cada modelo

### 08_9 Pruebas y depuración
- [ ] 9.1 Thread dumps — `jstack`, `jcmd Thread.print`
- [ ] 9.1 Detección de deadlocks
- [ ] 9.1 jcstress — pruebas del modelo de memoria
- [ ] 9.2 Pruebas de estrés y `CountDownLatch` para coordinar
- [ ] 9.2 JFR para contención de locks; ver [[Java 09 - JVM por dentro]]
- [ ] 9.2 Awaitility para pruebas asíncronas

### 08_10 Rendimiento
- [ ] 10.1 False sharing y `@Contended`
- [ ] 10.1 Contención de locks y amplitud de secciones críticas
- [ ] 10.1 Ley de Amdahl
- [ ] 10.2 Costo de cambios de contexto

## Preguntas de dominio
1. ¿Qué garantiza `volatile` y qué no?
2. ¿Qué es happens-before? Dar tres reglas.
3. ¿Por qué `wait` se llama en un bucle?
4. ¿Qué diferencia hay entre `synchronized` y `ReentrantLock`?
5. ¿Cómo se dimensiona un pool para tareas de I/O?
6. ¿Qué es el pinning de virtual threads y cómo se resolvió?
7. ¿Cuándo no conviene un virtual thread?
8. ¿Qué diferencia hay entre `LongAdder` y `AtomicLong`?
9. ¿Qué hace `ConcurrentHashMap.compute` que `get`+`put` no?
10. ¿Cómo se diagnostica un deadlock en producción?
11. ¿Qué diferencia hay entre Scoped Values y `ThreadLocal`?
12. ¿En qué estado está Structured Concurrency?
13. ¿Qué problemas tiene `parallelStream` con el common pool?

## Prácticas
1. Implementar productor-consumidor con `wait/notify` y con `BlockingQueue`.
2. Provocar y resolver un deadlock; capturar el thread dump.
3. Construir un rate limiter con `Semaphore`.
4. Encadenar llamadas asíncronas con `CompletableFuture` y manejo de errores y timeouts.
5. Comparar un servidor con pool de threads y otro con virtual threads bajo carga.
6. Escribir un test jcstress para publicación insegura.
7. Implementar una caché concurrente con `ConcurrentHashMap.computeIfAbsent`.
8. Usar `StructuredTaskScope` con `--enable-preview` para llamadas en paralelo.

## Errores comunes
- Pensar que `volatile` hace atómico `i++`.
- Sincronizar sobre objetos mutables o sobre `String` literal.
- `Executors.newFixedThreadPool` sin cerrar (`shutdown`).
- Tragar `InterruptedException`.
- `ThreadLocal` sin `remove()` en pools.
- Bloquear dentro de `CompletableFuture` del common pool.
- Usar pools de virtual threads o `ThreadLocal` pesados con ellos.
- Orden inconsistente de locks.
- Usar `Collections.synchronizedMap` y luego iterar sin lock externo.

## Notas relacionadas
[[Java 8 - Notas|Java 8]] · [[Streams]] · [[Java LTS 21]]

## Fuentes
- https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/concurrent/package-summary.html
- https://openjdk.org/jeps/444
- https://openjdk.org/jeps/491
- https://openjdk.org/jeps/506
- https://openjdk.org/jeps/533
- Java Concurrency in Practice, Brian Goetz et al.


---

# Java 09 - JVM por dentro

> Resultado: explicar cómo la JVM carga, ejecuta y gestiona memoria, elegir y ajustar el recolector de basura, y diagnosticar problemas de rendimiento y memoria con herramientas reales.

**Requisitos:** [[Java 08 - Concurrencia]] · **Siguiente:** [[Java 10 - Plataforma avanzada]]

## Temas

### 09_1 Arquitectura y bytecode
- [ ] 1.1 Arquitectura de la JVM — cargador de clases, áreas de datos, motor de ejecución
- [ ] 1.1 Formato de archivo `.class` — constant pool, campos, métodos, atributos, versión mayor
- [ ] 1.1 Bytecode — pila de operandos, instrucciones, `javap -c -v`
- [ ] 1.2 `invokedynamic`, `invokevirtual`, `invokeinterface`, `invokespecial`, `invokestatic`
- [ ] 1.2 Verificación de bytecode
- [ ] 1.2 Constantes dinámicas de class-file — Java 11 (JEP 309)
- [ ] 1.3 API de constantes de la JVM — Java 12 (JEP 334)
- [ ] 1.3 Clases ocultas (hidden classes) — Java 15 (JEP 371)
- [ ] 1.3 Control de acceso basado en nidos (nestmates) — Java 11 (JEP 181)
- [ ] 1.4 Especificación JVMS — leer capítulos 2, 4 y 5

### 09_2 Carga de clases
- [ ] 2.1 Jerarquía de cargadores — bootstrap, platform, application
- [ ] 2.1 Delegación al padre y rupturas del modelo (servlet containers, OSGi)
- [ ] 2.1 Cargadores personalizados
- [ ] 2.2 Fases — carga, enlace (verificación, preparación, resolución), inicialización
- [ ] 2.2 `<clinit>` e inicialización de clases; deadlocks de inicialización
- [ ] 2.2 `ClassNotFoundException` vs `NoClassDefFoundError`
- [ ] 2.3 Fugas de classloader

### 09_3 Áreas de memoria
- [ ] 3.1 Heap — generaciones, regiones
- [ ] 3.1 Stacks de hilos y frames
- [ ] 3.1 Metaspace — reemplaza PermGen en Java 8 (JEP 122); Elastic Metaspace en Java 16 (JEP 387)
- [ ] 3.2 Code cache
- [ ] 3.2 Memoria directa y off-heap; `-XX:MaxDirectMemorySize`
- [ ] 3.2 Native Memory Tracking (`-XX:NativeMemoryTracking`)

### 09_4 Diseño de objetos
- [ ] 4.1 Cabecera de objeto — mark word y klass pointer
- [ ] 4.1 Compact Object Headers — Exp 24 (JEP 450); producto en 25 (JEP 519, opt-in); por defecto en Java 27 (JEP 534)
- [ ] 4.1 Compressed oops y punteros comprimidos de clase; punteros de clase sin comprimir eliminados en 27
- [ ] 4.2 Alineación y padding, herramienta JOL (Java Object Layout)
- [ ] 4.2 Escape analysis y asignación en pila (scalar replacement)

### 09_5 Referencias
- [ ] 5.1 Fuertes, blandas (`SoftReference`), débiles (`WeakReference`), fantasma (`PhantomReference`)
- [ ] 5.1 `ReferenceQueue`
- [ ] 5.1 `Cleaner` — alternativa a `finalize`; finalización deprecada para eliminación (JEP 421)
- [ ] 5.2 `WeakHashMap` y cachés con referencias

### 09_6 Recolección de basura
- [ ] 6.1 Teoría — alcanzabilidad, marcado, barrido, compactación, generaciones, write barriers, stop-the-world
- [ ] 6.1 Serial GC
- [ ] 6.1 Parallel GC (throughput)
- [ ] 6.2 CMS — historia; eliminado en Java 14 (JEP 363)
- [ ] 6.3 G1 — regiones, mixed collections, pausas objetivo; por defecto desde Java 9 y en todos los entornos desde 27 (JEP 523)
- [ ] 6.4 G1 mejoras — GC completo paralelo (10, JEP 307), mixed abortables (12, JEP 344), devolución de memoria (12, JEP 346), NUMA (14, JEP 345), region pinning (22, JEP 423), late barrier expansion (24, JEP 475), menos sincronización (26, JEP 522)
- [ ] 6.5 ZGC — Exp 11 (JEP 333), producción en 15 (JEP 377), generacional Final en 21 (JEP 439), generacional por defecto 23 (JEP 474), no generacional eliminado 24 (JEP 490)
- [ ] 6.6 ZGC mejoras previstas — arranque más rápido y heap adaptativo (JEP 545, 546, objetivo 28, en desarrollo)
- [ ] 6.7 Shenandoah — Exp 12 (JEP 189), producción 15 (JEP 379), generacional Final 25 (JEP 521), modo generacional por defecto previsto 28 (JEP 535, en desarrollo)
- [ ] 6.8 Epsilon — Exp 11 (JEP 318), para pruebas
- [ ] 6.8 GC por defecto por versión — 8: Parallel; 9 a 26: G1 con reglas por tamaño de máquina; 27: G1 siempre
- [ ] 6.8 Interfaz de GC — Java 10 (JEP 304)
- [ ] 6.9 Logs de GC unificados — `-Xlog:gc*`; análisis con GCViewer o GCeasy
- [ ] 6.9 Ajuste — `-Xms`, `-Xmx`, `-XX:MaxGCPauseMillis`, `-XX:MaxRAMPercentage`
- [ ] 6.9 `InitialRAMPercentage` sin valor por defecto en 26; `-XX:G1IHOP` en 27

### 09_7 Compilación JIT
- [ ] 7.1 Intérprete, C1 y C2; compilación escalonada (tiered)
- [ ] 7.1 Inlining, análisis de escape, eliminación de código muerto, loop unrolling
- [ ] 7.1 Desoptimización y "uncommon traps"
- [ ] 7.2 OSR (on-stack replacement)
- [ ] 7.3 Graal como JIT — JEP 317 experimental en 10; compilador AOT/JIT experimental eliminado del JDK en 17 (JEP 410); GraalVM sigue aparte
- [ ] 7.4 Flags de diagnóstico — `-XX:+PrintCompilation`, `-XX:+UnlockDiagnosticVMOptions`
- [ ] 7.4 Warm-up y su impacto en benchmarks

### 09_8 Arranque y huella
- [ ] 8.1 CDS — Default CDS archives (12, JEP 341), Dynamic CDS (13, JEP 350), AppCDS (10, JEP 310)
- [ ] 8.2 Proyecto Leyden — AOT class loading & linking Final 24 (JEP 483); ergonomía de línea de comandos Final 25 (JEP 514); método profiling AOT Final 25 (JEP 515); caché de objetos con cualquier GC Final 26 (JEP 516); compilación de código AOT objetivo 28 (JEP 544, en desarrollo)
- [ ] 8.3 CRaC — checkpoint/restore (visión general)
- [ ] 8.4 GraalVM native image — compilación AOT, limitaciones (reflexión, recursos), ver [[Java 13 - Spring y ecosistema backend]]
- [ ] 8.5 `jlink` para reducir tamaño

### 09_9 Diagnóstico y perfilado
- [ ] 9.1 JFR — open-sourced en 11 (JEP 328); streaming en 14 (JEP 349); muestreo cooperativo en 25 (JEP 518); CPU-time profiling Exp en 25 (JEP 509); method timing & tracing en 25 (JEP 520); redacción en proceso en 27 (JEP 536)
- [ ] 9.2 JMC (Mission Control)
- [ ] 9.2 `jcmd` — `GC.heap_dump`, `Thread.print`, `VM.flags`, `JFR.start`
- [ ] 9.2 `jstack`, `jmap`, `jstat`, `jinfo`
- [ ] 9.3 Heap dumps y análisis con Eclipse MAT
- [ ] 9.3 async-profiler y flame graphs
- [ ] 9.3 Perfilado de heap de bajo costo — Java 11 (JEP 331)
- [ ] 9.4 JMH — benchmarking correcto (JEP 230, Java 12 suite de microbenchmarks en el JDK)
- [ ] 9.4 Fugas de memoria — patrones típicos (listeners, ThreadLocal, cachés sin límite, classloaders)
- [ ] 9.4 `OutOfMemoryError` — tipos (heap, metaspace, direct, "unable to create native thread") y análisis
- [ ] 9.5 Comportamiento en contenedores — soporte de cgroups, `MaxRAMPercentage`, CPU limitada

### 09_10 Flags esenciales
- [ ] 10.1 `-Xms`, `-Xmx`, `-Xss`, `-XX:+UseG1GC`, `-XX:+UseZGC`, `-XX:+UseSerialGC`
- [ ] 10.1 `-XX:+HeapDumpOnOutOfMemoryError`, `-XX:HeapDumpPath`
- [ ] 10.1 `-XX:+UseStringDeduplication`, `-XX:+AlwaysPreTouch`
- [ ] 10.2 `-XX:+PrintFlagsFinal`, `-XX:+UseCompactObjectHeaders` (opt-in en 25)
- [ ] 10.2 `-Xlog` — selección de etiquetas y destinos

## Preguntas de dominio
1. ¿Qué pasos ocurren desde `java Main` hasta que corre `main`?
2. ¿Qué diferencia hay entre `ClassNotFoundException` y `NoClassDefFoundError`?
3. ¿Qué contiene un objeto en memoria y cuánto ocupa un `new Object()`?
4. ¿Cuándo elegir G1, ZGC, Shenandoah o Parallel?
5. ¿Qué es un write barrier y por qué importa?
6. ¿Qué hace el JIT tiered y qué es la desoptimización?
7. ¿Qué es el escape analysis y qué consecuencias tiene?
8. ¿Cómo se analiza un heap dump para encontrar una fuga?
9. ¿Qué diferencia hay entre referencias blandas y débiles?
10. ¿Cómo mejora Leyden el arranque?
11. ¿Cómo se configura el heap en un contenedor?
12. ¿Qué cambió con Compact Object Headers y desde cuándo es el valor por defecto?
13. ¿Por qué un microbenchmark ingenuo miente?

## Prácticas
1. Desensamblar con `javap` una lambda y una concatenación de cadenas; identificar `invokedynamic`.
2. Escribir un classloader propio que cargue clases desde un directorio.
3. Provocar un `OutOfMemoryError` y analizar el heap dump con MAT.
4. Comparar G1, ZGC y Parallel con la misma carga y logs `-Xlog:gc*`.
5. Grabar con JFR una aplicación y localizar el hot method.
6. Generar un flame graph con async-profiler.
7. Escribir un benchmark JMH correcto de dos implementaciones.
8. Crear un AOT cache y medir la mejora de arranque en JDK 25.

## Errores comunes
- Ajustar GC sin medir (copiar flags de internet).
- Fijar `-Xmx` igual al límite del contenedor sin margen de memoria no-heap.
- Microbenchmarks sin warm-up ni JMH.
- Confundir uso de heap con memoria residente del proceso.
- `System.gc()` en producción.
- Fugas por `ThreadLocal`, listeners o cachés sin límite.
- Pensar que más heap siempre es mejor (pausas, huella).
- Mantener flags obsoletos entre versiones.

## Notas relacionadas
[[Java 8 - Notas|Java 8]] · [[Java 25 - Ventajas principales]]

## Fuentes
- https://docs.oracle.com/javase/specs/jvms/se25/html/index.html
- https://docs.oracle.com/en/java/javase/25/gctuning/
- https://openjdk.org/jeps/439
- https://openjdk.org/jeps/519
- https://openjdk.org/jeps/483
- https://github.com/openjdk/jmh


---

# Java 10 - Plataforma avanzada

> Resultado: usar módulos, reflexión, method handles, FFM, bytecode y agentes con conocimiento de las restricciones de integridad de la plataforma moderna.

**Requisitos:** [[Java 09 - JVM por dentro]] · **Siguiente:** [[Java 11 - Build, testing y calidad]]

## Temas

### 10_1 Módulos (JPMS)
- [ ] 1.1 Sistema de módulos — Java 9 (JSR 376, Project Jigsaw)
- [ ] 1.1 `module-info.java` — `requires`, `requires transitive`, `requires static`
- [ ] 1.1 `exports`, `exports ... to`, `opens`, `opens ... to`
- [ ] 1.2 Servicios — `uses`, `provides ... with`
- [ ] 1.2 Módulos automáticos y sin nombre
- [ ] 1.2 Migración de classpath a módulos — ir de abajo hacia arriba
- [ ] 1.3 `jdeps --generate-module-info`
- [ ] 1.3 Capas y grafos de módulos; `ModuleLayer`
- [ ] 1.3 Módulos y frameworks — reflexión con `opens`

### 10_2 Reflexión
- [ ] 2.1 `Class`, `Method`, `Field`, `Constructor`, `Modifier`
- [ ] 2.1 `setAccessible` y sus restricciones por módulos
- [ ] 2.1 Reflexión sobre records y sealed (`getRecordComponents`, `getPermittedSubclasses`)
- [ ] 2.2 Reflexión reimplementada con method handles — Java 18 (JEP 416)
- [ ] 2.2 Costos de rendimiento y alternativas

### 10_3 Proxies, method handles e invokedynamic
- [ ] 3.1 Proxies dinámicos — `java.lang.reflect.Proxy`, `InvocationHandler`
- [ ] 3.1 `MethodHandle`, `MethodHandles.Lookup`, `MethodType`
- [ ] 3.1 `VarHandle` — Java 9 (JEP 193)
- [ ] 3.2 `invokedynamic` y bootstrap methods — lambdas y concatenación de cadenas
- [ ] 3.2 `LambdaMetafactory`

### 10_4 Anotaciones
- [ ] 4.1 Retención (`SOURCE`, `CLASS`, `RUNTIME`), `@Target`, `@Inherited`, `@Repeatable`
- [ ] 4.1 Lectura por reflexión
- [ ] 4.1 Procesamiento de anotaciones — `javax.annotation.processing`, `AbstractProcessor`
- [ ] 4.2 Generación de código en compilación (Lombok, MapStruct, Dagger)
- [ ] 4.2 `@Retention` y compatibilidad de anotaciones de tipo (Java 8)

### 10_5 Manipulación de bytecode
- [ ] 5.1 ASM
- [ ] 5.1 ByteBuddy
- [ ] 5.1 Javassist y CGLIB (histórico)
- [ ] 5.2 Class-File API — P1 22 (JEP 457), P2 23 (JEP 466), Final en Java 24 (JEP 484)
- [ ] 5.2 Cuándo generar bytecode y cuándo evitarlo

### 10_6 Instrumentación y agentes
- [ ] 6.1 `java.lang.instrument`, `-javaagent`, `Premain-Class`, `Agent-Class`
- [ ] 6.1 Carga dinámica de agentes — avisos en Java 21 (JEP 451); caminos de restricción futuros
- [ ] 6.1 Uso: APM, perfiladores, cobertura (JaCoCo), mocks

### 10_7 Interoperabilidad nativa
- [ ] 7.1 `ServiceLoader` — SPI clásico y con módulos
- [ ] 7.1 JNI — escribir una función nativa, `javac -h` (reemplaza `javah` eliminado en 10)
- [ ] 7.1 Restricciones a JNI — preparación en Java 24 (JEP 472), `--enable-native-access`
- [ ] 7.2 FFM API (Foreign Function & Memory) — I 17/18 (JEP 412, 419), P 19/20/21 (JEP 424, 434, 442), Final en Java 22 (JEP 454)
- [ ] 7.3 `Arena`, `MemorySegment`, `Linker`, `jextract` (herramienta)
- [ ] 7.3 Antecesores: Foreign-Memory Access API (I 14, 15, 16) y Foreign Linker API (I 16)
- [ ] 7.3 Vector API — incubator desde 16 (JEP 338) hasta I12 en 27 (JEP 537); a la espera de Valhalla
- [ ] 7.4 `sun.misc.Unsafe` — métodos de memoria deprecados para eliminación en 23 (JEP 471); advertencias en 24 (JEP 498)
- [ ] 7.5 Alternativas a `Unsafe` — `VarHandle`, FFM

### 10_8 Integridad y seguridad de la plataforma
- [ ] 8.1 Encapsulación fuerte de internos — Java 16 (JEP 396), `--illegal-access` eliminado en 17 (JEP 403)
- [ ] 8.1 "Final means final" — advertencias por mutación reflectiva de campos finales en Java 26 (JEP 500)
- [ ] 8.1 Integridad por defecto — dirección de la plataforma
- [ ] 8.2 Security Manager — deprecado en 17 (JEP 411); deshabilitado permanentemente en 24 (JEP 486)
- [ ] 8.2 Filtros de serialización — Java 17 (JEP 415)
- [ ] 8.2 Guías de codificación segura (Secure Coding Guidelines for Java SE)
- [ ] 8.3 Firmas de JAR y `jarsigner`
- [ ] 8.3 Criptografía — ver [[Java 04 - APIs esenciales]]

### 10_9 Empaquetado y runtime
- [ ] 9.1 `jlink` — runtimes a medida; enlazado sin JMODs en Java 24 (JEP 493)
- [ ] 9.1 `jpackage` — Final en Java 16 (JEP 392)
- [ ] 9.1 Multi-release JARs
- [ ] 9.2 Imágenes de contenedores minimalistas con `jlink`; ver [[Java 15 - Produccion]]

### 10_10 Otros
- [ ] 10.1 Scripting API (`javax.script`) — Nashorn eliminado en 15 (JEP 372); alternativas (GraalJS)
- [ ] 10.1 Internacionalización avanzada — `ResourceBundle` modular, CLDR
- [ ] 10.2 Interoperabilidad con Kotlin, Scala y Groovy — una línea por lenguaje: Kotlin (nulabilidad y data classes), Scala (colecciones propias), Groovy (dinámico); ver [[Java 13 - Spring y ecosistema backend]]
- [ ] 10.3 Proyecto Babylon (code reflection, HAT) — sin release; JEP en borrador (8361105)
- [ ] 10.3 Hidden classes (JEP 371) y su uso por lambdas

## Preguntas de dominio
1. ¿Qué diferencia hay entre `exports` y `opens`?
2. ¿Qué es un módulo automático y cuándo se usa?
3. ¿Por qué `setAccessible(true)` falla en módulos del JDK desde 17?
4. ¿Qué diferencia hay entre `Proxy` JDK y CGLIB/ByteBuddy?
5. ¿Cómo funciona `invokedynamic` en una lambda?
6. ¿Qué reemplaza FFM y cuándo se hizo final?
7. ¿Por qué se depreca `Unsafe`?
8. ¿Qué significa "final means final"?
9. ¿Qué es un agente y por qué se restringe la carga dinámica?
10. ¿Qué es un multi-release JAR?
11. ¿Cómo se registra y descubre un servicio con `ServiceLoader`?
12. ¿Qué ocurrió con el Security Manager?

## Prácticas
1. Modularizar una aplicación pequeña con `module-info` y servicios.
2. Escribir un inyector de dependencias mínimo con reflexión y anotaciones.
3. Implementar un proxy dinámico para logging.
4. Escribir un procesador de anotaciones que genere un builder.
5. Llamar a una función de C (`strlen`) con FFM.
6. Generar una clase con la Class-File API.
7. Crear un agente que mida el tiempo de métodos.
8. Construir un runtime con `jlink` e instalador con `jpackage`.

## Errores comunes
- Abusar de `--add-opens` como solución definitiva.
- Reflexión en rutas calientes sin cachear `Method`.
- Cargar agentes dinámicamente en producción sin evaluarlo.
- Mezclar módulos y classpath sin entender el módulo sin nombre.
- Usar `Unsafe` en código nuevo.
- Asumir que reflexión sobre `final` funcionará en versiones futuras.
- Procesadores de anotaciones con efectos laterales no deterministas.

## Notas relacionadas
[[Guia Lombok - Anotaciones y Buenas Practicas]] · [[Java 8 - Notas|Java 8]]

## Fuentes
- https://openjdk.org/projects/jigsaw/
- https://openjdk.org/jeps/454
- https://openjdk.org/jeps/484
- https://openjdk.org/jeps/403
- https://openjdk.org/jeps/500
- https://openjdk.org/jeps/471


---

# Java 11 - Build, testing y calidad

> Resultado: construir proyectos reproducibles con Maven y Gradle, gestionar dependencias, y sostener la calidad con pruebas, análisis estático y CI.

**Requisitos:** [[Java 10 - Plataforma avanzada]] · **Siguiente:** [[Java 12 - Persistencia y bases de datos]]

Estado verificado al 2026-11-11: Maven 3.9.16 (Maven 4.0.0-rc-7, no GA), Gradle 9.9.1, JUnit 6.1.3, Mockito 5.24.0, AssertJ 3.27.7 (4.0.0-M1), Testcontainers 2.0.5.

## Temas

### 11_1 Maven
- [ ] 1.1 Ciclo de vida — `validate`, `compile`, `test`, `package`, `verify`, `install`, `deploy`; `clean` y `site`
- [ ] 1.1 POM — coordenadas, herencia, `dependencyManagement`, propiedades
- [ ] 1.1 Alcances de dependencias — `compile`, `provided`, `runtime`, `test`, `import`
- [ ] 1.2 Mediación de dependencias — "nearest wins", exclusiones, `dependency:tree`
- [ ] 1.2 BOMs — `import` scope, Spring Boot BOM
- [ ] 1.2 Plugins esenciales — compiler, surefire, failsafe, jar, shade, enforcer, versions, release, dependency
- [ ] 1.3 Perfiles
- [ ] 1.3 Multi-módulo y reactor
- [ ] 1.3 Maven Wrapper (`mvnw`)
- [ ] 1.4 Toolchains
- [ ] 1.4 Maven 4 — 4.0.0-rc-7, no GA a la fecha
- [ ] 1.4 Repositorios — Central, locales, Nexus/Artifactory

### 11_2 Gradle
- [ ] 2.1 Kotlin DSL (`build.gradle.kts`) vs Groovy
- [ ] 2.1 Tareas — grafo, `dependsOn`, tareas personalizadas, `@Input`/`@Output`
- [ ] 2.1 Configuraciones — `implementation`, `api`, `compileOnly`, `runtimeOnly`, `testImplementation`
- [ ] 2.2 Plugin `java-library` y `application`
- [ ] 2.2 Version catalogs (`libs.versions.toml`)
- [ ] 2.2 Build cache y daemon, configuración bajo demanda, configuration cache
- [ ] 2.3 Toolchains de Java
- [ ] 2.3 Multiproyecto y convention plugins
- [ ] 2.3 Gradle Wrapper
- [ ] 2.4 Gradle vs Maven — criterios de elección

### 11_3 Dependencias y cadena de suministro
- [ ] 3.1 Versionado semántico y rangos de versiones
- [ ] 3.1 Dependencias transitivas y conflictos
- [ ] 3.1 SBOM — CycloneDX o SPDX
- [ ] 3.2 Escaneo de vulnerabilidades — OWASP Dependency-Check, Dependabot, Renovate, Snyk
- [ ] 3.2 Verificación de firmas y checksums
- [ ] 3.2 Repositorios privados y proxy

### 11_4 Pruebas con JUnit
- [ ] 4.1 JUnit 5 — Jupiter, Platform, Vintage
- [ ] 4.2 JUnit 6 — 6.0.0 GA 2025-09-30, base Java 17; 6.1 con `org.junit.start` para archivos compactos y nuevo ejecutor paralelo; soporte JUnit 4 eliminado en Spring Boot 4
- [ ] 4.3 Ciclo de vida — `@BeforeEach`, `@AfterEach`, `@BeforeAll`, `@AfterAll`
- [ ] 4.3 Pruebas parametrizadas — `@ParameterizedTest`, `@ValueSource`, `@MethodSource`, `@CsvSource`
- [ ] 4.3 `@Nested`, `@DisplayName`, `@Tag`, `@Disabled`, `@Timeout`
- [ ] 4.4 Extensiones — `@ExtendWith`, `ParameterResolver`
- [ ] 4.4 Ejecución paralela
- [ ] 4.4 Aserciones: `assertThrows`, `assertAll`, `assertTimeout`
- [ ] 4.5 AssertJ — aserciones fluidas, `assertThat`, extractores
- [ ] 4.5 Hamcrest (visión general)

### 11_5 Dobles de prueba y pruebas de integración
- [ ] 5.1 Dummy, stub, fake, mock, spy
- [ ] 5.1 Mockito — `@Mock`, `@InjectMocks`, `when/thenReturn`, `verify`, `ArgumentCaptor`, mocks estáticos
- [ ] 5.1 Diseñar para testabilidad — inyección de dependencias, `Clock` inyectado
- [ ] 5.2 Testcontainers — contenedores de base de datos, Kafka; Testcontainers 2.x
- [ ] 5.2 Pruebas de integración vs unitarias vs E2E
- [ ] 5.2 Pruebas de contrato — Pact, Spring Cloud Contract
- [ ] 5.3 WireMock y MockWebServer
- [ ] 5.3 Pruebas de API — REST Assured
- [ ] 5.3 Pruebas de UI — Selenium/Playwright (visión general)

### 11_6 Metodologías y técnicas
- [ ] 6.1 TDD — rojo, verde, refactor
- [ ] 6.1 BDD — Cucumber, Given/When/Then
- [ ] 6.1 Pruebas basadas en propiedades — jqwik
- [ ] 6.2 Pruebas de mutación — PIT
- [ ] 6.2 Pruebas de arquitectura — ArchUnit
- [ ] 6.2 Pirámide y trofeo de pruebas
- [ ] 6.3 Cobertura — JaCoCo; cobertura de líneas vs ramas; límites del indicador

### 11_7 Análisis estático y formato
- [ ] 7.1 Checkstyle, PMD, SpotBugs
- [ ] 7.1 Error Prone
- [ ] 7.1 SonarQube / SonarCloud
- [ ] 7.2 Nulabilidad — NullAway y JSpecify (`@NullMarked`; Spring Framework 7 lo adopta)
- [ ] 7.2 Formato — Spotless, google-java-format
- [ ] 7.2 EditorConfig

### 11_8 Calidad y colaboración
- [ ] 8.1 Clean code — nombres, funciones pequeñas, comentarios útiles
- [ ] 8.2 Catálogo de refactorización — extract method, introduce parameter object, replace conditional with polymorphism
- [ ] 8.3 Code smells — long method, feature envy, shotgun surgery
- [ ] 8.3 Revisión de código — qué mirar
- [ ] 8.3 Flujo con Git — ramas, rebase vs merge, commits convencionales, trunk-based
- [ ] 8.4 CI básica — GitHub Actions: build, test, cache, matriz de JDKs
- [ ] 8.4 Reproducibilidad — builds reproducibles y versiones fijadas

## Preguntas de dominio
1. ¿Qué fases tiene el ciclo de vida de Maven y qué plugin ejecuta cada una?
2. ¿Cómo resuelve Maven conflictos de versiones transitivas?
3. ¿Qué diferencia hay entre `api` e `implementation` en Gradle?
4. ¿Qué es un BOM y cómo se importa?
5. ¿Qué diferencia hay entre un mock y un stub?
6. ¿Cuándo una prueba de integración con Testcontainers es mejor que un mock?
7. ¿Qué mide la cobertura y qué no?
8. ¿Qué es una prueba de mutación?
9. ¿Qué cambió entre JUnit 5 y JUnit 6?
10. ¿Cómo se prueban funciones dependientes del tiempo?
11. ¿Qué es un SBOM?
12. ¿Cómo evitar pruebas frágiles o flaky?

## Prácticas
1. Crear un proyecto multi-módulo Maven con BOM propio.
2. Migrar el mismo proyecto a Gradle con Kotlin DSL y version catalog.
3. Aplicar TDD a una kata (Bowling, FizzBuzz extendido).
4. Escribir pruebas parametrizadas y una extensión JUnit propia.
5. Probar un repositorio JPA con Testcontainers y PostgreSQL.
6. Configurar Spotless, Checkstyle y SpotBugs en el build.
7. Añadir JaCoCo y PIT y analizar mutantes sobrevivientes.
8. Crear un pipeline CI con matriz de JDK 17, 21 y 25.

## Errores comunes
- Versiones de dependencias sin fijar o rangos abiertos.
- Dependencias no usadas o conflictivas por no revisar `dependency:tree`.
- Mockear todo, incluso tipos propios simples.
- Pruebas que dependen del orden, de la hora o de la red.
- Perseguir 100% de cobertura sin aserciones significativas.
- Pruebas de integración lentas ejecutadas en cada ciclo.
- Ignorar advertencias del análisis estático.
- Compilar en CI con un JDK distinto al de producción.

## Notas relacionadas
[[Guia Spring Boot - Anotaciones y Ventajas]] · [[Guia Lombok - Anotaciones y Buenas Practicas]]

## Fuentes
- https://maven.apache.org/guides/
- https://docs.gradle.org/current/userguide/userguide.html
- https://docs.junit.org/
- https://assertj.github.io/doc/
- https://site.mockito.org/
- https://java.testcontainers.org/
- https://docs.jacoco.org/


---

# Java 12 - Persistencia y bases de datos

> Resultado: diseñar esquemas relacionales, escribir SQL avanzado, razonar sobre transacciones y usar JDBC, JPA/Hibernate y Spring Data sin caer en N+1 ni en errores transaccionales.

**Requisitos:** [[Java 11 - Build, testing y calidad]] · **Siguiente:** [[Java 13 - Spring y ecosistema backend]]

Estado verificado al 2026-11-11: Hibernate ORM 7.4.15.Final (8.0.0.Beta4 es pre-release), jOOQ 3.21.9, Flyway 13.12.1 (Boot 4.1 gestiona 12.4), Liquibase 5.0.4.

## Temas

### 12_1 Teoría relacional y SQL
- [ ] 1.1 Modelo relacional — tablas, claves primarias, foráneas, restricciones
- [ ] 1.1 Normalización — 1FN, 2FN, 3FN, BCNF; cuándo desnormalizar
- [ ] 1.1 DDL — `CREATE`, `ALTER`, `DROP`, tipos de datos, restricciones `CHECK`, `UNIQUE`
- [ ] 1.2 DML — `INSERT`, `UPDATE`, `DELETE`, `MERGE`/upsert
- [ ] 1.2 Consultas — `SELECT`, `WHERE`, `GROUP BY`, `HAVING`, `ORDER BY`, paginación
- [ ] 1.2 Joins — inner, left, right, full, cross, self
- [ ] 1.3 Subconsultas, correlacionadas y `EXISTS`
- [ ] 1.3 CTEs y CTEs recursivas
- [ ] 1.3 Funciones de ventana — `ROW_NUMBER`, `RANK`, `LAG`, `LEAD`, `SUM() OVER`
- [ ] 1.4 Operaciones de conjuntos — `UNION`, `INTERSECT`, `EXCEPT`
- [ ] 1.4 Índices — B-tree, hash, compuestos, cobertura, parciales, selectividad
- [ ] 1.4 Planes de ejecución — `EXPLAIN ANALYZE`, scans secuenciales vs por índice
- [ ] 1.5 Vistas y vistas materializadas
- [ ] 1.5 Procedimientos almacenados y triggers (cuándo evitarlos)

### 12_2 Transacciones
- [ ] 2.1 ACID
- [ ] 2.1 Niveles de aislamiento — READ COMMITTED, REPEATABLE READ, SERIALIZABLE
- [ ] 2.1 Anomalías — dirty read, non-repeatable read, phantom read, write skew, lost update
- [ ] 2.2 MVCC
- [ ] 2.2 Bloqueo optimista (versión) y pesimista (`SELECT ... FOR UPDATE`)
- [ ] 2.2 Deadlocks en base de datos
- [ ] 2.3 Transacciones distribuidas — ver [[Java 14 - Arquitectura, APIs y sistemas distribuidos]]

### 12_3 PostgreSQL
- [ ] 3.1 Tipos específicos — `jsonb`, arrays, `uuid`, rangos, enums
- [ ] 3.1 Búsqueda de texto completo y extensiones (pg_trgm, PostGIS)
- [ ] 3.1 `VACUUM`, autovacuum y bloat
- [ ] 3.2 Particionado, replicación y réplicas de lectura
- [ ] 3.2 `pg_stat_statements` y diagnóstico de consultas lentas

### 12_4 JDBC
- [ ] 4.1 `Connection`, `Statement`, `PreparedStatement`, `CallableStatement`, `ResultSet`
- [ ] 4.1 Prevención de inyección SQL — parámetros enlazados
- [ ] 4.1 Transacciones manuales — `setAutoCommit`, `commit`, `rollback`, savepoints
- [ ] 4.2 Batching y generated keys
- [ ] 4.2 Pools — HikariCP: tamaño, timeouts, fugas de conexión
- [ ] 4.2 `DataSource` y drivers
- [ ] 4.3 JDBC 4.2 y mapeo de `java.time`
- [ ] 4.3 Streaming de resultados y `fetchSize`

### 12_5 JPA/Hibernate
- [ ] 5.1 Jakarta Persistence — entidades, `@Entity`, `@Id`, estrategias de generación
- [ ] 5.1 Ciclo de vida — transient, managed, detached, removed
- [ ] 5.1 Contexto de persistencia (persistence context), `EntityManager`
- [ ] 5.2 Mapeos — `@Column`, `@Embeddable`, `@Enumerated`, conversores
- [ ] 5.2 Asociaciones — `@OneToMany`, `@ManyToOne`, `@ManyToMany`, `@OneToOne`, lado propietario
- [ ] 5.2 Estrategias de carga — `LAZY` vs `EAGER`, proxies
- [ ] 5.3 Problema N+1 y soluciones — `JOIN FETCH`, entity graphs, `@BatchSize`
- [ ] 5.3 `LazyInitializationException`
- [ ] 5.3 JPQL, consultas nativas y Criteria API
- [ ] 5.4 Mapeo de herencia — `SINGLE_TABLE`, `JOINED`, `TABLE_PER_CLASS`, `@MappedSuperclass`
- [ ] 5.4 Dirty checking y `flush` — `FlushModeType`
- [ ] 5.4 Proyecciones y DTOs — interfaces, records, `SELECT new`
- [ ] 5.5 Cachés — primer nivel, segundo nivel, caché de consultas
- [ ] 5.5 Concurrencia — `@Version`, `LockModeType`
- [ ] 5.5 `equals`/`hashCode` en entidades
- [ ] 5.6 Hibernate 7 y Hibernate 8 (Beta, objetivo Jakarta Persistence 4.0)
- [ ] 5.6 Records y entidades — límites del mapeo

### 12_6 Spring Data
- [ ] 6.1 Spring Data JPA — repositorios, derived queries, `@Query`
- [ ] 6.1 Paginación y ordenamiento — `Pageable`, `Slice`
- [ ] 6.1 Specifications y Query by Example
- [ ] 6.2 Auditoría — `@CreatedDate`, `@LastModifiedBy`
- [ ] 6.2 Spring Data JDBC — agregados
- [ ] 6.2 Proyecciones de Spring Data
- [ ] 6.3 Spring Data para NoSQL — visión general

### 12_7 `@Transactional`
- [ ] 7.1 Propagación — `REQUIRED`, `REQUIRES_NEW`, `NESTED`, `SUPPORTS`, `MANDATORY`, `NEVER`
- [ ] 7.1 Reglas de rollback — excepciones unchecked por defecto
- [ ] 7.1 Proxies y autoinvocación — `@Transactional` ignorado en llamadas internas
- [ ] 7.2 Alcance de la transacción y sesiones abiertas en la vista
- [ ] 7.2 Solo lectura y aislamiento
- [ ] 7.2 Transacciones y eventos (`@TransactionalEventListener`)

### 12_8 Migraciones
- [ ] 8.1 Flyway — versionadas, repetibles, baseline
- [ ] 8.1 Liquibase — changelogs
- [ ] 8.1 Estrategia expand/contract para cambios sin downtime
- [ ] 8.2 Nunca `ddl-auto=update` en producción

### 12_9 Alternativas de acceso a datos
- [ ] 9.1 jOOQ — SQL tipado
- [ ] 9.1 MyBatis
- [ ] 9.1 JdbcTemplate / `JdbcClient`

### 12_10 NoSQL
- [ ] 10.1 MongoDB — documentos, índices, agregaciones
- [ ] 10.1 Redis — estructuras, TTL, uso como caché y locks
- [ ] 10.1 Elasticsearch — índices invertidos, mapeos
- [ ] 10.2 Cassandra — modelado por consulta, consistencia ajustable
- [ ] 10.2 Teorema CAP aplicado a la elección de base de datos

### 12_11 Caché, multi-tenencia y pruebas
- [ ] 11.1 Estrategias de caché — cache-aside, write-through, write-behind; invalidación
- [ ] 11.1 Spring Cache (`@Cacheable`) y Caffeine
- [ ] 11.1 Multi-tenencia — esquema por tenant, base por tenant, discriminador
- [ ] 11.2 Pruebas de base de datos — Testcontainers, `@DataJpaTest`, datos de prueba y limpieza

## Preguntas de dominio
1. ¿Qué problema es N+1 y cómo se detecta y corrige?
2. ¿Qué anomalías previene cada nivel de aislamiento?
3. ¿Cuándo usar bloqueo optimista o pesimista?
4. ¿Qué es el contexto de persistencia y qué pasa al hacer `flush`?
5. ¿Por qué `@Transactional` no funciona en una llamada interna?
6. ¿Qué diferencia hay entre `LAZY` y `EAGER` y cuál es mejor por defecto?
7. ¿Cómo se lee un plan de ejecución?
8. ¿Cuándo un índice no se usa?
9. ¿Cómo dimensionar un pool HikariCP?
10. ¿Qué es `LazyInitializationException`?
11. ¿Cómo se hace una migración sin downtime?
12. ¿Qué diferencia hay entre `@MappedSuperclass` y herencia de entidades?
13. ¿Cuándo preferir jOOQ o JDBC a JPA?

## Prácticas
1. Diseñar y normalizar un esquema de comercio electrónico; escribir 20 consultas con joins, CTEs y ventanas.
2. Reproducir anomalías de aislamiento en PostgreSQL con dos sesiones.
3. Implementar un DAO con JDBC puro y batching.
4. Provocar un N+1 en JPA, medir las consultas y corregirlo con entity graph.
5. Escribir un repositorio con Specifications y paginación.
6. Configurar Flyway con una migración expand/contract.
7. Añadir bloqueo optimista con `@Version` y probar el conflicto.
8. Comparar JPA, `JdbcClient` y jOOQ para la misma consulta.

## Errores comunes
- `EAGER` por defecto en asociaciones a muchos.
- Exponer entidades JPA directamente en la API.
- `@Transactional` en capas incorrectas o en métodos privados.
- No limitar resultados (paginación ausente).
- Concatenar SQL con entrada del usuario.
- Pools sobredimensionados.
- `equals`/`hashCode` basados en el id generado.
- Confiar en `ddl-auto` en lugar de migraciones.
- Transacciones largas que incluyen llamadas HTTP.

## Notas relacionadas
[[Guia CRUD - Conceptos, capas y buenas practicas]] · [[Guia Spring Boot - Anotaciones y Ventajas]] · [[Guia Lombok - Anotaciones y Buenas Practicas]]

## Fuentes
- https://jakarta.ee/specifications/persistence/
- https://hibernate.org/orm/documentation/
- https://in.relation.to/2026/05/26/orm-74/
- https://www.postgresql.org/docs/current/
- https://docs.spring.io/spring-data/jpa/reference/
- https://documentation.red-gate.com/flyway


---

# Java 13 - Spring y ecosistema backend

> Resultado: construir y mantener backends con Spring Boot (y conocer Jakarta EE y alternativas), comprendiendo la mecánica interna del contenedor, la seguridad y la migración entre versiones.

**Requisitos:** [[Java 12 - Persistencia y bases de datos]] · **Siguiente:** [[Java 14 - Arquitectura, APIs y sistemas distribuidos]]

## Estado verificado al 2026-11-11

| Proyecto | Versión estable | Pre-release | Nota |
|---|---|---|---|
| Spring Boot | 4.1.2 | 4.2.0-RC2 (GA ~2026-11-30, sin confirmar) | línea base Java 17+, Java 25 soportado, Jakarta EE 11, Servlet 6.1 |
| Spring Boot 4.0 | GA 2025-11-20 (4.0.9); soporte OSS termina dic 2026 | | |
| Spring Boot 3.5 | 3.5.16; soporte OSS terminó jun 2026 | | |
| Spring Framework | 7.0.10 | 7.1.0-RC2 (GA previsto nov 2026) | RestTemplate deprecado, eliminación prevista en Framework 8 |
| Spring Security | 7.1.2 | 7.2.0-RC1 | |
| Spring Data | tren 2026.0.2 | 2026.1.0-RC1 | |
| Spring Cloud | 2025.1.4 "Oakwood" | 2026.0.0-RC2 | |
| Spring AI | línea 2.0.x | 2.1.0-RC2 | Java 17 mínimo (21+ recomendado), Jackson 3 |
| Spring Modulith | 2.1.x | 2.2.0-RC1 | |
| Spring Batch | 6.0.6 | 6.1.0-RC1 | |

Pares Java/Spring: Spring Boot 2.x corre sobre Java 8 y 11; Boot 3.x requiere Java 17+ y `jakarta.*`; Boot 4.x mantiene Java 17+ como base.

## Temas

### 13_1 Spring Core
- [ ] 1.1 Contenedor IoC — `ApplicationContext`, `BeanFactory`
- [ ] 1.1 Inyección — constructor (preferida), setter, campo
- [ ] 1.1 Ciclo de vida de beans — `@PostConstruct`, `@PreDestroy`, `InitializingBean`
- [ ] 1.2 Ámbitos — singleton, prototype, request, session
- [ ] 1.3 Estilos de configuración — `@Configuration` + `@Bean`, estereotipos (`@Component`, `@Service`, `@Repository`), `@ComponentScan`
- [ ] 1.4 Perfiles y propiedades — `@Profile`, `@Value`, `@ConfigurationProperties`
- [ ] 1.4 AOP y proxies — JDK dinámico vs CGLIB, aspectos, `@Aspect`, autoinvocación
- [ ] 1.4 Eventos — `ApplicationEvent`, `@EventListener`
- [ ] 1.5 SpEL
- [ ] 1.5 Validación de nulos con JSpecify — `@NullMarked` (Framework 7)

### 13_2 Spring Boot
- [ ] 2.1 Auto-configuración — `@EnableAutoConfiguration`, condicionales, `AutoConfiguration.imports`
- [ ] 2.1 Starters
- [ ] 2.1 Actuator — endpoints, health, métricas
- [ ] 2.2 `@ConfigurationProperties` tipadas y validación
- [ ] 2.2 DevTools
- [ ] 2.2 Slices de pruebas — `@WebMvcTest`, `@DataJpaTest`, `@SpringBootTest`
- [ ] 2.3 Versiones y bases — Boot 3.x (Java 17+), Boot 4.0/4.1 (Jakarta EE 11, Java 17+)
- [ ] 2.3 Migración Boot 2 a 3 — `javax.*` a `jakarta.*`, Java 17, Hibernate 6
- [ ] 2.3 Migración Boot 3 a 4 — Jackson 3 (`tools.jackson`), JUnit 4 eliminado, Undertow eliminado, jars modularizados
- [ ] 2.4 Novedades de Boot 4.1 — soporte gRPC, filtro SSRF, propagación de contexto en `@Async`
- [ ] 2.4 Imágenes de contenedor y native — ver abajo

### 13_3 Spring MVC
- [ ] 3.1 Controladores — `@RestController`, `@RequestMapping`, `@PathVariable`, `@RequestParam`, `@RequestBody`
- [ ] 3.1 Validación — Jakarta Bean Validation, `@Valid`, grupos
- [ ] 3.1 Manejo de excepciones — `@ControllerAdvice`, `ProblemDetail` (RFC 9457)
- [ ] 3.2 Negociación de contenido
- [ ] 3.2 Versionado de APIs — nativo en Framework 7
- [ ] 3.3 Clientes HTTP — `RestClient`, interfaces HTTP (`@HttpExchange`), clientes HTTP de servicio de Framework 7; `RestTemplate` deprecado
- [ ] 3.4 `WebClient`
- [ ] 3.4 Interceptores y filtros

### 13_4 WebFlux y Reactor
- [ ] 4.1 Modelo reactivo — `Mono`, `Flux`, operadores, backpressure
- [ ] 4.1 Controladores reactivos y funcionales
- [ ] 4.1 Cuándo elegir WebFlux o MVC con virtual threads
- [ ] 4.2 Pruebas con `StepVerifier`

### 13_5 Spring Security
- [ ] 5.1 Cadena de filtros (`SecurityFilterChain`)
- [ ] 5.1 Autenticación — `AuthenticationManager`, `UserDetailsService`, `PasswordEncoder`
- [ ] 5.1 Autorización — roles, autoridades, expresiones
- [ ] 5.2 OAuth 2.0 / OIDC — resource server, client, authorization server
- [ ] 5.2 JWT — validación, claims, expiración
- [ ] 5.2 Seguridad a nivel de método — `@PreAuthorize`
- [ ] 5.3 CSRF y CORS
- [ ] 5.3 Sesiones vs tokens sin estado
- [ ] 5.3 Pruebas de seguridad

### 13_6 Datos y mensajería
- [ ] 6.1 Spring Data — ver [[Java 12 - Persistencia y bases de datos]]
- [ ] 6.1 Spring Kafka y Spring AMQP — ver [[Java 14 - Arquitectura, APIs y sistemas distribuidos]]
- [ ] 6.1 Spring Batch — jobs, steps, chunks, reinicio
- [ ] 6.2 Spring Integration — patrones EIP
- [ ] 6.2 Spring Modulith — módulos, eventos, verificación de límites
- [ ] 6.2 Spring AI — clientes de modelos, herramientas, RAG, MCP (visión general)

### 13_7 Spring Cloud
- [ ] 7.1 API Gateway
- [ ] 7.1 Configuración centralizada
- [ ] 7.1 Descubrimiento de servicios
- [ ] 7.2 Circuit breakers — Resilience4j (2.4.0)
- [ ] 7.2 Balanceo del lado del cliente
- [ ] 7.2 Trazabilidad distribuida

### 13_8 Observabilidad, virtual threads y native
- [ ] 8.1 Micrometer (1.17.2) — métricas y trazas
- [ ] 8.1 Starter de OpenTelemetry
- [ ] 8.1 Virtual threads en Spring — `spring.threads.virtual.enabled`
- [ ] 8.2 GraalVM native image con Spring — procesamiento AOT, pistas de reflexión
- [ ] 8.2 Contenedores — buildpacks, imágenes en capas; ver [[Java 15 - Produccion]]

### 13_9 Jakarta EE
- [ ] 9.1 Especificaciones clave — Servlet, CDI, JPA (Persistence), JAX-RS (REST), Bean Validation, JSON-B/JSON-P, WebSocket
- [ ] 9.2 Perfiles — Core, Web, Platform
- [ ] 9.3 Jakarta EE 11 (junio 2025, dato secundario); Jakarta EE 12 sin publicar a esta fecha (JDK mínimo 21 previsto; calendario conflictivo entre fuentes)
- [ ] 9.4 Del paquete `javax` a `jakarta` — Jakarta EE 9 como corte
- [ ] 9.4 Servidores — WildFly, Payara, Open Liberty, Tomcat/Jetty como contenedores de servlets

### 13_10 Alternativas
- [ ] 10.1 Quarkus — 3.40.1 estable, 4.0.0.CR1; arranque rápido, native-first
- [ ] 10.1 Micronaut — 5.2.x; compile-time DI
- [ ] 10.1 Helidon — 27.0.1 (versión alineada con JDK)
- [ ] 10.2 Criterios — equipo, ecosistema, arranque, native, experiencia

### 13_11 Bibliotecas habituales
- [ ] 11.1 Lombok (1.18.48) — ver [[Guia Lombok - Anotaciones y Buenas Practicas]]; riesgos de ocultar código
- [ ] 11.1 MapStruct (1.6.3) — mapeo en compilación
- [ ] 11.2 Jackson 2 (2.23.0) vs Jackson 3 (3.3.0, paquetes `tools.jackson`; anotaciones siguen en `com.fasterxml.jackson`)
- [ ] 11.3 Resilience4j
- [ ] 11.3 Validación, OpenAPI (springdoc), Apache Commons, Guava

## Preguntas de dominio
1. ¿Cómo funciona la auto-configuración de Spring Boot internamente?
2. ¿Qué diferencia hay entre proxy JDK y CGLIB y qué implica para `@Transactional`?
3. ¿Qué ocurre al arrancar un `@SpringBootApplication`?
4. ¿Qué cambió entre Boot 2, 3 y 4 en Java y en paquetes?
5. ¿Qué es `SecurityFilterChain` y en qué orden actúan los filtros?
6. ¿Cuándo preferir WebFlux frente a MVC con virtual threads?
7. ¿Cómo se valida un JWT en un resource server?
8. ¿Qué diferencia hay entre CSRF y CORS?
9. ¿Qué es `ProblemDetail` y por qué se usa?
10. ¿Qué limita a GraalVM native con Spring?
11. ¿Cuándo elegir Quarkus o Micronaut?
12. ¿Qué cambia con Jackson 3?
13. ¿Por qué inyección por constructor?

## Prácticas
1. Construir una API REST con Boot, validación, `ProblemDetail` y pruebas con slices.
2. Escribir una auto-configuración y un starter propios.
3. Proteger la API con un resource server OAuth2 y JWT (Keycloak).
4. Migrar un proyecto de Boot 2.7 a 3.x aplicando `javax` a `jakarta` con OpenRewrite.
5. Activar virtual threads y comparar throughput con un pool tradicional.
6. Exponer métricas y trazas con Actuator, Micrometer y OpenTelemetry.
7. Generar una imagen nativa y comparar arranque y memoria.
8. Reimplementar un endpoint en Quarkus y comparar.

## Errores comunes
- Inyección por campo y beans con dependencias circulares.
- `@Transactional` sobre métodos privados o autoinvocados.
- Exponer entidades en controladores.
- Deshabilitar CSRF/CORS sin entender el riesgo.
- Mezclar versiones de Spring sin usar el BOM.
- Abusar de Lombok en entidades JPA.
- Poner lógica de negocio en controladores.
- Dejar endpoints de Actuator expuestos sin protección.
- Seguir con Boot 3.5 tras su fin de soporte OSS.

## Notas relacionadas
[[Guia Spring Boot - Anotaciones y Ventajas]] · [[Guia Lombok - Anotaciones y Buenas Practicas]] · [[Guia Arquitectura de APIs - DTOs, capas y responsabilidades]] · [[Guia CRUD - Conceptos, capas y buenas practicas]]

## Fuentes
- https://docs.spring.io/spring-framework/reference/
- https://docs.spring.io/spring-boot/
- https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-4.0-Release-Notes
- https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-4.1-Release-Notes
- https://github.com/spring-projects/spring-framework/wiki/Spring-Framework-7.1-Release-Notes
- https://jakarta.ee/
- https://quarkus.io/ · https://micronaut.io/ · https://helidon.io/


---

# Java 14 - Arquitectura, APIs y sistemas distribuidos

> Resultado: diseñar sistemas con arquitectura explícita, APIs bien definidas y comunicación distribuida resiliente, justificando cada compromiso.

**Requisitos:** [[Java 13 - Spring y ecosistema backend]] · **Siguiente:** [[Java 15 - Produccion]]

## Temas

### 14_1 Principios y estilos de arquitectura
- [ ] 1.1 SOLID aplicado — [[Guia SOLID - Principios con ejemplos Java y Spring]]
- [ ] 1.1 GRASP — [[Guia GRASP - Principios de asignacion de responsabilidades]]
- [ ] 1.1 Arquitectura en capas — límites y fugas
- [ ] 1.2 Arquitectura hexagonal (puertos y adaptadores)
- [ ] 1.2 Clean Architecture — regla de dependencia
- [ ] 1.2 Screaming Architecture — estructura que comunica el dominio
- [ ] 1.3 Comparativa de estilos — [[Guia Arquitecturas de Software - Comparativa y Usos]]
- [ ] 1.3 Monolito modular — Spring Modulith, límites verificables
- [ ] 1.3 Monolito vs microservicios — criterios de decisión
- [ ] 1.4 ADRs (Architecture Decision Records)
- [ ] 1.4 Atributos de calidad y trade-offs (disponibilidad, latencia, consistencia, mantenibilidad)

### 14_2 Domain-Driven Design
- [ ] 2.1 Estratégico — dominio, subdominios, bounded contexts, lenguaje ubicuo, context maps
- [ ] 2.2 Táctico — entidades, objetos de valor (records), agregados, repositorios, servicios de dominio, eventos de dominio
- [ ] 2.3 Invariantes y fronteras de transacción por agregado
- [ ] 2.3 Anti-corruption layer
- [ ] 2.3 Event Storming

### 14_3 CQRS y Event Sourcing
- [ ] 3.1 CQRS — separación de modelos de lectura y escritura
- [ ] 3.1 Event Sourcing — eventos como fuente de verdad, snapshots, proyecciones
- [ ] 3.1 Consistencia eventual en lecturas
- [ ] 3.2 Cuándo no usarlos

### 14_4 Diseño de APIs REST
- [ ] 4.1 Recursos y URIs
- [ ] 4.1 Verbos y semántica — seguridad e idempotencia
- [ ] 4.1 Códigos de estado correctos
- [ ] 4.2 Paginación — offset vs cursor
- [ ] 4.2 Filtrado, orden y búsqueda
- [ ] 4.2 Versionado — URI, cabecera, nativo en Spring Framework 7
- [ ] 4.3 HATEOAS
- [ ] 4.3 Idempotencia con claves de idempotencia
- [ ] 4.3 Errores — RFC 9457 Problem Details
- [ ] 4.4 OpenAPI — contract-first vs code-first
- [ ] 4.4 Capas, DTOs y mapeo — [[Guia Arquitectura de APIs - DTOs, capas y responsabilidades]]
- [ ] 4.4 CRUD bien hecho — [[Guia CRUD - Conceptos, capas y buenas practicas]]
- [ ] 4.5 Rate limiting, ETag, caché HTTP

### 14_5 Otros estilos de API
- [ ] 5.1 GraphQL — esquema, resolvers, N+1 con DataLoader
- [ ] 5.1 gRPC — Protobuf, streaming; soporte en Spring Boot 4.1
- [ ] 5.1 WebSocket y SSE
- [ ] 5.2 Webhooks
- [ ] 5.2 Evolución de contratos y compatibilidad hacia atrás

### 14_6 Mensajería
- [ ] 6.1 Kafka en profundidad — topics, particiones, offsets, consumer groups, rebalanceos, retención, compactación, KRaft (clientes 4.4.0; 4.x solo KRaft)
- [ ] 6.2 Productores — `acks`, idempotencia, transacciones, batching
- [ ] 6.2 Consumidores — commits, reintentos, dead letter topics
- [ ] 6.2 RabbitMQ — exchanges, colas, ack, DLQ
- [ ] 6.3 Semánticas de entrega — at-most-once, at-least-once, exactly-once (límites)
- [ ] 6.3 Idempotencia del consumidor
- [ ] 6.3 Patrón Outbox
- [ ] 6.4 Sagas — coreografía vs orquestación
- [ ] 6.4 Evolución de esquemas — Avro/Protobuf, Schema Registry
- [ ] 6.4 Ordenamiento y particionado por clave

### 14_7 Microservicios
- [ ] 7.1 Patrones — API gateway, BFF, strangler fig, sidecar
- [ ] 7.1 Datos por servicio y sus costos
- [ ] 7.1 Comunicación síncrona vs asíncrona
- [ ] 7.2 Descubrimiento de servicios y configuración
- [ ] 7.2 Costos operativos — observabilidad, despliegue, pruebas
- [ ] 7.2 Anti-patrones — monolito distribuido, acoplamiento por base de datos compartida

### 14_8 Fundamentos de sistemas distribuidos
- [ ] 8.1 Falacias de la computación distribuida
- [ ] 8.1 Teorema CAP y PACELC
- [ ] 8.1 Modelos de consistencia — lineal, secuencial, causal, eventual
- [ ] 8.2 Consenso (Raft, Paxos) — visión general
- [ ] 8.2 Relojes — lógicos, vectoriales, desfase de relojes físicos
- [ ] 8.2 Replicación y particionado (sharding)
- [ ] 8.3 Transacciones distribuidas — 2PC y alternativas (sagas)
- [ ] 8.3 Idempotencia y deduplicación
- [ ] 8.3 Hashing consistente

### 14_9 Resiliencia
- [ ] 9.1 Timeouts en toda llamada remota
- [ ] 9.1 Reintentos con backoff exponencial y jitter
- [ ] 9.1 Circuit breaker
- [ ] 9.2 Bulkhead
- [ ] 9.2 Backpressure
- [ ] 9.2 Rate limiting y load shedding
- [ ] 9.3 Degradación elegante y fallbacks
- [ ] 9.3 Resilience4j y resiliencia nativa de Spring Framework 7

### 14_10 Cachés, gateways y descubrimiento
- [ ] 10.1 Caché local y distribuida (Redis, Caffeine); invalidación
- [ ] 10.1 CDN y caché HTTP
- [ ] 10.1 API gateways — Spring Cloud Gateway, Kong, Envoy
- [ ] 10.2 Service mesh (visión general)
- [ ] 10.2 Descubrimiento de servicios — DNS, Consul, Kubernetes

### 14_11 Práctica de diseño de sistemas
- [ ] 11.1 Estimación de capacidad (QPS, almacenamiento, ancho de banda)
- [ ] 11.1 Diseños clásicos — acortador de URLs, feed, chat, rate limiter, cola de trabajos
- [ ] 11.1 Documentar con diagramas C4
- [ ] 11.2 Revisar diseños propios con listas de atributos de calidad

## Preguntas de dominio
1. ¿Qué diferencia hay entre arquitectura hexagonal y en capas?
2. ¿Cuándo un monolito modular es mejor que microservicios?
3. ¿Qué es un agregado y qué invariantes protege?
4. ¿Qué garantiza y qué no garantiza "exactly-once" en Kafka?
5. ¿Cómo evita el patrón Outbox pérdidas de mensajes?
6. ¿Qué diferencia hay entre saga coreografiada y orquestada?
7. ¿Qué dice CAP y cómo se aplica a una decisión real?
8. ¿Qué verbos HTTP son idempotentes y por qué importa?
9. ¿Cuándo usar GraphQL o gRPC frente a REST?
10. ¿Cómo se configuran timeouts, reintentos y circuit breaker sin provocar tormentas de reintentos?
11. ¿Qué es la consistencia eventual y cómo se explica al usuario?
12. ¿Cómo se evoluciona un contrato de API sin romper clientes?

## Prácticas
1. Reestructurar una app en capas a hexagonal y comparar el costo de cambio.
2. Modelar un dominio con DDD táctico usando records y agregados.
3. Diseñar y documentar una API con OpenAPI contract-first.
4. Implementar Outbox con Kafka y un consumidor idempotente.
5. Implementar una saga orquestada para un pedido con compensaciones.
6. Añadir circuit breaker y bulkhead con Resilience4j y simular fallos.
7. Diseñar en papel un sistema de feed con estimación de capacidad.
8. Escribir tres ADRs de decisiones reales de un proyecto propio.

## Errores comunes
- Microservicios prematuros.
- Base de datos compartida entre servicios.
- Reintentos sin backoff ni idempotencia.
- Llamadas remotas sin timeout.
- Eventos con acoplamiento fuerte al esquema interno.
- Asumir exactly-once de extremo a extremo.
- APIs que filtran el modelo de persistencia.
- Sobreingeniería con CQRS/Event Sourcing sin necesidad.
- Ignorar el orden de mensajes por partición.

## Notas relacionadas
[[Guia SOLID - Principios con ejemplos Java y Spring]] · [[Guia GRASP - Principios de asignacion de responsabilidades]] · [[Guia Arquitecturas de Software - Comparativa y Usos]] · [[Guia Arquitectura de APIs - DTOs, capas y responsabilidades]] · [[Guia CRUD - Conceptos, capas y buenas practicas]]

## Fuentes
- https://kafka.apache.org/documentation/
- https://www.rfc-editor.org/rfc/rfc9457
- https://spec.openapis.org/oas/latest.html
- https://martinfowler.com/
- https://microservices.io/patterns/
- Designing Data-Intensive Applications, Martin Kleppmann


---

# Java 15 - Producción

> Resultado: desplegar, asegurar, observar y operar aplicaciones Java en producción, y actualizar JDK y frameworks sin sobresaltos.

**Requisitos:** [[Java 14 - Arquitectura, APIs y sistemas distribuidos]] · **Siguiente:** [[Java 16 - Proyectos y dominio]]

## Temas

### 15_1 Seguridad de aplicaciones
- [ ] 1.1 OWASP Top 10 aplicado a Java — inyección, control de acceso roto, SSRF, componentes vulnerables
- [ ] 1.1 OWASP ASVS como lista de verificación
- [ ] 1.1 Gestión de secretos — Vault, secretos de Kubernetes, AWS Secrets Manager; nunca en el repositorio
- [ ] 1.2 Escaneo de dependencias y SBOM — ver [[Java 11 - Build, testing y calidad]]
- [ ] 1.2 Cabeceras de seguridad — CSP, HSTS, X-Content-Type-Options
- [ ] 1.2 Validación de entrada y codificación de salida
- [ ] 1.3 Endurecimiento de autenticación y autorización — MFA, rotación de tokens, mínimo privilegio
- [ ] 1.3 Deserialización segura — filtros (JEP 415)
- [ ] 1.3 TLS — TLS 1.3 y configuración de certificados; intercambio híbrido poscuántico en TLS 1.3 (JEP 527, Java 27)
- [ ] 1.4 Protección SSRF en Spring Boot 4.1 (`InetAddressFilter`)
- [ ] 1.4 Actualizaciones de seguridad del JDK — aplicar CPU trimestrales

### 15_2 Observabilidad
- [ ] 2.1 Logging estructurado (JSON), niveles y correlación con MDC
- [ ] 2.1 Métricas — Micrometer: contadores, temporizadores, histogramas; métricas RED y USE
- [ ] 2.1 Trazas distribuidas — propagación de contexto
- [ ] 2.2 OpenTelemetry — SDK, instrumentación automática, agente
- [ ] 2.2 Dashboards — Grafana; Prometheus
- [ ] 2.2 Alertas y SLOs — SLI, SLO, presupuesto de error
- [ ] 2.3 Health checks y probes
- [ ] 2.3 Perfiles en producción — JFR continuo; ver [[Java 09 - JVM por dentro]]

### 15_3 Rendimiento
- [ ] 3.1 Pruebas de carga — Gatling, k6, JMeter
- [ ] 3.1 Perfilado en producción — JFR, async-profiler
- [ ] 3.1 Planificación de capacidad
- [ ] 3.2 Latencias de cola (p95, p99) y coordinated omission
- [ ] 3.2 Ajuste de pools (HTTP, base de datos, hilos)
- [ ] 3.2 Costo de GC y de arranque en entornos con autoescalado

### 15_4 Contenedores
- [ ] 4.1 Dockerfile para Java — multi-stage, imagen base mínima, usuario no root
- [ ] 4.1 JARs en capas — herramienta `layertools` eliminada en Boot 4.1; usar alternativas de empaquetado en capas
- [ ] 4.1 Buildpacks (Paketo) y Jib
- [ ] 4.2 Ergonomía de la JVM en contenedores — `MaxRAMPercentage`, CPUs visibles
- [ ] 4.2 Imágenes con `jlink` y GraalVM native
- [ ] 4.2 Arranque rápido — AOT cache (Leyden), CRaC; ver [[Java 09 - JVM por dentro]]
- [ ] 4.3 Escaneo de imágenes

### 15_5 Kubernetes (fundamentos)
- [ ] 5.1 Pods, Deployments, Services, Ingress
- [ ] 5.1 Probes — liveness, readiness, startup
- [ ] 5.1 Recursos — requests y limits; efecto sobre GC y heap
- [ ] 5.2 ConfigMaps y Secrets
- [ ] 5.2 Autoescalado — HPA
- [ ] 5.2 Apagado ordenado (graceful shutdown)
- [ ] 5.3 Helm y Kustomize (visión general)

### 15_6 CI/CD y despliegue
- [ ] 6.1 Pipelines — build, test, análisis, imagen, despliegue
- [ ] 6.1 Estrategias — rolling, blue/green, canary
- [ ] 6.1 Feature flags
- [ ] 6.2 Migraciones de base de datos en despliegue — expand/contract
- [ ] 6.2 Rollbacks y despliegues reversibles
- [ ] 6.2 GitOps (visión general)

### 15_7 Nube e infraestructura como código
- [ ] 7.1 Servicios AWS habituales para un backend Java — EC2, ECS/EKS, RDS/Aurora, S3, SQS/SNS, ElastiCache, CloudWatch, IAM, Secrets Manager, Lambda
- [ ] 7.2 Java en Lambda — arranque en frío, SnapStart, native
- [ ] 7.2 Infraestructura como código — Terraform, CloudFormation, CDK (visión general)
- [ ] 7.2 Costos y dimensionamiento

### 15_8 Operación
- [ ] 8.1 Respuesta a incidentes — detección, mitigación, comunicación
- [ ] 8.1 Postmortems sin culpa
- [ ] 8.1 Runbooks y guardias (on-call)
- [ ] 8.2 Diagnóstico de incidentes típicos — OOM, CPU alta, pausas de GC, pool de conexiones agotado, fugas de hilos
- [ ] 8.2 Gestión de la deuda técnica y actualizaciones

### 15_9 Actualizar JDK y frameworks en producción
- [ ] 9.1 Calendario — seguir el LTS vigente (25) y planear el siguiente (29, sept 2027)
- [ ] 9.1 Ambientes de prueba con el JDK nuevo antes de producción
- [ ] 9.1 Comparar rendimiento y GC antes y después
- [ ] 9.2 Actualizar la imagen base y distribución
- [ ] 9.2 Plan de reversa; ver [[Java 07 - Versiones y migracion]]

## Preguntas de dominio
1. ¿Cómo detecta y responde a una vulnerabilidad en una dependencia transitiva?
2. ¿Qué tres señales definen la observabilidad y cómo se correlacionan?
3. ¿Qué es un SLO y cómo se relaciona con el presupuesto de error?
4. ¿Cómo se configura la memoria de la JVM dentro de un contenedor?
5. ¿Qué diferencia hay entre liveness y readiness?
6. ¿Cómo hacer un despliegue canary de una migración de esquema?
7. ¿Qué pasos sigue ante un `OutOfMemoryError` en producción?
8. ¿Qué es coordinated omission?
9. ¿Por qué no guardar secretos en variables en la imagen?
10. ¿Cómo hacer un apagado ordenado de un servicio Spring Boot?
11. ¿Cuándo adoptar un JDK nuevo en producción?
12. ¿Cómo se redacta un postmortem útil?

## Prácticas
1. Containerizar una aplicación Spring Boot con Dockerfile multi-stage y con buildpacks; comparar tamaños.
2. Desplegar en un clúster local (kind o minikube) con probes y límites de recursos.
3. Instrumentar con OpenTelemetry y visualizar trazas y métricas en Grafana.
4. Ejecutar una prueba de carga con k6 y localizar un cuello de botella con JFR.
5. Montar un pipeline CI/CD con despliegue canary.
6. Simular un incidente (pool agotado) y escribir el postmortem.
7. Auditar dependencias con un SBOM y corregir una vulnerabilidad.
8. Actualizar una aplicación de JDK 21 a 25 en un entorno de pruebas y medir.

## Errores comunes
- Límites de memoria del contenedor menores que el heap más la memoria no-heap.
- Probes mal configurados que provocan reinicios en cascada.
- Logs sin correlación ni estructura.
- Alertas sobre causas en lugar de síntomas.
- Secretos en el repositorio o en la imagen.
- Medir solo promedios y no percentiles.
- Cambios de esquema incompatibles en el mismo despliegue.
- Ejecutar como root en el contenedor.
- Posponer indefinidamente la actualización de JDK.

## Notas relacionadas
[[Java 8 - Notas|Java 8]] · [[Java 25 - Ejecutar Java25Showcase]]

## Fuentes
- https://owasp.org/www-project-top-ten/
- https://owasp.org/www-project-application-security-verification-standard/
- https://opentelemetry.io/docs/languages/java/
- https://kubernetes.io/docs/home/
- https://docs.spring.io/spring-boot/reference/packaging/container-images/index.html
- https://sre.google/sre-book/table-of-contents/


---

# Java 16 - Proyectos y dominio

> Resultado: consolidar el conocimiento con una escalera de proyectos, verificar el dominio con preguntas difíciles y mantener la actualización continua.

**Requisitos:** [[Java 15 - Produccion]] · **Siguiente:** [[Java 00 - Indice]] (repetir ciclo con la siguiente versión)

## Temas

### 16_1 Escalera de proyectos
| Etapa | Proyecto | Fases que ejercita | Criterios de aceptación |
|---|---|---|---|
| 1 | CLI de gestión de tareas (archivo fuente compacto → proyecto Maven) | 01, 02, 03 | Persiste en archivo, tiene pruebas unitarias, README, empaquetado `jar` |
| 2 | Biblioteca de estructuras de datos propia | 05, 06 | Lista, mapa hash, heap y árbol con pruebas y benchmark JMH |
| 3 | Procesador de logs con streams y regex | 04, 06 | Procesa 1 GB en streaming, memoria acotada, informe agrupado con `Collectors` |
| 4 | Servidor de chat/descarga concurrente | 08 | Maneja 10 000 conexiones con virtual threads; sin data races (jcstress/pruebas) |
| 5 | API REST de biblioteca con Spring Boot y PostgreSQL | 11, 12, 13 | CRUD + paginación + validación + `ProblemDetail`; Testcontainers; Flyway |
| 6 | API segura con OAuth2/JWT y roles | 13, 15 | Resource server, pruebas de seguridad, sin secretos en el repositorio |
| 7 | Sistema de pedidos con Kafka, Outbox y saga | 14 | Idempotencia, reintentos, DLQ, consistencia eventual demostrada |
| 8 | Monolito modular con DDD (Spring Modulith) | 14 | Límites verificados con pruebas; agregados e invariantes |
| 9 | Plataforma observable y desplegada | 15 | Docker, Kubernetes local, OpenTelemetry, dashboards, SLOs, pipeline CI/CD |
| 10 | Proyecto legado Java 8 migrado 8 → 11 → 17 → 21 → 25 | 07 y todas | Ver abajo |
| 11 | Proyecto integrador full-stack | todas | Ver abajo |

- [ ] 1.1 Etapa 1 completada
- [ ] 1.1 Etapa 2 completada
- [ ] 1.1 Etapa 3 completada
- [ ] 1.2 Etapa 4 completada
- [ ] 1.2 Etapa 5 completada
- [ ] 1.2 Etapa 6 completada
- [ ] 1.3 Etapa 7 completada
- [ ] 1.3 Etapa 8 completada
- [ ] 1.3 Etapa 9 completada
- [ ] 1.4 Etapa 10 completada
- [ ] 1.4 Etapa 11 completada

### 16_2 Proyecto legado: Java 8 migrado paso a paso
- [ ] 2.1 Escribir deliberadamente una aplicación en Java 8 (Spring Boot 2.x, `javax`, `Date`, bucles, clases anónimas)
- [ ] 2.1 Cubrirla con pruebas de caracterización antes de migrar
- [ ] 2.1 Migrar 8 a 11 — [[Java LTS 8]] → [[Java LTS 11]]; corregir módulos eliminados
- [ ] 2.2 Migrar 11 a 17 — [[Java LTS 17]]; adoptar records, text blocks, `switch` expresión; Spring Boot 3 y `jakarta`
- [ ] 2.2 Migrar 17 a 21 — [[Java LTS 21]]; patrones, Sequenced Collections, virtual threads
- [ ] 2.2 Migrar 21 a 25 — [[Java LTS 25]]; Scoped Values, AOT cache, archivos compactos
- [ ] 2.3 Registrar para cada salto: cambios, roturas, tiempo, rendimiento antes y después
- [ ] 2.3 Publicar una guía con las lecciones aprendidas

### 16_3 Proyecto integrador full-stack
- [ ] 3.1 Backend Java (Spring Boot 4.x) con arquitectura hexagonal, PostgreSQL, Kafka y OAuth2
- [ ] 3.1 Frontend Angular que consuma la API — ver [[Angular 00 - Indice]]
- [ ] 3.1 Contrato OpenAPI compartido y cliente generado
- [ ] 3.2 Observabilidad, CI/CD y despliegue en contenedores
- [ ] 3.2 Documentación: README, diagramas C4 y ADRs
- [ ] 3.2 Presentación del proyecto con métricas reales

### 16_4 Autoevaluación de dominio (preguntas difíciles por área)
- [ ] 4.1 Lenguaje — ¿Qué imprime un fragmento con caché de `Integer`, ternario con boxing y `+=` en `byte`? Explicar cada resultado
- [ ] 4.2 POO — ¿Cómo se rompe el contrato de `equals` en una jerarquía con `instanceof` y cómo lo resuelve el uso de records y sealed?
- [ ] 4.3 Colecciones — Explicar `HashMap.resize` y treeificación y construir un caso de colisión
- [ ] 4.3 Genéricos — ¿Por qué `List<? extends Number>` no permite `add`? Ejemplo con PECS
- [ ] 4.3 Streams — ¿Qué sucede con `sorted().limit()` en un stream paralelo infinito?
- [ ] 4.4 Concurrencia — Demostrar con el JMM un fallo de publicación insegura; explicar pinning
- [ ] 4.4 JVM — Explicar qué hace el JIT con un método caliente y cuándo desoptimiza
- [ ] 4.4 GC — Elegir recolector para tres perfiles de carga y justificar
- [ ] 4.5 Plataforma — ¿Qué restricciones impone la encapsulación fuerte a frameworks de DI?
- [ ] 4.5 Build — Resolver un conflicto de dependencias transitivas
- [ ] 4.5 Persistencia — Diagnosticar un N+1 y una anomalía de aislamiento
- [ ] 4.6 Spring — Explicar por qué `@Transactional` falla en autoinvocación
- [ ] 4.6 Arquitectura — Justificar un monolito modular frente a microservicios para un caso concreto
- [ ] 4.6 Distribuidos — Diseñar una saga con compensaciones y explicar "exactly-once"
- [ ] 4.7 Producción — Reconstruir un incidente de OOM en contenedor a partir de logs y JFR
- [ ] 4.7 Versiones — Dado un fragmento, indicar la versión mínima de Java que lo compila

### 16_5 Certificación
- [ ] 5.1 Oracle Certified Professional: Java SE 21 Developer, examen 1Z0-830
- [ ] 5.2 Oracle Certified Professional: Java SE 25 Developer, examen 1Z0-831 — 50 preguntas, 120 min, 68% para aprobar, costo aproximado USD 245 (sin verificar: datos de sitios de terceros; confirmar en la página de certificación de Oracle)
- [ ] 5.3 Preparar con simulacros y revisar el temario oficial actualizado (sin verificar)
- [ ] 5.3 Certificaciones de nube y Kubernetes como complemento (opcional)

### 16_6 Lecturas
- [ ] 6.1 The Java Language Specification (JLS) — https://docs.oracle.com/javase/specs/
- [ ] 6.1 The Java Virtual Machine Specification (JVMS)
- [ ] 6.1 Effective Java — Joshua Bloch
- [ ] 6.2 Java Concurrency in Practice — Brian Goetz et al.
- [ ] 6.2 Modern Java in Action — Raoul-Gabriel Urma et al.
- [ ] 6.2 Java Performance — Scott Oaks
- [ ] 6.3 Optimizing Cloud Native Java — Ben Evans
- [ ] 6.3 Clean Code — Robert C. Martin
- [ ] 6.3 Refactoring — Martin Fowler
- [ ] 6.4 Domain-Driven Design — Eric Evans
- [ ] 6.4 Designing Data-Intensive Applications — Martin Kleppmann
- [ ] 6.4 Head First Design Patterns / Design Patterns (GoF)
- [ ] 6.5 Java Generics and Collections — Naftalin y Wadler
- [ ] 6.5 Spring in Action — Craig Walls

### 16_7 Mantenerse al día
- [ ] 7.1 Seguir el índice de JEPs — https://openjdk.org/jeps/
- [ ] 7.1 Páginas de cada release — https://openjdk.org/projects/jdk/NN/
- [ ] 7.1 https://inside.java/ y notas de versión del JDK
- [ ] 7.2 Listas de correo de OpenJDK (amber-dev, loom-dev, valhalla-dev, etc.)
- [ ] 7.2 Conferencias — JavaOne, Devoxx, JavaZone, QCon, Spring I/O
- [ ] 7.2 Boletines — JVM Weekly, Foojay
- [ ] 7.3 Actualizar este roadmap cada seis meses — ver [[Java 00 - Indice]]

## Preguntas de dominio
1. ¿Qué enseñó cada salto de la migración 8 → 25 del proyecto legado?
2. ¿Qué decisión de arquitectura del integrador cambiarías hoy y por qué?
3. ¿Cómo demostrarías con datos que virtual threads mejoran (o no) un servicio?
4. ¿Qué parte del roadmap te sigue costando y cómo la atacarás?
5. ¿Qué versión de Java mínima requiere cada característica clave que usas?
6. ¿Cómo explicarías el modelo de memoria a un compañero junior?
7. ¿Qué haces cuando sale un JDK nuevo?
8. ¿Qué compromisos aceptaste en el proyecto final y por qué?

## Prácticas
1. Completar al menos 6 etapas de la escalera con repositorio, pruebas y README.
2. Ejecutar y documentar la migración del proyecto legado completo.
3. Entregar el proyecto integrador con Angular.
4. Hacer un simulacro completo del examen 1Z0-831 y analizar errores.
5. Dar una charla corta sobre un tema de las fases 08 a 10.
6. Revisar el código de un proyecto de código abierto Java y proponer una mejora.
7. Escribir un artículo técnico sobre una trampa aprendida.
8. Actualizar la hoja de ruta con el siguiente JDK publicado.

## Errores comunes
- Proyectos de tutorial sin pruebas ni despliegue.
- Saltar el proyecto legado y perder la práctica de migración.
- Estudiar para el examen sin practicar código real.
- Acumular lecturas sin aplicarlas.
- Usar versiones de preview en proyectos de portafolio sin avisarlo.
- Dejar los proyectos sin README, diagramas ni decisiones registradas.

## Notas relacionadas
[[Java LTS 8]] · [[Java LTS 11]] · [[Java LTS 17]] · [[Java LTS 21]] · [[Java LTS 25]] · [[Angular 00 - Indice]] · [[Java 8 vs Java 25]]

## Fuentes
- https://docs.oracle.com/javase/specs/jls/se25/html/index.html
- https://docs.oracle.com/javase/specs/jvms/se25/html/index.html
- https://education.oracle.com/
- https://inside.java/
- https://openjdk.org/jeps/


---

