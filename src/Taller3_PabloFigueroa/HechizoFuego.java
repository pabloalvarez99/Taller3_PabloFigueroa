package Taller3_PabloFigueroa;

// hechizo de fuego
public class HechizoFuego extends Hechizo {
    private int duracionQuemadura; // cuanto dura la quemadura
    // constructor, el tipo siempre es Fuego
    public HechizoFuego(String nombre, int dano, int duracionQuemadura) {
        super(nombre, "Fuego", dano);
        this.duracionQuemadura = duracionQuemadura;
    }
    public int getDuracionQuemadura() {
        return duracionQuemadura;
    }
    // puntaje = dano * duracion quemadura
    public int calcularPuntaje() {
        return getDano() * duracionQuemadura;
    }
    // lo que se muestra de este tipo
    public String detalleParametros() {
        return "Quemadura: " + duracionQuemadura;
    }
    // como se guarda en el txt
    public String aLineaArchivo() {
        return getNombre() + ";Fuego;" + getDano() + ";" + duracionQuemadura;
    }
}
