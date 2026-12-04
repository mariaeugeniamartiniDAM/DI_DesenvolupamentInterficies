package Reloj;

import java.util.EventObject;

/**
 * Evento que se genera cuando se alcanza la hora de la alarma.
 *
 * @author María Eugenia Martini
 */

public class AlarmaEvent extends EventObject {

    private static final long serialVersionUID = 1L;

    private final String mensaje;

    public AlarmaEvent(Object source, String mensaje) {
        super(source);
        this.mensaje = mensaje;
    }

    public String getMensaje() {
        return mensaje;
    }
}