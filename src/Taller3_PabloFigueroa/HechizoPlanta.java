package Taller3_PabloFigueroa;

// hechizo de planta
public class HechizoPlanta extends Hechizo {
    private int duracionStun; // cuanto deja stuneado
    private int cantPlantas; // cuantas plantas salen
    // constructor, tipo Planta
    public HechizoPlanta(String nombre, int dano, int duracionStun, int cantPlantas) {
        super(nombre, "Planta", dano);
        this.duracionStun = duracionStun;
        this.cantPlantas = cantPlantas;
    }
    public int getDuracionStun() {
        return duracionStun;
    }
    public int getCantPlantas() {
        return cantPlantas;
    }
    // puntaje = dano + (stun * cant plantas)
    public int calcularPuntaje() {
        return getDano() + (duracionStun * cantPlantas);
    }
    // lo que se muestra
    public String detalleParametros() {
        return "Stun: " + duracionStun + ", Plantas: " + cantPlantas;
    }
    // como se guarda, planta lleva 2 datos separados x coma
    public String aLineaArchivo() {
        return getNombre() + ";Planta;" + getDano() + ";" + duracionStun + "," + cantPlantas;
    }
}
