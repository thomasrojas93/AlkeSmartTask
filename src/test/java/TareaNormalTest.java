import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Clase de pruebas unitarias para la clase {@link TareaNormal}.
 * 
 * Verifica el correcto funcionamiento de la creación de tareas normales,
 * asignación de identificadores, getters y el método mostrarDetalle().
 * 
 * @author Thomas Rojas
 * @version 1.0
 */
public class TareaNormalTest {

    private TareaNormal tarea;

    /**
     * Configuración inicial antes de cada test.
     * Crea una nueva instancia de TareaNormal para pruebas.
     */
    @BeforeEach
    public void setUp() {
        tarea = new TareaNormal("Tarea de Prueba");
    }

    /**
     * Test que verifica que una TareaNormal se crea correctamente.
     * 
     * Valida que:
     * - La tarea no sea nula
     * - El título sea el especificado
     * - La tarea tenga un ID válido (mayor a 0)
     */
    @Test
    public void testCrearTareaNormal() {
        assertNotNull(tarea, "La tarea no debe ser nula");
        assertEquals("Tarea de Prueba", tarea.getTitulo(), "El título debe ser 'Tarea de Prueba'");
        assertTrue(tarea.getId() > 0, "El ID debe ser mayor a 0");
    }

    /**
     * Test que verifica que el título se obtiene correctamente.
     */
    @Test
    public void testObtenerTitulo() {
        assertEquals("Tarea de Prueba", tarea.getTitulo(), "El título no coincide");
    }

    /**
     * Test que verifica que el ID es único y autoincremental.
     */
    @Test
    public void testIdAutoincremental() {
        TareaNormal tarea2 = new TareaNormal("Segunda Tarea");
        assertTrue(tarea2.getId() > tarea.getId(), 
            "El ID de la segunda tarea debe ser mayor al de la primera");
    }

    /**
     * Test que verifica que el método iniciar() funciona correctamente.
     * 
     * Este test verifica que el método no lance excepciones.
     */
    @Test
    public void testIniciarTarea() {
        assertDoesNotThrow(() -> tarea.iniciar(), 
            "El método iniciar() no debe lanzar excepciones");
    }

    /**
     * Test que verifica que mostrarDetalle() no es nulo.
     */
    @Test
    public void testMostrarDetalle() {
        assertDoesNotThrow(() -> tarea.mostrarDetalle(), 
            "El método mostrarDetalle() no debe lanzar excepciones");
    }

    /**
     * Test que verifica que dos tareas diferentes tienen IDs diferentes.
     */
    @Test
    public void testTareasConIdsDiferentes() {
        TareaNormal tarea2 = new TareaNormal("Otra Tarea");
        assertNotEquals(tarea.getId(), tarea2.getId(), 
            "Las tareas diferentes deben tener IDs diferentes");
    }
}
