package ns.dam.p2e1dmv;

import java.awt.Color;
import javax.swing.JButton;

/** Boton que cambia al siguiente color del semaforo cada vez que se pulsa. */
public class BotonSemaforo extends JButton {

    // Textos y colores tienen el mismo orden: rojo, verde, amarillo.
    private static final String[] TEXTOS = {"Rojo", "Verde", "Amarillo"};
    private static final Color[] COLORES = {Color.RED, Color.GREEN, Color.YELLOW};

    // Posicion del estado actual: 0 = rojo, 1 = verde, 2 = amarillo.
    private int estado;

    public BotonSemaforo() {
        // Al crear el boton, estado vale 0, por eso empieza en rojo.
        actualizarAspecto();
        // Este codigo se ejecuta cada vez que se pulsa el boton.
        addActionListener(evento -> {
            // Avanza una posicion y vuelve a 0 despues del ultimo estado.
            estado = (estado + 1) % TEXTOS.length;
            actualizarAspecto();
        });
    }

    private void actualizarAspecto() {
        // Se usa el mismo indice para que texto y color siempre coincidan.
        setText(TEXTOS[estado]);
        setBackground(COLORES[estado]);
        // Permite que el fondo configurado se pinte en el boton.
        setOpaque(true);
    }
}
