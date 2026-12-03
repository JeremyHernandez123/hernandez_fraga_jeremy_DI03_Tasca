/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reloj;

import java.util.EventObject;

/**
 *
 * @author jerem
 */
public class AlarmaEvent extends EventObject{
    
    private String mensaje; 
    
    public AlarmaEvent(Object source, String mensaje) {
        super(source);
        this.mensaje = mensaje; 
    }

    public String getMensaje() {
        return mensaje;
    }
    
}
