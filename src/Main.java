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

        // Se llena el array con las palabras ingresadas por el usuario.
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

            // Se inicializa opc en 0 para evitar valores residuales, y se parsea la entrada del usuario.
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
                    arrayStrings = ordenamientoMezcla(arrayStrings);
                    arrayStringOrdenado = true;
                    break;

                case 5:
                    ordenamientoRapido(arrayStrings, 0, arrayStrings.length - 1);
                    arrayStringOrdenado = true;
                    System.out.println("Array ordenado exitosamente");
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
            minimo = i; // Se asume que el elemento actual es el mínimo.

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
                if (nuevo[j] == null || palabras[i].compareTo(nuevo[j]) <= 0) {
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
        // Complejidad O(n²) -> compara pares adyacentes empujando el mayor al final en cada pasada.
        int n = palabras.length;
        String temp;
        boolean desordenado;

        for (int i = 0; i < n; i++) {
            desordenado = false;

            // En cada pasada, el elemento más grande "burbujea" hacia el final.
            // Con n-1-i se evita comparar los elementos ya ordenados al final.
            for (int j = 0; j < n - 1 - i; j++) {
                if (palabras[j].compareTo(palabras[j + 1]) > 0) {
                    temp = palabras[j];
                    palabras[j] = palabras[j + 1];
                    palabras[j + 1] = temp;
                    desordenado = true;
                }
            }
            // Optimización: si no hubo intercambios, el array ya está ordenado.
            if (!desordenado) break;
        }
        System.out.println("Array ordenado exitosamente");
        return palabras;
    }

    private static String[] ordenamientoMezcla(String[] palabras) {
        // Complejidad O(n log n) -> divide el array a la mitad recursivamente hasta tener subarreglos de 1 elemento.
        if (palabras.length <= 1) return palabras;

        int medio = palabras.length / 2;

        // Se crean los subarreglos izquierdo y derecho, y se ordenan recursivamente.
        String[] izquierda = Arrays.copyOfRange(palabras, 0, medio);
        String[] derecha = Arrays.copyOfRange(palabras, medio, palabras.length);

        izquierda = ordenamientoMezcla(izquierda);
        derecha = ordenamientoMezcla(derecha);

        // Una vez ordenadas ambas mitades se fusionan en un solo array ordenado.
        return mezclar(izquierda, derecha);
    }

    private static String[] mezclar(String[] izquierda, String[] derecha) {
        String[] resultado = new String[izquierda.length + derecha.length];
        int i = 0, j = 0, k = 0;

        // Se comparan los elementos de ambas mitades y se insertan en orden en el array resultado.
        while (i < izquierda.length && j < derecha.length) {
            if (izquierda[i].compareTo(derecha[j]) <= 0) {
                resultado[k++] = izquierda[i++];
            } else {
                resultado[k++] = derecha[j++];
            }
        }

        // Se copian los elementos restantes de la mitad que no se agotó.
        while (i < izquierda.length) resultado[k++] = izquierda[i++];
        while (j < derecha.length) resultado[k++] = derecha[j++];
        System.out.println("Array ordenado exitosamente");
        return resultado;
    }

    private static void ordenamientoRapido(String[] palabras, int inicio, int fin) {
        // Complejidad O(n log n) promedio -> divide el array en base a un pivote y ordena cada parte recursivamente.
        if (inicio < fin) {
            // Se obtiene el índice del pivote ya ubicado en su posición correcta.
            int indicePivote = partir(palabras, inicio, fin);

            // Se ordena la mitad izquierda (menores al pivote) y la derecha (mayores al pivote).
            ordenamientoRapido(palabras, inicio, indicePivote - 1);
            ordenamientoRapido(palabras, indicePivote + 1, fin);
        }
    }

    private static int partir(String[] palabras, int inicio, int fin) {
        // Se toma el último elemento como pivote de referencia.
        String pivote = palabras[fin];
        int i = inicio - 1; // i apunta al último elemento menor al pivote encontrado.

        // Se recorre el subarreglo moviendo los elementos menores al pivote hacia la izquierda.
        for (int j = inicio; j < fin; j++) {
            if (palabras[j].compareTo(pivote) <= 0) {
                i++;
                String temp = palabras[i];
                palabras[i] = palabras[j];
                palabras[j] = temp;
            }
        }

        // Se coloca el pivote en su posición correcta, entre menores y mayores.
        String temp = palabras[i + 1];
        palabras[i + 1] = palabras[fin];
        palabras[fin] = temp;

        return i + 1; // Se retorna el índice donde quedó el pivote.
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
