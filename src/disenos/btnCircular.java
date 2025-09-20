/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package disenos;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JButton;

/**
 *
 * @author FsysPc
 */
public class btnCircular extends JButton{
     private Color colorFondo;
    private Color colorBorde;
    private int grosor;

    public btnCircular(String texto, Color colorFondo, Color colorBorde, int grosor) {
        super(texto);
        this.colorFondo = colorFondo;
        this.colorBorde = colorBorde;
        this.grosor = grosor;

        // Hacemos que el JButton no dibuje su fondo ni borde por defecto
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setOpaque(false);

        // Ajustamos el tamaño preferido según el texto y el radio
        setPreferredSize(new Dimension(80, 80));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();

        // Suavizado
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Dibujar fondo circular
        g2d.setColor(colorFondo);
        g2d.fillOval(0, 0, getWidth(), getHeight());

        // Dibujar borde
        g2d.setColor(colorBorde);
        g2d.setStroke(new BasicStroke(grosor));
        g2d.drawOval(0, 0, getWidth()-1, getHeight()-1);

        // Dibujar el texto centrado
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(getText());
        int textHeight = fm.getAscent();
        g2d.setColor(getForeground());
        g2d.drawString(getText(), (getWidth() - textWidth) / 2, (getHeight() + textHeight) / 2 - 3);

        g2d.dispose();
    }

    @Override
    public boolean contains(int x, int y) {
        // Hacer que el botón solo responda dentro del círculo
        double radio = getWidth() / 2.0;
        double centroX = radio;
        double centroY = radio;
        return Math.pow(x - centroX, 2) + Math.pow(y - centroY, 2) <= Math.pow(radio, 2);
    }
}
