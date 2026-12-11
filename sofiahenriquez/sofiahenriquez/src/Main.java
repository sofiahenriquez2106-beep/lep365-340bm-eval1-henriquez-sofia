import java.util.Scanner;

public class Main {

    private static final int CAPACIDAD_MAXIMA = 50;
    private static final MaterialBiblioteca[] materiales = new MaterialBiblioteca[CAPACIDAD_MAXIMA];
    private static int cantidadMateriales = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero(scanner, "Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    registrarMaterial(scanner);
                    break;
                case 2:
                    listarMateriales();
                    break;
                case 3:
                    buscarMaterial(scanner);
                    break;
                case 4:
                    actualizarMaterial(scanner);
                    break;
                case 5:
                    eliminarMaterial(scanner);
                    break;
                case 6:
                    prestarMaterial(scanner);
                    break;
                case 7:
                    devolverMaterial(scanner);
                    break;
                case 0:
                    System.out.println("Saliendo del programa. ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
                    break;
            }
        } while (opcion != 0);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n=== SISTEMA DE GESTIÓN DE BIBLIOTECA ===");
        System.out.println("1. Registrar material (Libro / Revista)");
        System.out.println("2. Listar materiales");
        System.out.println("3. Buscar material por código");
        System.out.println("4. Actualizar material");
        System.out.println("5. Eliminar material");
        System.out.println("6. Prestar material");
        System.out.println("7. Devolver material");
        System.out.println("0. Salir");
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida: debe ingresar un número entero.");
            }
        }
    }


    private static int leerEnteroPositivo(Scanner scanner, String mensaje) {
        while (true) {
            int valor = leerEntero(scanner, mensaje);
            if (valor > 0) {
                return valor;
            }
            System.out.println("El valor debe ser mayor que cero.");
        }
    }

    private static String leerTextoNoVacio(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("El campo no puede estar vacío.");
        }
    }

    private static int buscarIndicePorCodigo(String codigo) {
        for (int i = 0; i < cantidadMateriales; i++) {
            if (materiales[i].getCodigo().equalsIgnoreCase(codigo)) {
                return i;
            }
        }
        return -1;
    }

    private static void registrarMaterial(Scanner scanner) {
        if (cantidadMateriales >= CAPACIDAD_MAXIMA) {
            System.out.println("Error: se ha alcanzado la capacidad máxima de materiales (" + CAPACIDAD_MAXIMA + ").");
            return;
        }

        System.out.println("\nTipo de material a registrar:");
        System.out.println("1. Libro");
        System.out.println("2. Revista");
        int tipo = leerEntero(scanner, "Elija tipo (1 o 2): ");

        if (tipo != 1 && tipo != 2) {
            System.out.println("Tipo de material no válido. Registro cancelado.");
            return;
        }

        String codigo = leerTextoNoVacio(scanner, "Ingrese el código: ");
        if (buscarIndicePorCodigo(codigo) != -1) {
            System.out.println("Error: ya existe un material registrado con el código '" + codigo + "'.");
            return;
        }

        String titulo = leerTextoNoVacio(scanner, "Ingrese el título: ");

        int anio = leerEnteroPositivo(scanner, "Ingrese el año de publicación: ");

        if (tipo == 1) {
            String autor = leerTextoNoVacio(scanner, "Ingrese el autor: ");
            materiales[cantidadMateriales] = new Libro(codigo, titulo, anio, autor);
        } else {

            String periodicidad = leerTextoNoVacio(scanner, "Ingrese la periodicidad: ");
            int edicion = leerEnteroPositivo(scanner, "Ingrese el número de edición: ");
            materiales[cantidadMateriales] = new Revista(codigo, titulo, anio, periodicidad, edicion);
        }

        cantidadMateriales++;
        System.out.printf("Material registrado con éxito. Total registrados: %d%n", cantidadMateriales);
    }

    private static void listarMateriales() {
        System.out.println("\n--- LISTADO DE MATERIALES ---");
        if (cantidadMateriales == 0) {
            System.out.println("No hay materiales registrados en el sistema.");
            return;
        }

        for (int i = 0; i < cantidadMateriales; i++) {
            System.out.printf("%d. ", i + 1);
            materiales[i].mostrarResumen();
        }
        System.out.printf("Total de materiales: %d%n", cantidadMateriales);
    }

    private static void buscarMaterial(Scanner scanner) {
        if (cantidadMateriales == 0) {
            System.out.println("No hay materiales registrados para buscar.");
            return;
        }

        String codigo = leerTextoNoVacio(scanner, "Ingrese el código a buscar: ");
        int indice = buscarIndicePorCodigo(codigo);

        if (indice == -1) {
            System.out.println("No se encontró ningún material con el código '" + codigo + "'.");
        } else {
            System.out.println("Material encontrado:");
            materiales[indice].mostrarResumen();
        }
    }

    private static void actualizarMaterial(Scanner scanner) {
        if (cantidadMateriales == 0) {
            System.out.println("No hay materiales registrados para actualizar.");
            return;
        }

        String codigo = leerTextoNoVacio(scanner, "Ingrese el código del material a actualizar: ");
        int indice = buscarIndicePorCodigo(codigo);

        if (indice == -1) {
            System.out.println("No se encontró ningún material con el código '" + codigo + "'.");
            return;
        }

        MaterialBiblioteca actual = materiales[indice];
        String nuevoTitulo = leerTextoNoVacio(scanner, "Ingrese el nuevo título: ");

        int nuevoAnio = leerEnteroPositivo(scanner, "Ingrese el nuevo año de publicación: ");

        actual.setTitulo(nuevoTitulo);
        actual.setAnioPublicacion(nuevoAnio);

        if (actual instanceof Libro) {
            Libro libro = (Libro) actual;
            String nuevoAutor = leerTextoNoVacio(scanner, "Ingrese el nuevo autor: ");
            libro.setAutor(nuevoAutor);
        } else if (actual instanceof Revista) {
            Revista revista = (Revista) actual;

            String nuevaPeriodicidad = leerTextoNoVacio(scanner, "Ingrese la nueva periodicidad: ");
            int nuevaEdicion = leerEnteroPositivo(scanner, "Ingrese el nuevo número de edición: ");
            revista.setPeriodicidad(nuevaPeriodicidad);
            revista.setNumeroEdicion(nuevaEdicion);
        }

        System.out.println("Material actualizado correctamente:");
        actual.mostrarResumen();
    }

    private static void eliminarMaterial(Scanner scanner) {
        if (cantidadMateriales == 0) {
            System.out.println("No hay materiales registrados para eliminar.");
            return;
        }

        String codigo = leerTextoNoVacio(scanner, "Ingrese el código del material a eliminar: ");
        int indice = buscarIndicePorCodigo(codigo);

        if (indice == -1) {
            System.out.println("No se encontró ningún material con el código '" + codigo + "'.");
            return;
        }

        String confirmacion;
        while (true) {
            System.out.print("¿Está seguro de eliminar el material con código '" + codigo + "'? (s/n): ");
            confirmacion = scanner.nextLine().trim().toLowerCase();
            if (confirmacion.equals("s") || confirmacion.equals("n")) {
                break;
            }
            System.out.println("Responda únicamente 's' o 'n'.");
        }

        if (!confirmacion.equals("s")) {
            System.out.println("Eliminación cancelada.");
            return;
        }

        for (int i = indice; i < cantidadMateriales - 1; i++) {
            materiales[i] = materiales[i + 1];
        }
        materiales[cantidadMateriales - 1] = null;
        cantidadMateriales--;

        System.out.printf("Material eliminado. Cantidad actual de materiales: %d%n", cantidadMateriales);
    }

    private static void prestarMaterial(Scanner scanner) {
        if (cantidadMateriales == 0) {
            System.out.println("No hay materiales registrados para prestar.");
            return;
        }

        String codigo = leerTextoNoVacio(scanner, "Ingrese el código del material a prestar: ");
        int indice = buscarIndicePorCodigo(codigo);

        if (indice == -1) {
            System.out.println("No se encontró ningún material con el código '" + codigo + "'.");
            return;
        }

        MaterialBiblioteca material = materiales[indice];
        if (material instanceof Prestable) {
            Prestable prestable = (Prestable) material;
            if (material instanceof Revista) {
                prestable.prestar();
            } else if (prestable.prestar()) {
                System.out.println("Préstamo realizado con éxito para el código '" + codigo + "'.");
            } else {
                System.out.println("Préstamo rechazado: el libro con código '" + codigo + "' ya se encuentra prestado.");
            }
        } else {
            System.out.println("no es prestable");
        }
    }

    private static void devolverMaterial(Scanner scanner) {
        if (cantidadMateriales == 0) {
            System.out.println("No hay materiales registrados para devolver.");
            return;
        }

        String codigo = leerTextoNoVacio(scanner, "Ingrese el código del material a devolver: ");
        int indice = buscarIndicePorCodigo(codigo);

        if (indice == -1) {
            System.out.println("No se encontró ningún material con el código '" + codigo + "'.");
            return;
        }

        MaterialBiblioteca material = materiales[indice];
        if (material instanceof Prestable) {
            Prestable prestable = (Prestable) material;
            if (material instanceof Revista) {
                prestable.devolver();
            } else if (prestable.devolver()) {
                System.out.println("Devolución registrada con éxito para el código '" + codigo + "'.");
            } else {
                System.out.println("El libro con código '" + codigo + "' ya estaba disponible.");
            }
        } else {
            System.out.println("no es prestable");
        }
    }
}

