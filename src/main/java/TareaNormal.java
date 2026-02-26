/**
 * La clase {@code TareaNormal} representa una tarea de prioridad estándar
 * en el sistema de gestión de tareas SmartTask.
 * 
 * Hereda de la clase {@link Tarea} y define el comportamiento específico
 * para una tarea que no posee carácter urgente. Este tipo de tarea tiene
 * una prioridad normal en el sistema.
 * 
 * 
 * @author Thomas Rojas
 * @version 1.0
 * @see Tarea
 * @see TareaUrgente
 */
public class TareaNormal extends Tarea {

    /**
     * Constructor que crea una nueva tarea normal con el título especificado.
     * 
     * Llama al constructor de la clase padre ({@link Tarea}) que asigna
     * automáticamente un identificador único a la tarea.
     * 
     * @param titulo El título descriptivo de la tarea normal. No debe ser nulo.
     */
    public TareaNormal(String titulo) {
        super(titulo);
    }

    /**
     * Muestra el detalle de la tarea normal en la consola.
     * 
     * Sobrescribe el método de la clase base para indicar que se trata
     * de una tarea de prioridad estándar, distinguiéndose de las tareas
     * urgentes en la presentación.
     */
    @Override
    public void mostrarDetalle() {
        System.out.println("Tarea Normal: " + titulo);
    }

}
