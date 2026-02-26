import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Clase de pruebas unitarias para la clase {@link TareaUrgente}.
 * 
 * Verifica el correcto funcionamiento de la creación de tareas urgentes,
 * asignación de identificadores, getters y el método mostrarDetalle()
 * específico de tareas urgentes.
 * 
 * @author Thomas Rojas
 * @version 1.0
 */
public class TareaUrgenteTest {

    private TareaUrgente tarea;

    /**
     * Configuración inicial antes de cada test.
     * Crea una nueva instancia de TareaUrgente para pruebas.
     */
    @BeforeEach
    public void setUp() {
        tarea = new TareaUrgente("Tarea Urgente de Prueba");
    }

    /**
     * Test que verifica que una TareaUrgente se crea correctamente.
     * 
     * Valida que:
     * - La tarea no sea nula
     * - El título sea el especificado
     * - La tarea tenga un ID válido (mayor a 0)
     */
    @Test
    public void testCrearTareaUrgente() {
        assertNotNull(tarea, "La tarea no debe ser nula");
        assertEquals("Tarea Urgente de Prueba", tarea.getTitulo(), 
            "El título debe ser 'Tarea Urgente de Prueba'");
        assertTrue(tarea.getId() > 0, "El ID debe ser mayor a 0");
    }

    /**
     * Test que verifica que el título se obtiene correctamente.
     */
    @Test
    public void testObtenerTitulo() {
        assertEquals("Tarea Urgente de Prueba", tarea.getTitulo(), 
            "El título no coincide");
    }

    /**
     * Test que verifica que el ID es único y autoincremental para tareas urgentes.
     */
    @Test
    public void testIdAutoincremental() {
        TareaUrgente tarea2 = new TareaUrgente("Segunda Tarea Urgente");
        assertTrue(tarea2.getId() > tarea.getId(), 
            "El ID de la segunda tarea debe ser mayor al de la primera");
    }

    /**
     * Test que verifica que el método iniciar() funciona correctamente.
     * 
     * Este test verifica que el método implementa la interfaz Accionable correctamente.
     */
    @Test
    public void testIniciarTarea() {
        assertDoesNotThrow(() -> tarea.iniciar(), 
            "El método iniciar() no debe lanzar excepciones");
    }

    /**
     * Test que verifica que mostrarDetalle() funciona sin excepciones.
     * 
     * Este método es específico de TareaUrgente y debe mostrar un mensaje indicando
     * que la tarea es urgente.
     */
    @Test
    public void testMostrarDetalle() {
        assertDoesNotThrow(() -> tarea.mostrarDetalle(), 
            "El método mostrarDetalle() no debe lanzar excepciones");
    }

    /**
     * Test que verifica que dos tareas urgentes diferentes tienen IDs diferentes.
     */
    @Test
    public void testTareasConIdsDiferentes() {
        TareaUrgente tarea2 = new TareaUrgente("Otra Tarea Urgente");
        assertNotEquals(tarea.getId(), tarea2.getId(), 
            "Las tareas diferentes deben tener IDs diferentes");
    }

    /**
     * Test que verifica que una TareaUrgente es una instancia de Tarea.
     */
    @Test
    public void testTareaUrgenteExtendeTarea() {
        assertTrue(tarea instanceof Tarea, 
            "TareaUrgente debe ser una instancia de Tarea");
    }

    /**
     * Test que verifica que una TareaUrgente implementa Accionable.
     */
    @Test
    public void testTareaUrgenteImplementaAccionable() {
        assertTrue(tarea instanceof Accionable, 
            "TareaUrgente debe implementar Accionable");
    }
}
