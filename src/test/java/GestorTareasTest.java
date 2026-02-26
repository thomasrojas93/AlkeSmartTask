import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Clase de pruebas unitarias para la clase {@link GestorTareas}.
 * 
 * Verifica el correcto funcionamiento del gestor de tareas, incluyendo:
 * - Agregar tareas
 * - Listar tareas
 * - Eliminar tareas
 * - Obtener cantidad de tareas
 * - Obtener tarea por ID
 * 
 * @author Thomas Rojas
 * @version 1.0
 */
public class GestorTareasTest {

    private GestorTareas gestor;
    private TareaNormal tareaNormal;
    private TareaUrgente tareaUrgente;

    /**
     * Configuración inicial antes de cada test.
     * Crea una nueva instancia del gestor y tareas de prueba.
     */
    @BeforeEach
    public void setUp() {
        gestor = new GestorTareas();
        tareaNormal = new TareaNormal("Tarea Normal de Prueba");
        tareaUrgente = new TareaUrgente("Tarea Urgente de Prueba");
    }

    /**
     * Limpieza después de cada test.
     */
    @AfterEach
    public void tearDown() {
        gestor.limpiarTareas();
    }

    /**
     * Test que verifica que se puede crear un gestor de tareas.
     */
    @Test
    public void testCrearGestor() {
        assertNotNull(gestor, "El gestor de tareas no debe ser nulo");
        assertEquals(0, gestor.obtenerCantidadTareas(), 
            "El gestor debe comenzar sin tareas");
    }

    /**
     * Test que verifica que se puede agregar una tarea al gestor.
     */
    @Test
    public void testAgregarTarea() {
        gestor.agregarTarea(tareaNormal);
        assertEquals(1, gestor.obtenerCantidadTareas(), 
            "El gestor debe contener 1 tarea después de agregar una");
    }

    /**
     * Test que verifica que se pueden agregar múltiples tareas.
     */
    @Test
    public void testAgregarMultiplesTareas() {
        gestor.agregarTarea(tareaNormal);
        gestor.agregarTarea(tareaUrgente);
        
        assertEquals(2, gestor.obtenerCantidadTareas(), 
            "El gestor debe contener 2 tareas");
    }

    /**
     * Test que verifica que se puede eliminar una tarea por ID.
     */
    @Test
    public void testEliminarTarea() {
        gestor.agregarTarea(tareaNormal);
        int idTarea = tareaNormal.getId();
        
        boolean eliminada = gestor.eliminarTarea(idTarea);
        
        assertTrue(eliminada, "La tarea debe ser eliminada correctamente");
        assertEquals(0, gestor.obtenerCantidadTareas(), 
            "El gestor debe estar vacío después de eliminar la tarea");
    }

    /**
     * Test que verifica que eliminar una tarea inexistente retorna false.
     */
    @Test
    public void testEliminarTareaInexistente() {
        boolean eliminada = gestor.eliminarTarea(999);
        
        assertFalse(eliminada, "Eliminar una tarea inexistente debe retornar false");
    }

    /**
     * Test que verifica que se puede obtener una tarea por su ID.
     */
    @Test
    public void testObtenerTareaPorId() {
        gestor.agregarTarea(tareaNormal);
        int idTarea = tareaNormal.getId();
        
        Tarea tareaObtenida = gestor.obtenerTareaPorId(idTarea);
        
        assertNotNull(tareaObtenida, "La tarea debe ser obtenida");
        assertEquals(idTarea, tareaObtenida.getId(), "El ID debe coincidir");
        assertEquals("Tarea Normal de Prueba", tareaObtenida.getTitulo(), 
            "El título debe coincidir");
    }

    /**
     * Test que verifica que obtener una tarea con ID inexistente retorna null.
     */
    @Test
    public void testObtenerTareaPorIdInexistente() {
        Tarea tareaObtenida = gestor.obtenerTareaPorId(999);
        
        assertNull(tareaObtenida, "Obtener una tarea inexistente debe retornar null");
    }

    /**
     * Test que verifica que la cantidad de tareas es correcta.
     */
    @Test
    public void testObtenerCantidadTareas() {
        assertEquals(0, gestor.obtenerCantidadTareas(), 
            "Al inicio no debe haber tareas");
        
        gestor.agregarTarea(tareaNormal);
        assertEquals(1, gestor.obtenerCantidadTareas(), 
            "Debe haber 1 tarea");
        
        gestor.agregarTarea(tareaUrgente);
        assertEquals(2, gestor.obtenerCantidadTareas(), 
            "Debe haber 2 tareas");
    }

    /**
     * Test que verifica que se pueden eliminar múltiples tareas correctamente.
     */
    @Test
    public void testEliminarMultiplesTareas() {
        gestor.agregarTarea(tareaNormal);
        gestor.agregarTarea(tareaUrgente);
        
        assertEquals(2, gestor.obtenerCantidadTareas(), "Debe haber 2 tareas");
        
        gestor.eliminarTarea(tareaNormal.getId());
        assertEquals(1, gestor.obtenerCantidadTareas(), 
            "Debe haber 1 tarea después de eliminar");
        
        gestor.eliminarTarea(tareaUrgente.getId());
        assertEquals(0, gestor.obtenerCantidadTareas(), 
            "No debe haber tareas después de eliminar todas");
    }

    /**
     * Test que verifica que listar tareas no lanza excepciones.
     */
    @Test
    public void testListarTareas() {
        gestor.agregarTarea(tareaNormal);
        gestor.agregarTarea(tareaUrgente);
        
        assertDoesNotThrow(() -> gestor.listarTareas(), 
            "Listar tareas no debe lanzar excepciones");
    }

    /**
     * Test que verifica que listar tareas vacías no lanza excepciones.
     */
    @Test
    public void testListarTareasVacias() {
        assertDoesNotThrow(() -> gestor.listarTareas(), 
            "Listar tareas vacías no debe lanzar excepciones");
    }

    /**
     * Test que verifica que se puede limpiar todas las tareas.
     */
    @Test
    public void testLimpiarTareas() {
        gestor.agregarTarea(tareaNormal);
        gestor.agregarTarea(tareaUrgente);
        
        assertEquals(2, gestor.obtenerCantidadTareas(), "Debe haber 2 tareas");
        
        gestor.limpiarTareas();
        
        assertEquals(0, gestor.obtenerCantidadTareas(), 
            "No debe haber tareas después de limpiar");
    }

    /**
     * Test de integración que verifica un flujo completo de operaciones.
     */
    @Test
    public void testFlujoCompleto() {
        // Agregar tareas
        gestor.agregarTarea(tareaNormal);
        gestor.agregarTarea(tareaUrgente);
        assertEquals(2, gestor.obtenerCantidadTareas(), "Debe haber 2 tareas");
        
        // Obtener una tarea
        Tarea obtenida = gestor.obtenerTareaPorId(tareaNormal.getId());
        assertNotNull(obtenida, "La tarea debe existir");
        
        // Eliminar una tarea
        boolean eliminada = gestor.eliminarTarea(tareaNormal.getId());
        assertTrue(eliminada, "La tarea debe ser eliminada");
        assertEquals(1, gestor.obtenerCantidadTareas(), "Debe haber 1 tarea");
        
        // Verificar que la tarea eliminada no existe
        assertNull(gestor.obtenerTareaPorId(tareaNormal.getId()), 
            "La tarea eliminada no debe existir");
    }
}
