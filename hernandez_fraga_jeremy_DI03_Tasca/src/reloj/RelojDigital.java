/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reloj;

import java.util.List;
import java.awt.event.ActionListener;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.JLabel;
import javax.swing.Timer;

/**
 *
 * @author jerem
 */
public class RelojDigital extends JLabel {
    private Timer reloj; 
    private boolean formato24Horas = true; 
    private boolean alarmaActiva; 
    private boolean alarmaYaDisparada = false; 
    private int horaAlarma; 
    private int minutoAlarma; 
    private String mensaje = "Alarma"; 
    private List<AlarmaListener> listenerLlista = new ArrayList<>();  
    
    public RelojDigital(){
        actualizarHora();
        reloj = new Timer(1000, e -> {actualizarHora(); comprobarAlarma();}); 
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
    
    public void addAlarmaListener(AlarmaListener l){
        listenerLlista.add(l); 
    }
    
    public void removeAlarmaListener(AlarmaListener l){
        listenerLlista.remove(l); 
    }
    
    private void disparaAlarma(){
        AlarmaEvent event = new AlarmaEvent(this, mensaje); 
        for(AlarmaListener alarma : listenerLlista){
            alarma.alarmaActiva(event);
        }
    }
    
    private void comprobarAlarma(){
        LocalTime time = LocalTime.now(); 
        int hora = time.getHour(); 
        int minuto = time.getMinute(); 
        if(hora == horaAlarma && minuto == minutoAlarma && alarmaActiva){
            if(!alarmaYaDisparada){
                disparaAlarma();
                alarmaYaDisparada = true; 
            }    
        } else {
            alarmaYaDisparada = false; 
        }
    }
    public boolean isFormato24Horas() {
        return formato24Horas;
    }

    public void setFormato24Horas(boolean formato24Horas) {
        this.formato24Horas = formato24Horas;
        actualizarHora(); 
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
        if(horaAlarma >= 0 && horaAlarma <= 23){
            this.horaAlarma = horaAlarma;
        }
    }

    public int getMinutoAlarma() {
        return minutoAlarma;
    }

    public void setMinutoAlarma(int minutoAlarma) {
        if(minutoAlarma >= 0 && minutoAlarma <= 59){
            this.minutoAlarma = minutoAlarma;
        }
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}
