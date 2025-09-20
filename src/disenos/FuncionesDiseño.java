package disenos;


import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author FsysPc
 */
public class FuncionesDiseño {
    
       public ImageIcon crearImagen(String ruta, int ancho, int alto) {
        //obtiene la imagen en la ruta
        ImageIcon original = new ImageIcon(getClass().getResource(ruta)); 
        //escala la imagen para que no sea tan grande
        Image imagen = original.getImage().getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
        //retorna la imagen ya escalada y encontrada
        return new ImageIcon(imagen);
    }
       
       public  JLabel labelNegrita(String texto, int tamaño,Color color) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Arial", Font.BOLD, tamaño)); // Fuente más grande
        label.setForeground(color); 
        return label;
    }
     
    public  int getCentroX(int ancho,int anchoComp  ) {
        return (ancho - anchoComp) / 2;
    }

    public  int getCentroY(int alto,  int altoComp) {
        return (alto - altoComp) / 2;
    }

}
