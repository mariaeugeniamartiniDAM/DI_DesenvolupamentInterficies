package Reloj;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

/**
 * Componente de reloj digital que muestra la hora del sistema y permite
 * configurar una alarma.
 *
 * @author María Eugenia Martini
 */

public class RelojDigitalBean extends JLabel implements ActionListener, Serializable {

    private static final long serialVersionUID = 1L;

    public static final String PROP_FORMATO_12_HORAS = "formato12Horas";
    public static final String PROP_ALARMA_ACTIVA = "alarmaActiva";
    public static final String PROP_HORA_ALARMA = "horaAlarma";
    public static final String PROP_MINUTO_ALARMA = "minutoAlarma";
    public static final String PROP_MENSAJE_ALARMA = "mensajeAlarma";

    private static final DateTimeFormatter FORMATO_24_HORAS =
            DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final DateTimeFormatter FORMATO_12_HORAS =
            DateTimeFormatter.ofPattern("hh:mm:ss a", Locale.ENGLISH);

    // Propiedades del bean
    private boolean formato12Horas = false;
    private boolean alarmaActiva = false;
    private int horaAlarma = 0;
    private int minutoAlarma = 0;
    private String mensajeAlarma = "Es la hora de la alarma";

    // Evita que la alarma se dispare varias veces dentro del mismo minuto
    private boolean alarmaDisparada = false;

    // Temporizador que actualiza el reloj cada segundo
    private final Timer temporizador;

    // Objeto que recibira el evento de la alarma
    private transient AlarmaListener receptor;

    public RelojDigitalBean() {
        setHorizontalAlignment(SwingConstants.CENTER);
        setFont(new Font("Dialog", Font.BOLD, 24));

        temporizador = new Timer(1000, this);
        actualizarTexto();
        temporizador.start();
    }

    //  Propiedad formato12Horas 
    public boolean isFormato12Horas() {
        return formato12Horas;
    }

    public void setFormato12Horas(boolean formato12Horas) {
        boolean anterior = this.formato12Horas;
        this.formato12Horas = formato12Horas;
        actualizarTexto();
        firePropertyChange(PROP_FORMATO_12_HORAS, anterior, formato12Horas);
    }

    // Propiedad alarmaActiva 
    public boolean isAlarmaActiva() {
        return alarmaActiva;
    }

    public void setAlarmaActiva(boolean alarmaActiva) {
        boolean anterior = this.alarmaActiva;
        this.alarmaActiva = alarmaActiva;

        if (alarmaActiva != anterior) {
            alarmaDisparada = false;
            if (alarmaActiva) {
                comprobarAlarma();
            }
        }
        firePropertyChange(PROP_ALARMA_ACTIVA, anterior, alarmaActiva);
    }

    //  Propiedad horaAlarma (0-23)
    public int getHoraAlarma() {
        return horaAlarma;
    }

    public void setHoraAlarma(int horaAlarma) {
        if (horaAlarma < 0 || horaAlarma > 23) {
            throw new IllegalArgumentException("La hora debe estar entre 0 y 23");
        }
        int anterior = this.horaAlarma;
        this.horaAlarma = horaAlarma;
        if (anterior != horaAlarma) {
            alarmaDisparada = false;
        }
        firePropertyChange(PROP_HORA_ALARMA, anterior, horaAlarma);
    }

    // Propiedad minutoAlarma (0-59) 
    public int getMinutoAlarma() {
        return minutoAlarma;
    }

    public void setMinutoAlarma(int minutoAlarma) {
        if (minutoAlarma < 0 || minutoAlarma > 59) {
            throw new IllegalArgumentException("El minuto debe estar entre 0 y 59");
        }
        int anterior = this.minutoAlarma;
        this.minutoAlarma = minutoAlarma;
        if (anterior != minutoAlarma) {
            alarmaDisparada = false;
        }
        firePropertyChange(PROP_MINUTO_ALARMA, anterior, minutoAlarma);
    }

    // Propiedad mensajeAlarma
    public String getMensajeAlarma() {
        return mensajeAlarma;
    }

    public void setMensajeAlarma(String mensajeAlarma) {
        String anterior = this.mensajeAlarma;
        this.mensajeAlarma = (mensajeAlarma == null) ? "" : mensajeAlarma;
        firePropertyChange(PROP_MENSAJE_ALARMA, anterior, this.mensajeAlarma);
    }

    //  Actualización cada segundo 
    @Override
    public void actionPerformed(ActionEvent e) {
        actualizarTexto();
        comprobarAlarma();
    }

    private void actualizarTexto() {
        LocalDateTime ahora = LocalDateTime.now();
        if (formato12Horas) {
            setText(ahora.format(FORMATO_12_HORAS));
        } else {
            setText(ahora.format(FORMATO_24_HORAS));
        }
    }

    private void comprobarAlarma() {
        if (!alarmaActiva) {
            return;
        }
        LocalDateTime ahora = LocalDateTime.now();
        boolean esLaHora = (ahora.getHour() == horaAlarma)
                && (ahora.getMinute() == minutoAlarma);

        if (esLaHora) {
            if (!alarmaDisparada) {
                dispararAlarma();
            }
        } else {
            alarmaDisparada = false;
        }
    }

    private void dispararAlarma() {
        if (receptor != null) {
            alarmaDisparada = true;
            receptor.capturarAlarma(new AlarmaEvent(this, mensajeAlarma));
        }
    }

    // Gestion de listeners
    public void addAlarmaListener(AlarmaListener receptor) {
        this.receptor = receptor;
    }

    public void removeAlarmaListener(AlarmaListener receptor) {
        if (this.receptor == receptor) {
            this.receptor = null;
        }
    }
}
