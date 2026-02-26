/**
 * La clase {@code TareaUrgente} representa una tarea con gran prioridad
 * en el sistema de gestión de tareas SmartTask.
 * 
 * Hereda de la clase {@link Tarea} y sobrescribe algunos métodos
 * para indicar que se trata de una tarea urgente. Este tipo de tarea
 * requiere atención inmediata y se destaca en la interfaz del usuario.
 * 
 * 
 * @author Thomas Rojas
 * @version 1.0
 * @see Tarea
 * @see TareaNormal
 */
public class TareaUrgente extends Tarea {
    
    /**
     * Constructor que crea una nueva tarea urgente con el título especificado.
     * 
     * Llama al constructor de la clase padre ({@link Tarea}) que asigna
     * automáticamente un identificador único a la tarea urgente.
     * 
     * @param titulo El título descriptivo de la tarea urgente. No debe ser nulo.
     */
    public TareaUrgente(String titulo) {
        super(titulo);
    }

    /**
     * Muestra el detalle de la tarea urgente en la consola.
     * 
     * Sobrescribe el método de la clase base para indicar que la tarea
     * es urgente, incluyendo un mensaje especial que destaca la urgencia
     * de la tarea ante el usuario.
     */
    @Override
    public void mostrarDetalle() {
        System.out.println("Tarea Urgente: " + titulo);
        System.out.println("¡Esta tarea es urgente!");
    }

}
