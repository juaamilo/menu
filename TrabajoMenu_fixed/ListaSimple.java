class Nodo {
    public Persona dato;
    public Nodo siguiente;

    public Nodo(Persona p) {
        this.dato = p;
        this.siguiente = null;
    }
}

public class ListaSimple {
    private Nodo cabeza;

    public ListaSimple() { cabeza = null; }

    public boolean listaVacia() { return cabeza == null; }

    public void agregarAlInicio(Persona p) {
        Nodo n = new Nodo(p);
        n.siguiente = cabeza;
        cabeza = n;
    }

    public void mostrarLista() {
        if (listaVacia()) {
            System.out.println("La lista está vacía.");
            return;
        }
        System.out.println("Contenido de la lista:");
        Nodo temp = cabeza;
        int idx = 0;
        while (temp != null) {
            System.out.println(idx + ": " + temp.dato.toString());
            temp = temp.siguiente;
            idx++;
        }
    }

    public void eliminarDelInicio(String nombre) {
        if (listaVacia()) {
            System.out.println("La lista está vacía.");
            return;
        }
        // buscar y eliminar el primer nodo cuyo nombre coincida
        Nodo actual = cabeza;
        Nodo anterior = null;
        while (actual != null) {
            if (actual.dato.getNombre().equalsIgnoreCase(nombre)) {
                if (anterior == null) {
                    cabeza = actual.siguiente;
                } else {
                    anterior.siguiente = actual.siguiente;
                }
                System.out.println("Persona eliminada de la lista.");
                return;
            }
            anterior = actual;
            actual = actual.siguiente;
        }
        System.out.println("Persona no encontrada en la lista.");
    }

    public void buscarPersona(String nombre) {
        Nodo temp = cabeza;
        int pos = 0;
        while (temp != null) {
            if (temp.dato.getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("Persona encontrada en posición (lista): " + pos);
                return;
            }
            temp = temp.siguiente;
            pos++;
        }
        System.out.println("Persona no encontrada en la lista.");
    }
}