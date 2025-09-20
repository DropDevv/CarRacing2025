/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package disenos;

import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 *
 * @author FsysPc
 */
public class PanelFondo extends JPanel{
    
    private Image fondo;

    public PanelFondo(String ruta) {
        try
        {
            ImageIcon original = new ImageIcon(getClass().getResource(ruta)); 
            this.fondo = original.getImage();
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(this, ex.getMessage(),"Adevertencia",JOptionPane.WARNING_MESSAGE);
        }
        
    }

    //overrida para sobreescribir y poner la img de fondo
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(fondo, 0, 0, getWidth(), getHeight(), this);
    }

}
