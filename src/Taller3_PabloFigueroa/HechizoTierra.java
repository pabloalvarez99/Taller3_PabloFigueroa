package Taller3_PabloFigueroa;

// hechizo de tierra
public class HechizoTierra extends Hechizo {
    private int mejoraDefensa; // cuanto sube la defensa
    // constructor, tipo Tierra
    public HechizoTierra(String nombre, int dano, int mejoraDefensa) {
        super(nombre, "Tierra", dano);
        this.mejoraDefensa = mejoraDefensa;
    }
    public int getMejoraDefensa() {
        return mejoraDefensa;
    }
    // puntaje = (dano * mejora defensa) / 2
    public int calcularPuntaje() {
        return (getDano() * mejoraDefensa) / 2;
    }
    // lo que se muestra
    public String detalleParametros() {
        return "Defensa: " + mejoraDefensa;
    }
    // como se guarda en el txt
    public String aLineaArchivo() {
        return getNombre() + ";Tierra;" + getDano() + ";" + mejoraDefensa;
    }
}
