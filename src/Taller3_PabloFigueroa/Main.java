// Integrante 1: Pablo Figueroa - RUT: (completar) - Carrera: (completar)
// GitHub: pabloalvarez99 - Correo: timadapa@gmail.com
// Repositorio: https://github.com/pabloalvarez99/Taller3_PabloFigueroa
// Taller 3 POO 2026-I - Magos y Hechizos
package Taller3_PabloFigueroa;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Sistema sistema = new Sistema(); // el sistema con toda la logica
    static Scanner sc = new Scanner(System.in); // pa leer del teclado
    // arranca el programa: carga los txt y tira el menu
    public static void main(String[] args) throws IOException {
        sistema.cargarHechizos();
        sistema.cargarMagos();
        System.out.println("Datos cargados correctamente.");
        menuPrincipal();
    }
    // menus
    // menu de inicio, elige entre admin, analista o salir
    static void menuPrincipal() throws IOException {
        while (true) {
            System.out.println();
            System.out.println("===== SISTEMA DE MAGOS Y HECHIZOS =====");
            System.out.println("1) Panel Administrador");
            System.out.println("2) Panel Analista");
            System.out.println("3) Salir");
            System.out.print("Ingrese opcion: ");
            int opcion = leerInt();
            if (opcion == 1) {
                menuAdministrador();
            } else if (opcion == 2) {
                menuAnalista();
            } else if (opcion == 3) {
                System.out.println("Programa finalizado.");
                return;
            } else {
                System.out.println("Opcion invalida.");
            }
        }
    }
    // admin
    // menu del admin con las 6 cosas del crud
    static void menuAdministrador() throws IOException {
        while (true) {
            System.out.println();
            System.out.println("----- Panel Administrador -----");
            System.out.println("1) Agregar Mago");
            System.out.println("2) Modificar Mago");
            System.out.println("3) Eliminar Mago");
            System.out.println("4) Agregar Hechizo");
            System.out.println("5) Modificar Hechizo");
            System.out.println("6) Eliminar Hechizo");
            System.out.println("7) Volver");
            System.out.print("Ingrese opcion: ");
            int opcion = leerInt();
            switch (opcion) {
                case 1:
                    agregarMago();
                    break;
                case 2:
                    modificarMago();
                    break;
                case 3:
                    eliminarMago();
                    break;
                case 4:
                    agregarHechizo();
                    break;
                case 5:
                    modificarHechizo();
                    break;
                case 6:
                    eliminarHechizo();
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Opcion invalida.");
            }
        }
    }
    // pide el nombre del mago y le va metiendo hechizos
    static void agregarMago() throws IOException {
        System.out.print("Nombre del mago: ");
        String nombre = leerLinea();
        if (sistema.buscarMago(nombre) != null) { // no puede haber 2 iguales
            System.out.println("Ya existe un mago con ese nombre.");
            return;
        }
        Mago mago = new Mago(nombre);
        System.out.println("Agregue hechizos al mago (escriba 'fin' para terminar):");
        // le pido hechizos hasta que escriba fin
        while (true) {
            System.out.print("Nombre del hechizo: ");
            String nombreHechizo = leerLinea();
            if (nombreHechizo.equals("fin")) {
                break;
            }
            Hechizo hechizo = sistema.buscarHechizo(nombreHechizo);
            if (hechizo == null) {
                System.out.println("Ese hechizo no existe en el catalogo.");
            } else if (mago.tieneHechizo(nombreHechizo)) {
                System.out.println("El mago ya domina ese hechizo.");
            } else {
                mago.agregarHechizo(hechizo);
                System.out.println("Hechizo agregado al mago.");
            }
        }
        // un mago no puede quedar sin hechizos
        if (mago.getHechizos().isEmpty()) {
            System.out.println("Un mago debe dominar al menos un hechizo. No se agrego.");
            return;
        }
        sistema.agregarMago(mago);
        sistema.guardarMagos(); // lo dejo guardado al tiro
        System.out.println("Mago agregado correctamente.");
    }
    // submenu pa cambiarle cosas a un mago
    static void modificarMago() throws IOException {
        System.out.print("Nombre del mago a modificar: ");
        String nombre = leerLinea();
        Mago mago = sistema.buscarMago(nombre);
        if (mago == null) {
            System.out.println("No existe ese mago.");
            return;
        }
        while (true) {
            System.out.println();
            System.out.println("Modificando a " + mago.getNombre());
            System.out.println("1) Cambiar nombre");
            System.out.println("2) Agregar hechizo");
            System.out.println("3) Quitar hechizo");
            System.out.println("4) Volver");
            System.out.print("Ingrese opcion: ");
            int opcion = leerInt();
            if (opcion == 1) {
                System.out.print("Nuevo nombre: ");
                mago.setNombre(leerLinea());
                sistema.guardarMagos();
                System.out.println("Nombre actualizado.");
            } else if (opcion == 2) {
                System.out.print("Nombre del hechizo a agregar: ");
                String nombreHechizo = leerLinea();
                Hechizo hechizo = sistema.buscarHechizo(nombreHechizo);
                if (hechizo == null) {
                    System.out.println("Ese hechizo no existe en el catalogo.");
                } else if (mago.tieneHechizo(nombreHechizo)) {
                    System.out.println("El mago ya domina ese hechizo.");
                } else {
                    mago.agregarHechizo(hechizo);
                    sistema.guardarMagos();
                    System.out.println("Hechizo agregado.");
                }
            } else if (opcion == 3) {
                quitarHechizoDeMago(mago);
            } else if (opcion == 4) {
                return;
            } else {
                System.out.println("Opcion invalida.");
            }
        }
    }
    // muestra los hechizos del mago y saca el que elija
    static void quitarHechizoDeMago(Mago mago) throws IOException {
        ArrayList<Hechizo> repertorio = mago.getHechizos();
        if (repertorio.size() <= 1) { // tiene que quedarle al menos uno
            System.out.println("El mago debe conservar al menos un hechizo.");
            return;
        }
        for (int i = 0; i < repertorio.size(); i++) {
            System.out.println((i + 1) + ") " + repertorio.get(i).getNombre());
        }
        System.out.print("Numero del hechizo a quitar: ");
        int numero = leerInt() - 1; // resto 1 xq la lista parte en 0
        if (numero < 0 || numero >= repertorio.size()) {
            System.out.println("Numero invalido.");
            return;
        }
        mago.quitarHechizo(repertorio.get(numero));
        sistema.guardarMagos();
        System.out.println("Hechizo quitado.");
    }
    // borra un mago
    static void eliminarMago() throws IOException {
        System.out.print("Nombre del mago a eliminar: ");
        String nombre = leerLinea();
        Mago mago = sistema.buscarMago(nombre);
        if (mago == null) {
            System.out.println("No existe ese mago.");
            return;
        }
        sistema.eliminarMago(mago);
        sistema.guardarMagos();
        System.out.println("Mago eliminado correctamente.");
    }
    // pide los datos de un hechizo nuevo
    static void agregarHechizo() throws IOException {
        System.out.print("Nombre del hechizo: ");
        String nombre = leerLinea();
        if (sistema.buscarHechizo(nombre) != null) {
            System.out.println("Ya existe un hechizo con ese nombre.");
            return;
        }
        String tipo = leerTipo();
        System.out.print("Dano: ");
        int dano = leerInt();
        String extra = leerParametros(tipo); // los datos extra dependen del tipo
        sistema.agregarHechizo(nombre, tipo, dano, extra);
        sistema.guardarHechizos();
        System.out.println("Hechizo agregado correctamente.");
    }
    // cambia un hechizo x uno nuevo
    static void modificarHechizo() throws IOException {
        System.out.print("Nombre del hechizo a modificar: ");
        String nombre = leerLinea();
        Hechizo hechizo = sistema.buscarHechizo(nombre);
        if (hechizo == null) {
            System.out.println("No existe ese hechizo.");
            return;
        }
        System.out.println("Datos actuales: " + hechizo.descripcion());
        System.out.print("Nuevo nombre: ");
        String nuevoNombre = leerLinea();
        String nuevoTipo = leerTipo();
        System.out.print("Nuevo dano: ");
        int nuevoDano = leerInt();
        String nuevoExtra = leerParametros(nuevoTipo);
        sistema.modificarHechizo(hechizo, nuevoNombre, nuevoTipo, nuevoDano, nuevoExtra);
        // guardo los 2 xq el cambio afecta a los magos tambien
        sistema.guardarHechizos();
        sistema.guardarMagos();
        System.out.println("Hechizo modificado correctamente.");
    }
    // borra un hechizo
    static void eliminarHechizo() throws IOException {
        System.out.print("Nombre del hechizo a eliminar: ");
        String nombre = leerLinea();
        Hechizo hechizo = sistema.buscarHechizo(nombre);
        if (hechizo == null) {
            System.out.println("No existe ese hechizo.");
            return;
        }
        sistema.eliminarHechizo(hechizo);
        sistema.guardarHechizos();
        sistema.guardarMagos();
        System.out.println("Hechizo eliminado correctamente.");
    }
    // pide el tipo hasta que escriba uno valido
    static String leerTipo() {
        while (true) {
            System.out.print("Tipo (Fuego/Tierra/Planta/Agua): ");
            String tipo = leerLinea();
            if (tipo.equals("Fuego") || tipo.equals("Tierra") || tipo.equals("Planta") || tipo.equals("Agua")) {
                return tipo;
            }
            System.out.println("Tipo invalido.");
        }
    }
    // segun el tipo pide los datos extra y los junta en un string
    static String leerParametros(String tipo) {
        if (tipo.equals("Fuego")) {
            System.out.print("Duracion de quemadura: ");
            return "" + leerInt();
        } else if (tipo.equals("Tierra")) {
            System.out.print("Mejora de defensa: ");
            return "" + leerInt();
        } else if (tipo.equals("Planta")) { // planta lleva 2
            System.out.print("Duracion de stun: ");
            int stun = leerInt();
            System.out.print("Cantidad de plantas: ");
            int plantas = leerInt();
            return stun + "," + plantas;
        } else { // agua tambien lleva 2
            System.out.print("Cantidad de heal: ");
            int heal = leerInt();
            System.out.print("Presion del agua: ");
            int presion = leerInt();
            return heal + "," + presion;
        }
    }
    // analista
    // menu del analista con los reportes
    static void menuAnalista() {
        while (true) {
            System.out.println();
            System.out.println("----- Panel Analista -----");
            System.out.println("1) Top 10 Mejores Hechizos");
            System.out.println("2) Top 3 Mejores Magos");
            System.out.println("3) Mostrar todos los Hechizos");
            System.out.println("4) Mostrar todos los Magos");
            System.out.println("5) Mostrar todos los Hechizos con su puntaje");
            System.out.println("6) Mostrar todos los Magos con su puntaje");
            System.out.println("7) Volver");
            System.out.print("Ingrese opcion: ");
            int opcion = leerInt();
            switch (opcion) {
                case 1:
                    topHechizos();
                    break;
                case 2:
                    topMagos();
                    break;
                case 3:
                    mostrarHechizos(false);
                    break;
                case 4:
                    mostrarMagos(false);
                    break;
                case 5:
                    mostrarHechizos(true);
                    break;
                case 6:
                    mostrarMagos(true);
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Opcion invalida.");
            }
        }
    }
    // top 10 hechizos x puntaje
    static void topHechizos() {
        ArrayList<Hechizo> ordenados = sistema.hechizosOrdenadosPorPuntaje();
        System.out.println();
        System.out.println("== Top 10 Mejores Hechizos ==");
        int limite = Math.min(10, ordenados.size()); // x si hay menos de 10
        for (int i = 0; i < limite; i++) {
            Hechizo hechizo = ordenados.get(i);
            System.out.println((i + 1) + ") " + hechizo.descripcion() + " | Puntaje: " + hechizo.calcularPuntaje());
        }
    }
    // top 3 magos x puntaje
    static void topMagos() {
        ArrayList<Mago> ordenados = sistema.magosOrdenadosPorPuntaje();
        System.out.println();
        System.out.println("== Top 3 Mejores Magos ==");
        int limite = Math.min(3, ordenados.size());
        for (int i = 0; i < limite; i++) {
            Mago mago = ordenados.get(i);
            System.out.println((i + 1) + ") " + mago.getNombre() + " | Puntaje: " + mago.calcularPuntaje());
        }
    }
    // lista los hechizos, con o sin puntaje
    static void mostrarHechizos(boolean conPuntaje) {
        ArrayList<Hechizo> lista = sistema.getHechizos();
        System.out.println();
        System.out.println("== Hechizos (" + lista.size() + ") ==");
        for (Hechizo hechizo : lista) {
            if (conPuntaje) {
                System.out.println(hechizo.descripcion() + " | Puntaje: " + hechizo.calcularPuntaje());
            } else {
                System.out.println(hechizo.descripcion());
            }
        }
    }
    // lista los magos, con o sin puntaje
    static void mostrarMagos(boolean conPuntaje) {
        ArrayList<Mago> lista = sistema.getMagos();
        System.out.println();
        System.out.println("== Magos (" + lista.size() + ") ==");
        for (Mago mago : lista) {
            if (conPuntaje) {
                System.out.println(mago.descripcion() + " | Puntaje: " + mago.calcularPuntaje());
            } else {
                System.out.println(mago.descripcion());
            }
        }
    }
    // input
    // lee una linea y le saca los espacios de los lados
    static String leerLinea() {
        return sc.nextLine().trim();
    }
    // lee un numero, si se equivoca le pide de nuevo
    static int leerInt() {
        while (true) {
            String linea = sc.nextLine();
            try {
                return Integer.parseInt(linea.trim());
            } catch (Exception e) {
                System.out.print("Numero invalido. Reintente: ");
            }
        }
    }
}
