package ns.dam.p2e1dmv;

import java.awt.Color;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BotonSemaforoTest {

    @Test
    void estadoInicialRojo() {
        Edt.run(() -> {
            // Arrange: crear un boton nuevo. Debe empezar en rojo.
            BotonSemaforo boton = new BotonSemaforo();

            // Assert: texto y color deben representar el mismo estado.
            assertAll(
                    () -> assertEquals("Rojo", boton.getText()),
                    () -> assertEquals(Color.RED, boton.getBackground())
            );
        });
    }

    @Test
    void recorreLosTresEstadosYVuelveARojo() {
        Edt.run(() -> {
            BotonSemaforo boton = new BotonSemaforo();

            // Act: primera pulsacion. Assert: rojo pasa a verde.
            boton.doClick(0);
            assertAll(
                    () -> assertEquals("Verde", boton.getText()),
                    () -> assertEquals(Color.GREEN, boton.getBackground())
            );

            // Act: segunda pulsacion. Assert: verde pasa a amarillo.
            boton.doClick(0);
            assertAll(
                    () -> assertEquals("Amarillo", boton.getText()),
                    () -> assertEquals(Color.YELLOW, boton.getBackground())
            );

            // Act: tercera pulsacion. Assert: se completa el ciclo y vuelve a rojo.
            boton.doClick(0);
            assertAll(
                    () -> assertEquals("Rojo", boton.getText()),
                    () -> assertEquals(Color.RED, boton.getBackground())
            );
        });
    }

    @Test
    void botonDeshabilitadoNoCambiaDeEstado() {
        Edt.run(() -> {
            BotonSemaforo boton = new BotonSemaforo();
            // Un boton deshabilitado no debe responder a la pulsacion.
            boton.setEnabled(false);

            boton.doClick(0);

            // Sigue rojo: el ActionListener no cambio su estado.
            assertAll(
                    () -> assertEquals("Rojo", boton.getText()),
                    () -> assertEquals(Color.RED, boton.getBackground())
            );
        });
    }
}
