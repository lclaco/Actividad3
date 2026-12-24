package evento;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class AsientoTest {
    @Test void validaLimitesYEvitaDobleVenta() {
        Asiento sala = new Asiento(11, 9);
        sala.llenarEvento();
        assertFalse(sala.verificarVoleto(0, 1));
        assertFalse(sala.verificarVoleto(-1, 1));
        assertFalse(sala.verificarVoleto(1, 0));
        assertFalse(sala.verificarVoleto(1, 10));
        assertTrue(sala.verificarVoleto(1, 1));
        sala.comprarEntrada(1, 1);
        assertFalse(sala.verificarVoleto(1, 1));
        sala.comprarEntrada(1, 1);
        assertEquals(1, sala.getEntrada());
        assertEquals(100000, sala.getEntradaVendida());
    }
    @Test void tarifasSegunFila() {
        Asiento sala = new Asiento(11, 9);
        assertEquals(100000, sala.calcularPrecio(3));
        assertEquals(60000, sala.calcularPrecio(4));
        assertEquals(30000, sala.calcularPrecio(7));
    }
}
