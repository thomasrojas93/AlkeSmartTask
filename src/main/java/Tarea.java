/**
 * Clase abstracta que representa una tarea del sistema SmartTask.
 * 
 * Implementa la interfaz {@link Accionable} y define los atributos
 * y comportamientos comunes que compartirán todas las tareas del sistema.
 * 
 * Cada tipo de tarea (ya sea {@link TareaNormal} o {@link TareaUrgente})
 * deberá extender esta clase e implementar el método abstracto
 * {@link #mostrarDetalle()}.
 * 
 * Esta clase también gestiona un identificador único autoincremental
 * para cada instancia creada, asegurando que cada tarea tenga una
 * identificación única en el sistema.
 * 
 * 
 * @author Thomas Rojas
 * @version 1.0
 * @see TareaNormal
 * @see TareaUrgente
 * @see Accionable
 */
public abstract class Tarea implements Accionable {

    /**
     * Contador estático utilizado para generar identificadores únicos.
     */
    private static int contadorId = 1;

    /**
     * Identificador único de la tarea.
     */
    private int id;

    /**
     * Título descriptivo de la tarea.
     */
    protected String titulo;

    /**
     * Constructor que inicializa una nueva tarea con un título.
     * 
     * Asigna automáticamente un identificador único autoincremental
     * a través del contador estático {@code contadorId}.
     * 
     * @param titulo El título descriptivo de la tarea. No debe ser nulo.
     */
    public Tarea(String titulo) {
        this.id = contadorId++;
        this.titulo = titulo;
     
    }

    /**
     * Inicia la tarea.
     * 
     * Implementación común definida por la interfaz {@link Accionable}.
     * Puede ser sobrescrita por las subclases si se requiere
     * un comportamiento diferente.
     */
    @Override
    public void iniciar() {
        System.out.println("La tarea '" + titulo + "' ha sido iniciada.");
    }

    /**
     * Muestra el detalle específico de la tarea.
     * 
     * Cada subclase debe proporcionar su propia implementación,
     * permitiendo aplicar polimorfismo y comportamientos específicos
     * según el tipo de tarea.
     * 
     * @see TareaNormal#mostrarDetalle()
     * @see TareaUrgente#mostrarDetalle()
     */
    public abstract void mostrarDetalle();

    /**
     * Obtiene el título descriptivo de la tarea.
     * 
     * @return El título de la tarea.
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Obtiene el identificador único de la tarea.
     * 
     * El identificador es asignado automáticamente al crear la tarea
     * y no puede ser modificado después de la creación.
     * 
     * @return El identificador único de la tarea.
     */
    public int getId() {
        return id;
    }
}

