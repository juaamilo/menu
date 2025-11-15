import java.util.Scanner;

public class TrabajoMenu {

    private Matriz matrizActual;
    private Vectores vector;
    private ListaSimple lista;
    private Pila pila;
    private Scanner scanner = new Scanner(System.in);
    private int opcionMenu;
    private int opcion;

    static ListaDoble listaDoble = new ListaDoble();

    public TrabajoMenu() {
        lista = new ListaSimple();
        pila = new Pila();
    }

    public void mostrarMenu() {
        do {
            System.out.println("\n===== MENÚ DE ESTRUCTURAS DE DATOS =====");
            System.out.println("1) Vector");
            System.out.println("2) Matriz");
            System.out.println("3) Lista Simple");
            System.out.println("4) Pila");
            System.out.println("5) Lista doble");
            System.out.println("6) Salir");
            System.out.print("Seleccione una opción: ");
            opcionMenu = scanner.nextInt();

            switch (opcionMenu) {
                case 1 -> mostrarVector();
                case 2 -> mostrarMatriz();
                case 3 -> mostrarLista();
                case 4 -> mostrarPila();
                case 5 -> menuListaDoble();
                case 6 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcionMenu != 6);
    }

    // VECTOR
    public void mostrarVector() {
        System.out.print("Ingrese el tamaño del vector: ");
        int max = scanner.nextInt();
        vector = new Vectores(max);

        do {
            mostrarOpciones("vector");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> {
                    if (!vector.vectorLleno()) {
                        Persona p = crearPersona();
                        vector.agregarPersona(p);
                    } else {
                        System.out.println("El vector está lleno.");
                    }
                }
                case 2 -> vector.mostrarVector();
                case 3 -> {
                    if (!vector.vectorVacio()) {
                        System.out.print("Ingrese el nombre a eliminar: ");
                        String nombre = scanner.next();
                        int pos = vector.buscarPersona(nombre);
                        vector.eliminarPersona(pos);
                    } else {
                        System.out.println("El vector está vacío.");
                    }
                }
                case 4 -> {
                    if (!vector.vectorVacio()) {
                        System.out.print("Ingrese el nombre a buscar: ");
                        String nombre = scanner.next();
                        int pos = vector.buscarPersona(nombre);
                        if (pos != -1) System.out.println("Persona encontrada en posición " + pos);
                        else System.out.println("Persona no encontrada.");
                    } else {
                        System.out.println("El vector está vacío.");
                    }
                }
                case 5 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción no válida.");
            }

        } while (opcion != 5);
    }

