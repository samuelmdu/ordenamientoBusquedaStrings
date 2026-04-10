import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {

    private static final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws Exception {

        boolean arrayStringOrdenado = false;

        System.out.println("Ingrese el tamaño de la lista de palabras:");
        int tamannoArray = 0;
        try {
            tamannoArray = Integer.parseInt(reader.readLine());
        } catch (NumberFormatException e) {
            System.out.println("Error: ingrese un número válido");
        }

        String[] arrayStrings = new String[tamannoArray];

        System.out.println("Ingrese la palabra a insertar: (Enter después de cada palabra ingresada)");

        for (int i = 0; i < tamannoArray; i++) {
            arrayStrings[i] = reader.readLine();
        }

        byte opc = 0;

        do {

            System.out.println("--- MENU ---");
            System.out.println("Ingrese la opción para ordenar la lista de palabras");
            System.out.println("1. Selección");
            System.out.println("2. Inserción");
            System.out.println("3. Burbuja");
            System.out.println("4. Mezcla");
            System.out.println("5. Rápido");
            System.out.println("6. Ver array");
            System.out.println("7. Realizar busqueda binaria");
            System.out.println("0. Salir");

            // Se inicializa opc en 0 para evitar valores residuales.
            opc = 0;
            try {
                opc = Byte.parseByte(reader.readLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: ingrese un número válido");
            }

            switch (opc) {

                case 1:
                    arrayStrings = ordenamientoSeleccion(arrayStrings);
                    arrayStringOrdenado = true;
                    break;

                case 2:
                    arrayStrings = ordenamientoInsercion(arrayStrings);
                    arrayStringOrdenado = true;
                    break;

                case 3:
                    arrayStrings = ordenamientoBurbuja(arrayStrings);
                    arrayStringOrdenado = true;
                    break;

                case 4:
                    // No logré comprenderlo lo suficiente para implementarlo sin copiarlo o ai.
                    break;

                case 5:
                    // No logré comprenderlo lo suficiente para implementarlo sin copiarlo o ai.
                    break;

                case 6:
                    System.out.println(Arrays.toString(arrayStrings));
                    break;

                case 7:
                    // Solo se permite buscar si el array ya fue ordenado, ya que la búsqueda binaria lo requiere.
                    if (arrayStringOrdenado) {
                        System.out.println("\nIngrese la palabra a buscar: ");
                        String palabraBuscar = reader.readLine();
                        String palabraEncontrada = busquedaBinaria(arrayStrings, palabraBuscar);
                        System.out.println(palabraEncontrada);
                    } else {
                        System.out.println("Error: primero se debe ordenar el array");
                    }
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Error: la opción ingresada no es valida");
                    break;
            }

        } while (opc != 0);
    }

    private static String[] ordenamientoSeleccion(String[] palabras) {
        // Complejidad O(n²) -> por cada elemento i, se busca el mínimo en el resto del array con j.
        int n = palabras.length;
        int minimo;
        String temp;

        for (int i = 0; i < n - 1; i++) {
            minimo = i; // Se tom que el elemento actual es el mínimo.

            // Se recorre el resto del array buscando un elemento menor al mínimo actual.
            for (int j = i + 1; j < n; j++) {
                if (palabras[j].compareTo(palabras[minimo]) < 0) {
                    minimo = j; // Se actualiza el índice del mínimo encontrado.
                }
            }

            // Se intercambia el elemento actual con el mínimo encontrado.
            temp = palabras[i];
            palabras[i] = palabras[minimo];
            palabras[minimo] = temp;
        }
        System.out.println("Array ordenado exitosamente");
        return palabras;
    }

    private static String[] ordenamientoInsercion(String[] palabras) {
        // Complejidad O(n²) -> por cada elemento se busca su posición correcta en el array ya ordenado.
        int n = palabras.length;
        String[] nuevo = new String[n];
        int posicion = 0;
        int insertados = 0;

        for (int i = 0; i < n; i++) {
            // El primer elemento se inserta directamente ya que no hay con quién comparar.
            if (i == 0) {
                nuevo[i] = palabras[i];
                insertados++;
                continue;
            }

            // Se busca la posición correcta comparando con los elementos ya insertados.
            for (int j = 0; j <= insertados; j++) {
                if (palabras[i].compareTo(nuevo[j]) <= 0) {
                    posicion = j; // Se encontró dónde insertar el elemento.
                    break;
                }
                posicion = insertados; // Si es mayor a todos, se inserta al final.
            }

            // Se desplazan los elementos a la derecha para abrir espacio en la posición encontrada.
            for (int k = n - 1; k > posicion; k--) nuevo[k] = nuevo[k - 1];
            nuevo[posicion] = palabras[i];
            posicion = 0;
            insertados++;
        }
        System.out.println("Array ordenado exitosamente");
        return nuevo;
    }

    private static String[] ordenamientoBurbuja(String[] palabras) {
        // Complejidad O(n²) -> compara pares empujando el mayor al final en cada pasada.
        int n = palabras.length;
        String temp;
        boolean desordenado;

        for (int i = 0; i < n; i++) {
            desordenado = false;

            // En cada iteración, el elemento más grande pasa l final.
            for (int j = 0; j < n - 1 - i; j++) {
                if (palabras[j].compareTo(palabras[j + 1]) > 0) {
                    temp = palabras[j];
                    palabras[j] = palabras[j + 1];
                    palabras[j + 1] = temp;
                    desordenado = true;
                }
            }
            // si no hubo intercambios, el array ya está ordenado.
            if (!desordenado) break;
        }
        System.out.println("Array ordenado exitosamente");
        return palabras;
    }

    public static String busquedaBinaria(String[] palabras, String buscar) {
        // Complejidad O(log n) -> en cada iteración descarta la mitad del array restante.
        int izquierdo = 0;
        int derecho = palabras.length - 1;
        int pivote = (izquierdo + derecho) / 2; // Se empieza comparando desde el centro.

        while (palabras[pivote].compareTo(buscar) != 0) {
            // Si el pivote es menor que la palabra buscada, se descarta la mitad izquierda, y viceversa.
            if (palabras[pivote].compareTo(buscar) < 0) izquierdo = pivote + 1;
            else derecho = pivote - 1;
            if (izquierdo > derecho) return "Error: dato no encontrado"; // Los índices se cruzaron, no existe.
            pivote = (izquierdo + derecho) / 2;
        }
        return "Palabra encontrada: " + palabras[pivote];
    }
}