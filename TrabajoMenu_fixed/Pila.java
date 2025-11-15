public class Pila {
    private Persona[] pila;
    private int tope;

    public Pila() {
        pila = new Persona[10]; // tamaño por defecto
        tope = 0;
    }

    public boolean pilaVacia() { return tope == 0; }
    public boolean pilaLlena() { return tope == pila.length; }

    public void push(Persona p) {
        if (pilaLlena()) {
            System.out.println("La pila está llena.");
            return;
        }
        pila[tope++] = p;
    }

    public Persona pop() {
        if (pilaVacia()) {
            System.out.println("La pila está vacía.");
            return null;
        }
        Persona p = pila[--tope];
        pila[tope] = null;
        System.out.println("Elemento desapilado: " + p.toString());
        return p;
    }

    public void mostrarPila() {
        if (pilaVacia()) {
            System.out.println("La pila está vacía.");
            return;
        }
        System.out.println("Contenido de la pila:");
        for (int i = tope-1; i >= 0; i--) {
            System.out.println(i + ": " + pila[i].toString());
        }
    }

    public void buscarEnPila(String nombre) {
        for (int i = 0; i < tope; i++) {
            if (pila[i] != null && pila[i].getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("Persona encontrada en la pila en índice: " + i);
                return;
            }
        }
        System.out.println("Persona no encontrada en la pila.");
    }
}