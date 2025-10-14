import org.example.ConversorTemperatura;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ConversorTemperaturaTest {
    @Test
    public void converitirPositivoCelsius(){
        ConversorTemperatura convert = new ConversorTemperatura();
        assertEquals(122.0, convert.ConversorFahrenheit(50),0.0001);
    }
    @Test
    public void convertirNegativoCelsius(){
        ConversorTemperatura convert = new ConversorTemperatura();
        assertEquals(14, convert.ConversorFahrenheit(-10),0.0001);
    }
}
