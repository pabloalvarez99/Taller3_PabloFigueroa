package Taller3_PabloFigueroa;

// clase base de los hechizos, abstracta xq cada tipo es distinto
public abstract class Hechizo implements Puntuable {
    // lo que tienen todos los hechizos
    private String nombre;
    private String tipo;
    private int dano;
    // constructor
    public Hechizo(String nombre, String tipo, int dano) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.dano = dano;
    }
    // getters
    public String getNombre() {
        return nombre;
    }
    public String getTipo() {
        return tipo;
    }
    public int getDano() {
        return dano;
    }
    // estos los hace cada subclase a su manera
    public abstract String detalleParametros();
    public abstract String aLineaArchivo();
    // texto pa mostrar en pantalla
    public String descripcion() {
        return nombre + " | Tipo: " + tipo + " | Dano: " + dano + " | " + detalleParametros();
    }
}
