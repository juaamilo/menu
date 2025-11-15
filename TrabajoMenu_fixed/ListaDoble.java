public class ListaDoble {

    // Nodo doblemente enlazado
    private class Nodo {
        Persona dato;
        Nodo ant;
        Nodo sig;

        public Nodo(Persona dato) {
            this.dato = dato;
        }
    }

    private Nodo inicio;
    private Nodo fin;

    public ListaDoble() {
        inicio = null;
        fin = null;
    }

    // Agregar persona al final
    public void agregar(Persona p) {
        Nodo nuevo = new Nodo(p);

        if (inicio == null) {
            inicio = nuevo;
            fin = nuevo;
        } else {
            fin.sig = nuevo;
            nuevo.ant = fin;
            fin = nuevo;
        }
    }

    // Mostrar de inicio a fin
    public String mostrarAdelante() {
        if (inicio == null) return "Lista doble vacía.";

        StringBuilder sb = new StringBuilder();
        Nodo aux = inicio;

        while (aux != null) {
            sb.append(aux.dato.toString()).append("\n");
            aux = aux.sig;
        }

        return sb.toString();
    }

    // Mostrar de fin a inicio
    public String mostrarAtras() {
        if (fin == null) return "Lista doble vacía.";

        StringBuilder sb = new StringBuilder();
        Nodo aux = fin;

        while (aux != null) {
            sb.append(aux.dato.toString()).append("\n");
            aux = aux.ant;
        }

        return sb.toString();
    }

    // Buscar persona por nombre
    public Persona buscar(String nombre) {
        Nodo aux = inicio;
        while (aux != null) {
            if (aux.dato.getNombre().equalsIgnoreCase(nombre)) {
                return aux.dato;
            }
            aux = aux.sig;
        }
        return null;
    }

    // Eliminar por nombre
    public boolean eliminar(String nombre) {
        Nodo aux = inicio;

        while (aux != null) {
            if (aux.dato.getNombre().equalsIgnoreCase(nombre)) {

                if (aux == inicio && aux == fin) { 
                    inicio = null;
                    fin = null;
                } 
                else if (aux == inicio) { 
                    inicio = inicio.sig;
                    inicio.ant = null;
                }
                else if (aux == fin) { 
                    fin = fin.ant;
                    fin.sig = null;
                }
                else { 
                    aux.ant.sig = aux.sig;
                    aux.sig.ant = aux.ant;
                }

                return true;
            }
            aux = aux.sig;
        }

        return false;
    }
}
