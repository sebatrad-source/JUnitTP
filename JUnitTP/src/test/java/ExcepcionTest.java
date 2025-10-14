import org.example.Excepcion;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ExcepcionTest {
    @Test
    public void TextoNulo(){
        Excepcion ext = new Excepcion();
        NullPointerException ex = assertThrows(NullPointerException.class,()-> ext.validarTexto(null));
        assertEquals("El texto no puede ser nulo", ex.getMessage());
    }
    @Test
    public void TextoValido(){
        Excepcion ext = new Excepcion();
        assertEquals(4,ext.validarTexto("Chau"));
    }
}
