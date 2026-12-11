# Notas de estudio Java en español, 055 a 497
Desarrollar el contenido de las notas 055-497 de `Java_Español`, solo en español, siguiendo `Java_Español/AGENTS.md`.
Cada nota ya existe con sus títulos; se rellena sin cambiar el orden de los temas.

## Specs

S1. "ayudame con las notas de la 055 en adelante, pero solo en español, por que voy revisando una por y pidiendo cambios, cuando ya este terminada una nota con mis cambios-observaciones, en ese momento te pido que lo pases a la version en ingles."
S2. "me referia a que hicieras todo el contenido de la 055 hasta la 497."
S3. Reglas de `Java_Español/AGENTS.md` 1-8 (PowerShell en bloques ```bash, sintético, siglas expandidas con explicación y enlace, sección `# Comandos para Linux/macOS` al final, sin archivos de ejemplo en el repo, imports explícitos en todo bloque Java).
S4. Solo se editan los archivos `Java_Español/**/NNN - *.md` de la tarea; no se crea la versión en inglés.
S5. Reglas de trabajo del worker:
- Modelo de estilo terminado: notas 051-055 (léelas primero). Cada archivo ya existe con sus títulos (`# ...`): son los temas, en ese orden; conserva los títulos y rellena debajo. Fuente de los temas: `E:/All_Notes/Personal_Notes/Software/Roadmaps/Java/Java NN - <capítulo>.md` (solo lectura). Localiza cada archivo con `find "Java_Español" -name "NNN - *.md"`.
- Contenido exacto para Java 25 LTS (JDK 25 instalado). Compila/ejecuta CADA bloque Java en un directorio temporal (`mktemp -d`, `java Archivo.java`) y bórralo; no dejes ejemplos en el repo. Si una afirmación de versión/JEP/API es incierta, compruébala con `javap`/`java` o no la afirmes; no inventes enlaces (solo URLs oficiales ciertas: openjdk.org/jeps/N, docs.oracle.com, javadoc).
- Sintético, sin repetir; tablas/viñetas cortas; ejemplos mínimos con todos los imports explícitos; comandos PowerShell en ```bash; `# Comandos para Linux/macOS` al final solo si difieren.
- Siglas con nombre completo y breve explicación + enlace oficial la primera vez.
- Referencias cruzadas por número solo si el archivo existe.
- Notas «Preguntas de dominio, prácticas y errores comunes»: responde cada pregunta breve y exacta y desarrolla las secciones de prácticas y errores.
- 3-8 KB por nota aprox. Sin versión en inglés, sin tocar otros archivos, sin commit.
- Entrega: notas completadas, notas con dudas o afirmaciones no verificadas, S# cubiertos.

## Tasks

Modelo de estilo terminado: 051, 052, 053, 054, 055. Cada tarea T<n> = un lote de notas (ver glob de cada una).

- [ ] T1 (S1-S4) gentle-ai-worker notas 055-064 (10) — sin commit
- [ ] T2 (S1-S4) gentle-ai-worker notas 065-074 (10) — sin commit
- [ ] T3 (S1-S4) gentle-ai-worker notas 075-084 (10) — sin commit
- [ ] T4 (S1-S4) gentle-ai-worker notas 085-094 (10) — sin commit
- [ ] T5 (S1-S4) gentle-ai-worker notas 095-104 (10) — sin commit
- [ ] T6 (S1-S4) gentle-ai-worker notas 105-114 (10) — sin commit
- [ ] T7 (S1-S4) gentle-ai-worker notas 115-124 (10) — sin commit
- [ ] T8 (S1-S4) gentle-ai-worker notas 125-134 (10) — sin commit
- [ ] T9 (S1-S4) gentle-ai-worker notas 135-144 (10) — sin commit
- [ ] T10 (S1-S4) gentle-ai-worker notas 145-154 (10) — sin commit
- [ ] T11 (S1-S4) gentle-ai-worker notas 155-164 (10) — sin commit
- [ ] T12 (S1-S4) gentle-ai-worker notas 165-174 (10) — sin commit
- [ ] T13 (S1-S4) gentle-ai-worker notas 175-184 (10) — sin commit
- [ ] T14 (S1-S4) gentle-ai-worker notas 185-194 (10) — sin commit
- [ ] T15 (S1-S4) gentle-ai-worker notas 195-204 (10) — sin commit
- [ ] T16 (S1-S4) gentle-ai-worker notas 205-214 (10) — sin commit
- [ ] T17 (S1-S4) gentle-ai-worker notas 215-224 (10) — sin commit
- [ ] T18 (S1-S4) gentle-ai-worker notas 225-234 (10) — sin commit
- [ ] T19 (S1-S4) gentle-ai-worker notas 235-244 (10) — sin commit
- [ ] T20 (S1-S4) gentle-ai-worker notas 245-254 (10) — sin commit
- [ ] T21 (S1-S4) gentle-ai-worker notas 255-264 (10) — sin commit
- [ ] T22 (S1-S4) gentle-ai-worker notas 265-274 (10) — sin commit
- [ ] T23 (S1-S4) gentle-ai-worker notas 275-284 (10) — sin commit
- [ ] T24 (S1-S4) gentle-ai-worker notas 285-294 (10) — sin commit
- [ ] T25 (S1-S4) gentle-ai-worker notas 295-304 (10) — sin commit
- [ ] T26 (S1-S4) gentle-ai-worker notas 305-314 (10) — sin commit
- [ ] T27 (S1-S4) gentle-ai-worker notas 315-324 (10) — sin commit
- [ ] T28 (S1-S4) gentle-ai-worker notas 325-334 (10) — sin commit
- [ ] T29 (S1-S4) gentle-ai-worker notas 335-344 (10) — sin commit
- [ ] T30 (S1-S4) gentle-ai-worker notas 345-354 (10) — sin commit
- [ ] T31 (S1-S4) gentle-ai-worker notas 355-364 (10) — sin commit
- [ ] T32 (S1-S4) gentle-ai-worker notas 365-374 (10) — sin commit
- [ ] T33 (S1-S4) gentle-ai-worker notas 375-384 (10) — sin commit
- [ ] T34 (S1-S4) gentle-ai-worker notas 385-394 (10) — sin commit
- [ ] T35 (S1-S4) gentle-ai-worker notas 395-404 (10) — sin commit
- [ ] T36 (S1-S4) gentle-ai-worker notas 405-414 (10) — sin commit
- [ ] T37 (S1-S4) gentle-ai-worker notas 415-424 (10) — sin commit
- [ ] T38 (S1-S4) gentle-ai-worker notas 425-434 (10) — sin commit
- [ ] T39 (S1-S4) gentle-ai-worker notas 435-444 (10) — sin commit
- [ ] T40 (S1-S4) gentle-ai-worker notas 445-454 (10) — sin commit
- [ ] T41 (S1-S4) gentle-ai-worker notas 455-464 (10) — sin commit
- [ ] T42 (S1-S4) gentle-ai-worker notas 465-474 (10) — sin commit
- [ ] T43 (S1-S4) gentle-ai-worker notas 485-497 (13) — sin commit
- [ ] T44 (S1-S4) gentle-ai-worker notas 485-497 (13) — sin commit

## Log

L1: "ayudame con las 053 y 054"
L2: "ayudame con las notas de la 055 en adelante, pero solo en español, por que voy revisando una por y pidiendo cambios, cuando ya este terminada una nota con mis cambios-observaciones, en ese momento te pido que lo pases a la version en ingles."
L3: "me referia a que hicieras todo el contenido de la 055 hasta la 497."
L4: Hallazgo verificado con JDK 25: la clase es `java.lang.IO` (no `java.io.IO`); `println` solo sin prefijo con `import static java.lang.IO.println;`.
