/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package component;

/**
 *
 * @author frand
 */

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.io.Serializable;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

public class RellotgeDigital extends JLabel implements Serializable {

    public boolean format24Hores = true;
    public boolean alarmaActiva = false;
    public int horaAlarma = 0;
    public int minutAlarma = 0;
    public String missatgeAlarma = "Alarma!";

    private Timer timer;
    private final List<AlarmaListener> listeners = new ArrayList<>();
    private boolean alarmaJaDisparada = false; // Evita que salte 60 veces en el mismo minuto

    public RellotgeDigital() { // estilo del reloj
        setHorizontalAlignment(SwingConstants.CENTER);
        setFont(new Font("Monospaced", Font.BOLD, 24));
        actualitzarHora();

        timer = new Timer(1000, (ActionEvent e) -> {
            actualitzarHora();
            comprovarAlarma();
        });
        timer.start();
    }

    private void actualitzarHora() {
        LocalTime ara = LocalTime.now();
        DateTimeFormatter formatter = format24Hores
                ? DateTimeFormatter.ofPattern("HH:mm:ss")
                : DateTimeFormatter.ofPattern("hh:mm:ss a");
        setText(ara.format(formatter));
    }

    private void comprovarAlarma() {
        if (!alarmaActiva) {
            alarmaJaDisparada = false;
            return;
        }

        LocalTime ara = LocalTime.now();
        if (ara.getHour() == horaAlarma && ara.getMinute() == minutAlarma) {
            if (!alarmaJaDisparada) {
                alarmaJaDisparada = true;
                llancarEventAlarma();
            }
        } else {
            alarmaJaDisparada = false;
        }
    }

    public void addAlarmaListener(AlarmaListener listener) {
        listeners.add(listener);
    }

    public void removeAlarmaListener(AlarmaListener listener) {
        listeners.remove(listener);
    }

    private void llancarEventAlarma() {
        AlarmaEvent event = new AlarmaEvent(this, missatgeAlarma);
        for (AlarmaListener listener : listeners) {
            listener.onAlarmaActivada(event);
        }
    }


    public boolean isFormat24Hores() {
        return format24Hores;
    }

    public void setFormat24Hores(boolean format24Hores) {
        this.format24Hores = format24Hores;
        actualitzarHora(); // Refresca el formato al instante
    }

    public boolean isAlarmaActiva() {
        return alarmaActiva;
    }

    public void setAlarmaActiva(boolean alarmaActiva) {
        this.alarmaActiva = alarmaActiva;
        this.alarmaJaDisparada = false;
    }

    public int getHoraAlarma() {
        return horaAlarma;
    }

    public void setHoraAlarma(int horaAlarma) {
        this.horaAlarma = horaAlarma;
    }

    public int getMinutAlarma() {
        return minutAlarma;
    }

    public void setMinutAlarma(int minutAlarma) {
        this.minutAlarma = minutAlarma;
    }

    public String getMissatgeAlarma() {
        return missatgeAlarma;
    }

    public void setMissatgeAlarma(String missatgeAlarma) {
        this.missatgeAlarma = missatgeAlarma;
    }
}
