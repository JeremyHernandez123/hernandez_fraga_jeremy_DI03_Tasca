/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reloj;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JLabel;

/**
 *
 * @author jerem
 */
public class RelojDigital extends JLabel {
    
    public RelojDigital(){
        actualizarTexto(); 
    }
    
    private void actualizarTexto(){
        LocalTime horaActual = LocalTime.now();
        DateTimeFormatter formatHora = DateTimeFormatter.ofPattern("HH:mm:ss");
        String horaTexto = horaActual.format(formatHora);
        setText(horaTexto);;
    }
}
