package Reloj;

import java.util.EventListener;

/**
 * Interfaz que debe implementar quien quiera recibir la alarma del reloj.
 *
 *
 * @author María Eugenia Martini
 */

public interface AlarmaListener extends EventListener {

    void capturarAlarma(AlarmaEvent ev);
}
