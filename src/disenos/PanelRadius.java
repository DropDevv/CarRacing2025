package disenos;


import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author FsysPc
 */
     public class PanelRadius extends JPanel {
         
      private int cornerRadius;
    private Color borderColor;
    private int borderGrueso;

    public PanelRadius(int radius, Color backgroundColor, Color borderColor, int borderGrueso) {
        this.cornerRadius = radius;
        this.borderColor = borderColor;
        this.borderGrueso = borderGrueso;
        setBackground(backgroundColor);
        setOpaque(false); // Para que se vea bien el borde redondeado
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Dimension arcs = new Dimension(cornerRadius, cornerRadius);
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Fondo redondeado
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), arcs.width, arcs.height);

        // Borde redondeado
        if (borderGrueso > 0) {
            g2.setStroke(new BasicStroke(borderGrueso));
            g2.setColor(borderColor);
            g2.drawRoundRect(
                borderGrueso / 2,
                borderGrueso / 2,
                getWidth() - borderGrueso,
                getHeight() - borderGrueso,
                arcs.width,
                arcs.height
            );
        }

        g2.dispose();
    }

}