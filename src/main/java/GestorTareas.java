import java.util.ArrayList;
import java.util.Scanner;

/**
 * La clase {@code GestorTareas} es la clase principal que gestiona
 * todas las operaciones relacionadas con las tareas en el sistema SmartTask.
 * 
 * Proporciona funcionalidades para agregar, listar y eliminar tareas,
 * así como manejar la interacción con el usuario a través de un menú
 * interactivo en línea de comandos.
 * 
 * Esta clase utiliza un {@link ArrayList} para almacenar dinámicamente
 * las tareas y un {@link Scanner} para leer la entrada del usuario.
 * 
 * 
 * @author Thomas Rojas
 * @version 1.0
 * @see Tarea
 * @see TareaNormal
 * @see TareaUrgente
 */
public class GestorTareas {

    /**
     * Lista de tareas gestionadas por el sistema.
     * Almacena dinamicamente todas las tareas agregadas al gestor.
     */
    private static ArrayList<Tarea> tareas;
    
    /**
     * Scanner para leer la entrada del usuario desde la consola.
     */
    private static Scanner scanner;

    /**
     * Constructor que inicializa el gestor de tareas.
     * 
     * Crea una nueva lista de tareas vacía e inicializa el scanner
     * para leer la entrada del usuario desde la consola.
     */
    public GestorTareas() {
        tareas = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    /**
     * Agrega una nueva tarea a la lista de tareas del gestor.
     * 
     * @param tarea La tarea a agregar. No debe ser nula.
     */
    public void agregarTarea(Tarea tarea) {
        tareas.add(tarea);
        System.out.println("Tarea '" + tarea.getTitulo() + "' agregada correctamente.\n");
    }

    /**
     * Lista todas las tareas registradas en el sistema.
     * 
     * Muestra el identificador, título y tipo de cada tarea.
     * Si no hay tareas registradas, muestra un mensaje informativo.
     */
    public void listarTareas() {
        System.out.println("\n========== LISTA DE TAREAS ==========");
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas registradas.\n");
            return;
        }

        for (int i = 0; i < tareas.size(); i++) {
            Tarea t = tareas.get(i);
            System.out.println("\n[ID: " + t.getId() + "] " + t.getTitulo());
            System.out.println("    Tipo: " + t.getClass().getSimpleName());
        }
        System.out.println("\n===================================\n");
    }

    /**
     * Elimina una tarea del sistema basándose en su identificador.
     * 
     * @param id El identificador de la tarea a eliminar.
     * @return true si la tarea fue eliminada exitosamente, false en caso contrario.
     */
    public boolean eliminarTarea(int id) {
        for (int i = 0; i < tareas.size(); i++) {
            if (tareas.get(i).getId() == id) {
                tareas.remove(i);
                return true;
            }
        }
        return false;
    }

    /**
     * Elimina una tarea del sistema solicitando el ID al usuario.
     * 
     * Solicita al usuario que ingrese el ID de la tarea a eliminar,
     * muestra un mensaje de confirmación y elimina la tarea si es encontrada.
     * Si el ID no existe, muestra un mensaje de error.
     */
    public void eliminarTareaInteractiva() {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas para eliminar.\n");
            return;
        }

        listarTareas();
        System.out.print("Ingrese el ID de la tarea a eliminar: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Limpiar el buffer

        if (eliminarTarea(id)) {
            System.out.println("Tarea eliminada correctamente.\n");
        } else {
            System.out.println("ID de tarea inválido.\n");
        }
    }

    /**
     * Obtiene el número total de tareas registradas.
     * 
     * @return La cantidad de tareas en el sistema.
     */
    public int obtenerCantidadTareas() {
        return tareas.size();
    }

    /**
     * Obtiene una tarea específica por su ID.
     * 
     * @param id El identificador de la tarea a obtener.
     * @return La tarea si existe, null en caso contrario.
     */
    public Tarea obtenerTareaPorId(int id) {
        for (Tarea t : tareas) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    /**
     * Limpia todas las tareas del gestor. Útil para pruebas.
     */
    public void limpiarTareas() {
        tareas.clear();
    }

    /**
     * Muestra el menú principal del gestor de tareas.
     * 
     * Presenta las opciones disponibles al usuario:
     * 1. Agregar tarea normal
     * 2. Agregar tarea urgente
     * 3. Listar todas las tareas
     * 4. Eliminar tarea por ID
     * 5. Salir del programa
     */
    private void mostrarMenu() {
        System.out.println("========== GESTOR DE TAREAS ==========");
        System.out.println("1. Agregar tarea normal");
        System.out.println("2. Agregar tarea urgente");
        System.out.println("3. Listar todas las tareas");
        System.out.println("4. Eliminar tarea por ID");
        System.out.println("5. Salir");
        System.out.println("=====================================");
        System.out.print("Selecciona una opción: ");
    }

    /**
     * Ejecuta el bucle principal de la aplicación.
     * 
     * Muestra el menú de opciones, lee la entrada del usuario y ejecuta
     * la acción correspondiente hasta que el usuario solicite salir
     * seleccionando la opción 5.
     */
    public void ejecutar() {
        boolean salir = false;

        while (!salir) {
            mostrarMenu();


            if (!scanner.hasNextInt()) {
                System.out.println("Error: Debes ingresar un número válido.\n");
                scanner.nextLine(); 
                continue; 
            }
            int opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer

            switch (opcion) {
                case 1:
                    agregarTareaNormal();
                    break;
                case 2:
                    agregarTareaUrgente();
                    break;
                case 3:
                    listarTareas();
                    break;
                case 4:
                    eliminarTareaInteractiva();
                    break;
                case 5:
                    salir = true;
                    System.out.println("\n¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Por favor, intenta de nuevo.\n");
            }
        }

        scanner.close();
    }

    /**
     * Solicita al usuario que ingrese el título y crea una nueva tarea normal.
     * 
     * Lee el título de la consola y agrega una instancia de {@link TareaNormal}
     * a la lista de tareas del gestor.
     */
    private void agregarTareaNormal() {
        System.out.print("\nIngrese el título de la tarea: ");
        String titulo = scanner.nextLine();

        TareaNormal tarea = new TareaNormal(titulo);
        agregarTarea(tarea);
    }

    /**
     * Solicita al usuario que ingrese el título y crea una nueva tarea urgente.
     * 
     * Lee el título de la consola y agrega una instancia de {@link TareaUrgente}
     * a la lista de tareas del gestor.
     */
    private void agregarTareaUrgente() {
        System.out.print("\nIngrese el título de la tarea: ");
        String titulo = scanner.nextLine();

        TareaUrgente tarea = new TareaUrgente(titulo);
        agregarTarea(tarea);
    }

    /**
     * Punto de entrada principal de la aplicación.
     * 
     * Crea una instancia del gestor de tareas y ejecuta la aplicación.
     * 
     * @param args Argumentos de línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        GestorTareas gestor = new GestorTareas();
        gestor.ejecutar();
    }
}