    // MATRIZ
    public void mostrarMatriz() {
        System.out.print("Ingrese el número de filas: ");
        int filas = scanner.nextInt();
        System.out.print("Ingrese el número de columnas: ");
        int columnas = scanner.nextInt();

        matrizActual = new Matriz(filas, columnas);

        do {
            mostrarOpciones("matriz");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> {
                    if (!matrizActual.matrizLlena()) {
                        Persona p = crearPersona();
                        matrizActual.agregar(p);
                    } else {
                        System.out.println("La matriz está llena.");
                    }
                }
                case 2 -> matrizActual.mostrarMatriz();
                case 3 -> {
                    if (!matrizActual.matrizVacia()) {
                        System.out.print("Ingrese el nombre a eliminar: ");
                        String nombre = scanner.next();
                        matrizActual.eliminar(nombre);
                    } else {
                        System.out.println("La matriz está vacía.");
                    }
                }
                case 4 -> {
                    if (!matrizActual.matrizVacia()) {
                        System.out.print("Ingrese el nombre a buscar: ");
                        String nombre = scanner.next();
                        int pos = matrizActual.buscarPersona(nombre);
                        if (pos != -1) System.out.println("Persona encontrada en posición " + pos);
                        else System.out.println("Persona no encontrada.");
                    } else {
                        System.out.println("La matriz está vacía.");
                    }
                }
                case 5 -> matrizActual.mostrarDiagonalPrincipal();
                case 6 -> matrizActual.mostrarDiagonalSecundaria();
                case 7 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción no válida.");
            }

        } while (opcion != 7);
    }

    // LISTA SIMPLE
    public void mostrarLista() {
        do {
            mostrarOpciones("lista");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> {
                    Persona p = crearPersona();
                    lista.agregarAlInicio(p);
                }
                case 2 -> lista.mostrarLista();
                case 3 -> {
                    if (!lista.listaVacia()) {
                        System.out.print("Ingrese el nombre a eliminar: ");
                        String nombre = scanner.next();
                        lista.eliminarDelInicio(nombre);
                    } else {
                        System.out.println("La lista está vacía.");
                    }
                }
                case 4 -> {
                    if (!lista.listaVacia()) {
                        System.out.print("Ingrese el nombre a buscar: ");
                        String nombre = scanner.next();
                        lista.buscarPersona(nombre);
                    } else {
                        System.out.println("La lista está vacía.");
                    }
                }
                case 5 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción no válida.");
            }

        } while (opcion != 5);
    }

    // PILA
    public void mostrarPila() {
        do {
            mostrarOpciones("pila");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> {
                    Persona p = crearPersona();
                    pila.push(p);
                }
                case 2 -> pila.mostrarPila();
                case 3 -> {
                    if (!pila.pilaVacia()) pila.pop();
                    else System.out.println("La pila está vacía.");
                }
                case 4 -> {
                    if (!pila.pilaVacia()) {
                        System.out.print("Ingrese el nombre a buscar: ");
                        String nombre = scanner.next();
                        pila.buscarEnPila(nombre);
                    } else {
                        System.out.println("La pila está vacía.");
                    }
                }
                case 5 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción no válida.");
            }

        } while (opcion != 5);
    }

    // OPCIONES GENERALES
    private void mostrarOpciones(String tipo) {
        System.out.println("\n===== MENÚ DE " + tipo.toUpperCase() + " =====");
        System.out.println("1) Agregar persona");
        System.out.println("2) Mostrar personas");
        System.out.println("3) Eliminar persona");
        System.out.println("4) Buscar persona");

        if ("matriz".equalsIgnoreCase(tipo) && matrizActual != null && matrizActual.matrizCuadrada()) {
            System.out.println("5) Mostrar diagonal principal");
            System.out.println("6) Mostrar diagonal secundaria");
            System.out.println("7) Salir");
        } else {
            System.out.println("5) Salir");
        }
        System.out.print("Seleccione una opción: ");
    }

    // CREA PERSONA PARA TODAS LAS ESTRUCTURAS
    private Persona crearPersona() {
        System.out.print("Ingrese el nombre: ");
        String nombre = scanner.next();
        System.out.print("Ingrese el apellido: ");
        String apellido = scanner.next();
        System.out.print("Ingrese el peso (kg): ");
        double peso = scanner.nextDouble();
        System.out.print("Ingrese la altura (m): ");
        double altura = scanner.nextDouble();
        return new Persona(nombre, apellido, peso, altura);
    }

    // LISTA DOBLE — usando el MISMO Scanner
    public void menuListaDoble() {
        int op;

        do {
            System.out.println("\n=== MENÚ LISTA DOBLE ===");
            System.out.println("1. Agregar persona");
            System.out.println("2. Mostrar adelante");
            System.out.println("3. Mostrar atrás");
            System.out.println("4. Buscar persona");
            System.out.println("5. Eliminar persona");
            System.out.println("6. Volver al menú principal");
            System.out.print("Opción: ");
            op = scanner.nextInt();

            switch (op) {
                case 1 -> {
                    Persona p = crearPersona();
                    listaDoble.agregar(p);
                }
                case 2 -> System.out.println(listaDoble.mostrarAdelante());
                case 3 -> System.out.println(listaDoble.mostrarAtras());
                case 4 -> {
                    System.out.print("Nombre a buscar: ");
                    String b = scanner.next();
                    Persona p = listaDoble.buscar(b);
                    System.out.println(p != null ? p : "No encontrado.");
                }
                case 5 -> {
                    System.out.print("Nombre a eliminar: ");
                    String e = scanner.next();
                    System.out.println(listaDoble.eliminar(e) ? "Eliminado." : "No existe.");
                }
                case 6 -> System.out.println("Volviendo...");
                default -> System.out.println("Opción inválida.");
            }

        } while (op != 6);
    }

    public static void main(String[] args) {
        new TrabajoMenu().mostrarMenu();
    }
}
