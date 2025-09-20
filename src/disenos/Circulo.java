/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package disenos;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 *
 * @author FsysPc
 */
public class Circulo extends JPanel{
     private int x, y, radio, grosor;
    private Color color,colorBorde;

    // Constructor parametrizado
    public Circulo(int x, int y, int radio, Color color,Color colorBorde,int grosor,Color colorFondo) {
        this.x = x;
        this.y = y;
        this.radio = radio;
        this.color = color;
        this.colorBorde = colorBorde;
        this.grosor = grosor;
        setBackground(colorFondo);
    }
    
     @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Cambiamos a Graphics2D para más control
        Graphics2D g2d = (Graphics2D) g;
        

        // Dibujar un círculo (x, y, ancho, alto)
        // ancho y alto tienen que ser igualitos
        g2d.setColor(color);
        g2d.fillOval(x, y, radio*2, radio*2); 
        // g2d.drawOval(50, 50, 100, 100); // solo el borde
        
        //borde
        g2d.setColor(colorBorde);
        g2d.setStroke(new BasicStroke(grosor));
        g2d.drawOval(x, y, radio * 2, radio * 2);
    }
}
