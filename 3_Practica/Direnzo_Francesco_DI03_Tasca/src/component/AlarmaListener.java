/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author frand
 */
package component;

import java.util.EventListener;

public interface AlarmaListener extends EventListener {
    void onAlarmaActivada(AlarmaEvent evt);
}