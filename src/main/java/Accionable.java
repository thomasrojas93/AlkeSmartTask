/**
 * La interfaz {@code Accionable} define las acciones básicas que pueden
 * realizarse sobre una tarea o elemento gestionable del sistema SmartTask.
 * 
 * Esta interfaz establece un contrato que deben cumplir todas las clases
 * que representen objetos con capacidad de ser iniciados, promoviendo
 * la cohesión y permitiendo el polimorfismo en la gestión de tareas.
 * 
 * @author Thomas Rojas
 * @version 1.0
 * @see Tarea
 */
public interface Accionable {

    /**
     * Inicia la acción o tarea.
     * 
     * Este método debe contener la lógica necesaria para cambiar
     * el estado del objeto a "iniciado" o realizar las acciones
     * específicas que defina la implementación.
     * 
     * Las clases que implementan esta interfaz deben proporcionar
     * su propia implementación del comportamiento al iniciar.
     */
    void iniciar();

}
