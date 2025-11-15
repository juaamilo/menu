public class Vectores {
    private Persona[] vector;
    private int tope;

    public Vectores(int tamaño) {
        vector = new Persona[tamaño];
        tope = 0;
    }

    public boolean vectorLleno() {
        return tope == vector.length;
    }

    public boolean vectorVacio() {
        return tope == 0;
    }

    public void agregarPersona(Persona p) {
        if (!vectorLleno()) {
            vector[tope++] = p;
        } else {
            System.out.println("El vector está lleno.");
        }
    }

    public void mostrarVector() {
        if (vectorVacio()) {
            System.out.println("El vector está vacío.");
            return;
        }
        System.out.println("Contenido del vector:");
        for (int i = 0; i < tope; i++) {
            System.out.println(i + ": " + vector[i].toString());
        }
    }

    public int buscarPersona(String nombre) {
        for (int i = 0; i < tope; i++) {
            if (vector[i] != null && vector[i].getNombre().equalsIgnoreCase(nombre)) return i;
        }
        return -1;
    }

    public void eliminarPersona(int posicion) {
        if (posicion < 0 || posicion >= tope) {
            System.out.println("Posición inválida o persona no encontrada.");
            return;
        }
        // desplaza hacia la izquierda
        for (int i = posicion; i < tope - 1; i++) vector[i] = vector[i+1];
        vector[tope-1] = null;
        tope--;
        System.out.println("Persona eliminada del vector.");
    }
}