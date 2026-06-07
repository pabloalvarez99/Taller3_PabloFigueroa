# CLAUDE.md

Guia para trabajar en este proyecto con Claude Code.

## Que es

Taller 3 de POO (2026-I): sistema de consola en Java que administra magos y
hechizos. Tiene un panel Administrador (CRUD) y un panel Analista (reportes y
rankings). Los datos persisten en `Magos.txt` y `Hechizos.txt`.

## Estructura

Proyecto Eclipse, todo en un solo paquete `Taller3_PabloFigueroa`:

- `src/Taller3_PabloFigueroa/`
  - `Puntuable.java` — interfaz con `calcularPuntaje()`
  - `Hechizo.java` — clase base abstracta
  - `HechizoFuego/Tierra/Planta/Agua.java` — subclases, cada una con su formula
  - `Mago.java` — tiene una lista de hechizos
  - `Sistema.java` — logica: carga/guardado de archivos, CRUD y rankings
  - `Main.java` — menus e interaccion (punto de entrada)
- `src/module-info.java`
- `Magos.txt`, `Hechizos.txt` — datos en la raiz (se leen con ruta relativa)

## Compilar y ejecutar

Desde la raiz del proyecto (donde estan los .txt):

```
javac -encoding UTF-8 -d bin src/module-info.java src/Taller3_PabloFigueroa/*.java
java -cp bin Taller3_PabloFigueroa.Main
```

En Eclipse: Run As > Java Application sobre `Main`.

## Formulas de puntaje

- Fuego: dano * duracionQuemadura
- Tierra: (dano * mejoraDefensa) / 2
- Planta: dano + (duracionStun * cantPlantas)
- Agua: (dano + cantidadHeal + presionAgua) * 2
- Mago: suma de los puntajes de todos sus hechizos

## Formato de los .txt

- `Magos.txt`: `NombreMago;Hechizo1|Hechizo2|...`
- `Hechizos.txt`: `Nombre;Tipo;Dano;extra`
  - Fuego / Tierra: un valor extra
  - Planta / Agua: dos valores extra separados por coma

## Convenciones de estilo (IMPORTANTE, mantener)

- Nivel "conocimientos basicos", igual que el Taller 2 del alumno.
- Un solo paquete (no separar en modelo/logica/principal).
- Comentarios minimalistas y "flojos": minuscula, sin tildes, sin punto final,
  con muletillas (x, pa, aca). Etiquetas de seccion (// archivos, // menus...).
  Nada de Javadoc ni @Override.
- Strings de codigo sin tildes; las tildes van solo en los .txt de datos.
- Control de errores solo lo primordial: `leerInt()` con try-catch, avisos de
  "no existe / ya existe", `main` y menus con `throws IOException`. Sin guardas
  defensivas rebuscadas.
- Solo Scanner, BufferedWriter y ArrayList. Sin streams ni lambdas.

## Pendiente

- Completar RUT y carrera en la cabecera de `Main.java` y en `README.md`.
- Entregar (aparte) los PDF de diagrama de clases y modelo de dominio.
