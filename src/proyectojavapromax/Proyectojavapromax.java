/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectojavapromax;

import javax.swing.*;
import java.awt.*;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import java.awt.Image;


public class Proyectojavapromax {


   public static void iiii(){
    
    JFrame frame = new JFrame("Yippie");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400,400);
        frame.setResizable(false);
       frame.setLocationRelativeTo(null);
        
        ImageIcon imagen = new ImageIcon("src/Proyectojavapromax/ola.gif");
        JLabel fondo1= new JLabel(imagen);
        //fondo1.setLocation(0, 0);
        //fondo1.setSize(320, 320); <--- esto es lo mismo que en la linea 30
        
        fondo1.setBounds(0,0,320,320);
        frame.add(fondo1);
        fondo1.setVisible(true);
       //ponerlo siempre hasta el final
       frame.setVisible(true);


}
    
    
    public static void main(String[] args) {
        
        int edad;
        String nombre; 
        
        nombre=JOptionPane.showInputDialog(null, "ingresa tu nombre :D", "when haces tus momazos en jpane",JOptionPane.INFORMATION_MESSAGE);
        edad=Integer.parseInt(JOptionPane.showInputDialog(null,"ingresa tu edad", "el futuro es hoy oiste viejo",JOptionPane.INFORMATION_MESSAGE));
        
        JOptionPane.showMessageDialog(null, "hola " + edad + " tu edad es: "+ nombre,"but te terminan baneando",JOptionPane.INFORMATION_MESSAGE);
        JOptionPane.showMessageDialog(null, "YIPIEEEE", "oh, mi lente de contacto",JOptionPane.INFORMATION_MESSAGE);
               
        iiii();
        
    }
    
}

