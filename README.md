# Taller 3 - Magos y Hechizos (POO 2026-I)

Sistema de consola en Java que administra un catalogo de **magos** y
**hechizos**. Cada hechizo pertenece a un elemento (Fuego, Tierra, Planta
o Agua) y cada mago domina uno o mas hechizos. El programa permite
administrar los datos (CRUD) y generar reportes y rankings segun el
puntaje de cada hechizo y mago.

## Integrantes

| Integrante | RUT | Usuario GitHub |
|------------|-----|----------------|
| Pablo Figueroa | (completar) | pabloalvarez99 |

Repositorio: https://github.com/pabloalvarez99/Taller3_PabloFigueroa

> El RUT y la carrera no estan en el Taller 2; complete esos dos datos
> (tambien en la cabecera de `Main.java`).

## Estructura del proyecto

Todas las clases estan en un solo paquete `Taller3_PabloFigueroa`:

```
src/
 ├─ module-info.java
 └─ Taller3_PabloFigueroa/
     ├─ Puntuable.java       <- interfaz: comportamiento "tener puntaje"
     ├─ Hechizo.java         <- clase base abstracta
     ├─ HechizoFuego.java    <- subclase (Dano * DuracionQuemadura)
     ├─ HechizoTierra.java   <- subclase ((Dano * MejoraDefensa) / 2)
     ├─ HechizoPlanta.java   <- subclase (Dano + DuracionStun * CantPlantas)
     ├─ HechizoAgua.java     <- subclase ((Dano + Heal + Presion) * 2)
     ├─ Mago.java            <- domina una lista de hechizos
     ├─ Sistema.java         <- carga/guardado de archivos + CRUD + rankings
     └─ Main.java            <- menus e interaccion (punto de entrada)

Magos.txt        <- datos de los magos
Hechizos.txt     <- datos de los hechizos
```

### Conceptos de POO aplicados

- **Herencia:** `Hechizo` es una clase abstracta y cada elemento es una
  subclase con su propia formula de puntaje y su propio formato de guardado.
- **Interfaces:** `Puntuable` define el metodo `calcularPuntaje()` y lo
  implementan tanto los hechizos como los magos.
- **Encapsulamiento:** los atributos son privados y se acceden por getters.
- **Colecciones:** se usa `ArrayList` para el catalogo de hechizos, la
  lista de magos y el repertorio de cada mago.
- **Arquitectura:** la clase `Main` (interaccion con el usuario) esta
  separada de la clase `Sistema` (logica de negocio y persistencia).

## Formato de los archivos

```
Magos.txt      ->  NombreMago;Hechizo1|Hechizo2|...
Hechizos.txt   ->  NombreHechizo;Tipo;Dano;Parametros
   Fuego   ->  Nombre;Fuego;Dano;DuracionQuemadura
   Tierra  ->  Nombre;Tierra;Dano;MejoraDefensa
   Planta  ->  Nombre;Planta;Dano;DuracionStun,CantPlantas
   Agua    ->  Nombre;Agua;Dano;CantidadHeal,PresionDelAgua
```

Cada operacion del panel Administrador se guarda de inmediato en el
`.txt` correspondiente, respetando el formato original.

## Funcionalidades

**Panel Administrador**

1. Agregar Mago
2. Modificar Mago (cambiar nombre, agregar o quitar hechizos)
3. Eliminar Mago
4. Agregar Hechizo
5. Modificar Hechizo (el cambio se refleja en los magos que lo dominan)
6. Eliminar Hechizo (se quita tambien del repertorio de cada mago)

**Panel Analista**

1. Top 10 Mejores Hechizos
2. Top 3 Mejores Magos
3. Mostrar todos los Hechizos
4. Mostrar todos los Magos
5. Mostrar todos los Hechizos con su puntaje
6. Mostrar todos los Magos con su puntaje

## Ejecucion

### Desde Eclipse
1. `File > Import > Existing Projects into Workspace` y seleccionar esta carpeta.
2. Ejecutar la clase `Main` (Run As > Java Application).

### Desde la terminal
Ubicarse en la carpeta del proyecto (donde estan los `.txt`) y ejecutar:

```bash
javac -encoding UTF-8 -d bin src/module-info.java src/Taller3_PabloFigueroa/*.java
java -cp bin Taller3_PabloFigueroa.Main
```
