/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package reloj;

import java.util.EventListener;

/**
 *
 * @author jerem
 */
public interface AlarmaListener extends EventListener{
    void alarmaActiva(AlarmaEvent event); 
}
