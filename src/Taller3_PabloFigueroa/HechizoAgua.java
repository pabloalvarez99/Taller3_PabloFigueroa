package Taller3_PabloFigueroa;

// hechizo de agua
public class HechizoAgua extends Hechizo {
    private int cantidadHeal; // cuanto cura
    private int presionAgua; // la presion del agua
    // constructor, tipo Agua
    public HechizoAgua(String nombre, int dano, int cantidadHeal, int presionAgua) {
        super(nombre, "Agua", dano);
        this.cantidadHeal = cantidadHeal;
        this.presionAgua = presionAgua;
    }
    public int getCantidadHeal() {
        return cantidadHeal;
    }
    public int getPresionAgua() {
        return presionAgua;
    }
    // puntaje = (dano + heal + presion) * 2
    public int calcularPuntaje() {
        return (getDano() + cantidadHeal + presionAgua) * 2;
    }
    // lo que se muestra
    public String detalleParametros() {
        return "Heal: " + cantidadHeal + ", Presion: " + presionAgua;
    }
    // como se guarda, igual que planta lleva 2 datos x coma
    public String aLineaArchivo() {
        return getNombre() + ";Agua;" + getDano() + ";" + cantidadHeal + "," + presionAgua;
    }
}
