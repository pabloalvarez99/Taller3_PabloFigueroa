package Taller3_PabloFigueroa;

import java.util.ArrayList;

// un mago tiene un nombre y varios hechizos
public class Mago implements Puntuable {
    private String nombre;
    private ArrayList<Hechizo> hechizos = new ArrayList<>(); // los hechizos que sabe
    // constructor
    public Mago(String nombre) {
        this.nombre = nombre;
    }
    // getters y setter
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public ArrayList<Hechizo> getHechizos() {
        return hechizos;
    }
    // le agrega un hechizo
    public void agregarHechizo(Hechizo hechizo) {
        hechizos.add(hechizo);
    }
    // le saca un hechizo
    public void quitarHechizo(Hechizo hechizo) {
        hechizos.remove(hechizo);
    }
    // ve si ya tiene ese hechizo (x nombre)
    public boolean tieneHechizo(String nombreHechizo) {
        for (Hechizo hechizo : hechizos) {
            if (hechizo.getNombre().equals(nombreHechizo)) {
                return true;
            }
        }
        return false;
    }
    // puntaje del mago = suma de todos sus hechizos
    public int calcularPuntaje() {
        int total = 0;
        for (Hechizo hechizo : hechizos) {
            total += hechizo.calcularPuntaje();
        }
        return total;
    }
    // arma la linea pal txt: nombre;h1|h2|h3
    public String aLineaArchivo() {
        String linea = nombre + ";";
        for (int i = 0; i < hechizos.size(); i++) {
            linea += hechizos.get(i).getNombre();
            if (i < hechizos.size() - 1) {
                linea += "|"; // separador entre hechizos
            }
        }
        return linea;
    }
    // texto pa mostrar
    public String descripcion() {
        return nombre + " | Hechizos: " + hechizos.size();
    }
}
