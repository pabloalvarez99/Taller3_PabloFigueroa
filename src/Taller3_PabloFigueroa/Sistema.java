package Taller3_PabloFigueroa;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

// aca esta toda la logica, no imprime nada (eso lo hace Main)
public class Sistema {
    private ArrayList<Hechizo> hechizos = new ArrayList<>(); // catalogo de hechizos
    private ArrayList<Mago> magos = new ArrayList<>(); // todos los magos
    // archivos
    // lee el txt de hechizos y va creando cada uno
    public void cargarHechizos() throws IOException {
        Scanner lector = new Scanner(new File("Hechizos.txt"));
        while (lector.hasNextLine()) {
            String[] parte = lector.nextLine().split(";"); // corto la linea x el ;
            hechizos.add(crearHechizo(parte[0], parte[1], Integer.parseInt(parte[2]), parte[3]));
        }
        lector.close();
    }
    // lee el txt de magos y le engancha sus hechizos
    public void cargarMagos() throws IOException {
        Scanner lector = new Scanner(new File("Magos.txt"));
        while (lector.hasNextLine()) {
            String[] parte = lector.nextLine().split(";");
            Mago mago = new Mago(parte[0]);
            String[] nombres = parte[1].split("\\|"); // los hechizos van separados x |
            for (int i = 0; i < nombres.length; i++) {
                Hechizo hechizo = buscarHechizo(nombres[i]);
                if (hechizo != null) { // x si acaso no lo encuentra
                    mago.agregarHechizo(hechizo);
                }
            }
            magos.add(mago);
        }
        lector.close();
    }
    // segun el tipo crea la subclase que corresponde
    private Hechizo crearHechizo(String nombre, String tipo, int dano, String extra) {
        if (tipo.equals("Fuego")) {
            return new HechizoFuego(nombre, dano, Integer.parseInt(extra));
        } else if (tipo.equals("Tierra")) {
            return new HechizoTierra(nombre, dano, Integer.parseInt(extra));
        } else if (tipo.equals("Planta")) {
            String[] datos = extra.split(","); // planta trae 2 datos
            return new HechizoPlanta(nombre, dano, Integer.parseInt(datos[0]), Integer.parseInt(datos[1]));
        } else { // agua
            String[] datos = extra.split(",");
            return new HechizoAgua(nombre, dano, Integer.parseInt(datos[0]), Integer.parseInt(datos[1]));
        }
    }
    // guardar
    // reescribe todo el txt de hechizos
    public void guardarHechizos() throws IOException {
        BufferedWriter escritor = new BufferedWriter(new FileWriter("Hechizos.txt"));
        for (Hechizo hechizo : hechizos) {
            escritor.write(hechizo.aLineaArchivo()); // cada hechizo sabe como guardarse
            escritor.newLine();
        }
        escritor.close();
    }
    // reescribe todo el txt de magos
    public void guardarMagos() throws IOException {
        BufferedWriter escritor = new BufferedWriter(new FileWriter("Magos.txt"));
        for (Mago mago : magos) {
            escritor.write(mago.aLineaArchivo());
            escritor.newLine();
        }
        escritor.close();
    }
    // busquedas
    // busca un hechizo x nombre, null si no esta
    public Hechizo buscarHechizo(String nombre) {
        for (Hechizo hechizo : hechizos) {
            if (hechizo.getNombre().equals(nombre)) {
                return hechizo;
            }
        }
        return null;
    }
    // lo mismo pero con magos
    public Mago buscarMago(String nombre) {
        for (Mago mago : magos) {
            if (mago.getNombre().equals(nombre)) {
                return mago;
            }
        }
        return null;
    }
    // crud hechizos
    // crea el hechizo y lo mete al catalogo
    public void agregarHechizo(String nombre, String tipo, int dano, String extra) {
        hechizos.add(crearHechizo(nombre, tipo, dano, extra));
    }
    // saca el viejo y pone el nuevo
    public void modificarHechizo(Hechizo viejo, String nombre, String tipo, int dano, String extra) {
        Hechizo nuevo = crearHechizo(nombre, tipo, dano, extra);
        hechizos.set(hechizos.indexOf(viejo), nuevo);
        // ojo: tambien hay que cambiarlo en los magos que lo tenian
        for (Mago mago : magos) {
            ArrayList<Hechizo> repertorio = mago.getHechizos();
            for (int i = 0; i < repertorio.size(); i++) {
                if (repertorio.get(i) == viejo) {
                    repertorio.set(i, nuevo);
                }
            }
        }
    }
    // lo borra del catalogo y de todos los magos
    public void eliminarHechizo(Hechizo hechizo) {
        hechizos.remove(hechizo);
        for (Mago mago : magos) {
            mago.quitarHechizo(hechizo);
        }
    }
    // crud magos
    // agrega el mago a la lista
    public void agregarMago(Mago mago) {
        magos.add(mago);
    }
    // lo saca de la lista
    public void eliminarMago(Mago mago) {
        magos.remove(mago);
    }
    // getters de las listas
    public ArrayList<Hechizo> getHechizos() {
        return hechizos;
    }
    public ArrayList<Mago> getMagos() {
        return magos;
    }
    // rankings
    // copia los hechizos y los ordena de mayor a menor (ordenamiento x seleccion)
    public ArrayList<Hechizo> hechizosOrdenadosPorPuntaje() {
        ArrayList<Hechizo> copia = new ArrayList<>();
        for (Hechizo hechizo : hechizos) {
            copia.add(hechizo); // copio pa no desordenar la lista original
        }
        for (int i = 0; i < copia.size() - 1; i++) {
            int mejor = i;
            for (int j = i + 1; j < copia.size(); j++) {
                if (copia.get(j).calcularPuntaje() > copia.get(mejor).calcularPuntaje()) {
                    mejor = j; // me quedo con el de mayor puntaje
                }
            }
            // los doy vuelta
            Hechizo aux = copia.get(i);
            copia.set(i, copia.get(mejor));
            copia.set(mejor, aux);
        }
        return copia;
    }
    // igual que arriba pero con magos
    public ArrayList<Mago> magosOrdenadosPorPuntaje() {
        ArrayList<Mago> copia = new ArrayList<>();
        for (Mago mago : magos) {
            copia.add(mago);
        }
        for (int i = 0; i < copia.size() - 1; i++) {
            int mejor = i;
            for (int j = i + 1; j < copia.size(); j++) {
                if (copia.get(j).calcularPuntaje() > copia.get(mejor).calcularPuntaje()) {
                    mejor = j;
                }
            }
            // los doy vuelta
            Mago aux = copia.get(i);
            copia.set(i, copia.get(mejor));
            copia.set(mejor, aux);
        }
        return copia;
    }
}
