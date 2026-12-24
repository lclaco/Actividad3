package evento;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class AppVentaEntradaTest {
    @Test void opcionesMenuSonDistintas() {
        assertEquals(4, AppVentaEntrada.OPCION_MENU_SALIR);
        assertNotEquals(AppVentaEntrada.OPCION_MENU_VER_ASIENTOS, AppVentaEntrada.OPCION_MENU_COMPRAR_ENTRADA);
    }
}
