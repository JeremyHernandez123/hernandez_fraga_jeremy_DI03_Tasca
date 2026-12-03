/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reloj;

import java.awt.event.ActionListener;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JLabel;
import javax.swing.Timer;

/**
 *
 * @author jerem
 */
public class RelojDigital extends JLabel {
    private Timer reloj; 
    private boolean formato24Horas; 
    private boolean alarmaActiva; 
    private int horaAlarma; 
    private int minutoAlarma; 
    private String mensaje; 
    
    public RelojDigital(){
        reloj = new Timer(1000, e -> actualizarHora()); 
        reloj.start();
    }
    
    private void actualizarHora(){
        LocalTime horaActual = LocalTime.now();
        DateTimeFormatter formatHora;  
        if(formato24Horas){
            formatHora = DateTimeFormatter.ofPattern("HH:mm:ss");
        } else {
            formatHora = DateTimeFormatter.ofPattern("hh:mm:ss a");
        }
        
        String horaTexto = horaActual.format(formatHora);
        setText(horaTexto);
    }
    
    public boolean isFormato24Horas() {
        return formato24Horas;
    }

    public void setFormato24Horas(boolean formato24Horas) {
        this.formato24Horas = formato24Horas;
    }

    public boolean isAlarmaActiva() {
        return alarmaActiva;
    }

    public void setAlarmaActiva(boolean alarmaActiva) {
        this.alarmaActiva = alarmaActiva;
    }

    public int getHoraAlarma() {
        return horaAlarma;
    }

    public void setHoraAlarma(int horaAlarma) {
        this.horaAlarma = horaAlarma;
    }

    public int getMinutoAlarma() {
        return minutoAlarma;
    }

    public void setMinutoAlarma(int minutoAlarma) {
        this.minutoAlarma = minutoAlarma;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}
