public class Matriz {
    private int filas;
    private int columnas;
    private int f;
    private int c;
    private Persona[][] matriz;

    public Matriz() {}

    public Matriz(int filas, int columnas) {
        this.filas = filas;
        this.columnas = columnas;
        this.f = 0;
        this.c = 0;
        this.matriz = new Persona[filas][columnas];
    }

    // Getters / Setters
    public int getFilas() { return filas; }
    public int getColumnas() { return columnas; }
    public Persona[][] getMatriz() { return matriz; }

    public void setFilas(int filas) { this.filas = filas; }
    public void setColumnas(int columnas) { this.columnas = columnas; }
    public void setMatriz(Persona[][] matriz) { this.matriz = matriz; }

    public boolean matrizVacia() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (matriz[i][j] != null) return false;
            }
        }
        return true;
    }

    public boolean matrizLlena() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (matriz[i][j] == null) return false;
            }
        }
        return true;
    }

    public void agregar(Persona p) {
        if (matrizLlena()) {
            System.out.println("La matriz está llena. No se puede agregar más.");
            return;
        }
        matriz[f][c] = p;
        c++;
        if (c == columnas) {
            c = 0;
            f++;
        }
    }

    public void mostrarMatriz() {
        if (matrizVacia()) {
            System.out.println("La matriz está vacía.");
            return;
        }
        System.out.println("Contenido de la matriz:");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (matriz[i][j] != null) {
                    System.out.print("[" + matriz[i][j].toString() + "] ");
                } else {
                    System.out.print("[ Vacío ] ");
                }
            }
            System.out.println();
        }
    }

    public int buscarPersona(String nombre) {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (matriz[i][j] != null && matriz[i][j].getNombre().equalsIgnoreCase(nombre)) {
                    return i * columnas + j;
                }
            }
        }
        return -1;
    }

    public void eliminar(int posicion) {
        if (posicion == -1) {
            System.out.println("No se puede eliminar, persona no encontrada.");
            return;
        }
        int fila = posicion / columnas;
        int columna = posicion % columnas;
        matriz[fila][columna] = null;
        System.out.println("Persona eliminada de la matriz (posición " + posicion + ").");
    }

    public void eliminar(String nombre) {
        int pos = buscarPersona(nombre);
        eliminar(pos);
    }

    public boolean matrizCuadrada() {
        return filas == columnas;
    }

    // Diagonal principal: (i,i)
    public void mostrarDiagonalPrincipal() {
        if (!matrizCuadrada()) {
            System.out.println("La matriz no es cuadrada; no existe diagonal principal completa.");
            return;
        }
        double sumaAltura = 0;
        double sumaPeso = 0;
        int contador = 0;

        System.out.println("Elementos en la diagonal principal:");
        for (int i = 0; i < filas; i++) {
            Persona p = matriz[i][i];
            if (p != null) {
                System.out.println(" - " + p.toString());
                sumaAltura += p.getAltura();
                sumaPeso += p.getPeso();
                contador++;
            }
        }

        if (contador > 0) {
            System.out.printf("Promedio altura (diagonal principal): %.2f m%n", sumaAltura / contador);
            System.out.printf("Promedio peso   (diagonal principal): %.2f kg%n", sumaPeso / contador);
        } else {
            System.out.println("La diagonal principal está vacía.");
        }
    }

    // Diagonal secundaria: (i, columnas - 1 - i)
    public void mostrarDiagonalSecundaria() {
        if (!matrizCuadrada()) {
            System.out.println("La matriz no es cuadrada; no existe diagonal secundaria completa.");
            return;
        }
        double sumaAltura = 0;
        double sumaPeso = 0;
        int contador = 0;

        System.out.println("Elementos en la diagonal secundaria:");
        for (int i = 0; i < filas; i++) {
            int j = columnas - 1 - i;
            Persona p = matriz[i][j];
            if (p != null) {
                System.out.println(" - " + p.toString());
                sumaAltura += p.getAltura();
                sumaPeso += p.getPeso();
                contador++;
            }
        }

        if (contador > 0) {
            System.out.printf("Promedio altura (diagonal secundaria): %.2f m%n", sumaAltura / contador);
            System.out.printf("Promedio peso   (diagonal secundaria): %.2f kg%n", sumaPeso / contador);
        } else {
            System.out.println("La diagonal secundaria está vacía.");
        }
    }
}