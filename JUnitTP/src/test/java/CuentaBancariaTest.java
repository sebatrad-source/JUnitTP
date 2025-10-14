import org.example.CuentaBancaria;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CuentaBancariaTest {
    @Test
    public void aumentarSaldo(){
        CuentaBancaria cuenta = new CuentaBancaria();
        cuenta.depositar(500.0);
        assertEquals(500.0, cuenta.getSaldo(),0.0001);
    }
    @Test
    public void reducirSaldo(){
        CuentaBancaria cuenta = new CuentaBancaria(400.0);
        cuenta.retirar(100.0);
        assertEquals(300.0, cuenta.getSaldo(),0.0001);
    }
    @Test
    public void saldoInsuficiente(){
        CuentaBancaria cuenta = new CuentaBancaria(550.0);
        IllegalStateException exc = assertThrows(IllegalStateException.class,()->cuenta.retirar(400.0));
        assertEquals("Fondos Insuficientes, pruebe otro monto", exc.getMessage());
    }
}
