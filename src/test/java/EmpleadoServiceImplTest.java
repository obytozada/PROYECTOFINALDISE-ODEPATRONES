import com.app.marcacion.locator.ServiceLocator;
import com.app.marcacion.model.Empleado;
import com.app.marcacion.service.IEmpleadoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class EmpleadoServiceImplTest {

    private IEmpleadoService empleadoService;

    @BeforeEach
    void setUp() {
        empleadoService = ServiceLocator.getEmpleadoService();
    }

    @Test
    void testListarEmpleados() {
        List<Empleado> lista = empleadoService.listar();
        assertNotNull(lista, "La lista no debe ser nula");
        assertTrue(lista.size() >= 0, "La lista puede estar vacía pero no nula");
    }

    @Test
    void testBuscarEmpleadoPorId() {
        Empleado e = empleadoService.buscar(1);
        assertNotNull(e, "Debe encontrar un empleado con ID 1");
        assertEquals(1, e.getId());
    }

    @Test
    void testBuscarEmpleadoPorDocumento() {
        String nroDocumento = "78451236";
        Empleado e = empleadoService.buscarPorDocumento(nroDocumento);
        assertNotNull(e, "Debe encontrar un empleado con ese documento");
        assertEquals(nroDocumento, e.getNroDocumento());
    }
}
