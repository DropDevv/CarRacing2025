/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pantallas;

import Logica.Juego;
import Logica.Obstaculo;
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;
import jugador.Jugador;

/**
 *
 * @author FsysPc
 */
public class PanelJuego extends JPanel {
    private Juego juego;

    public PanelJuego(Juego juego) {
        this.juego = juego;
        setOpaque(false); 
        setLayout(null);  
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // dibujar obstáculos
        g.setColor(Color.GRAY);
        if (juego != null) {
            for (Obstaculo o : juego.obtenerObstaculos()) {
                g.fillRect(o.getX(), o.getY(), o.getW(), o.getH());
            }

            // mostrar vidas
//            g.setColor(Color.BLACK);
//            int yPos = 20;
//            for (Jugador j : juego.obtenerJugadores()) {
//                g.drawString(j.getNombre() + " vidas: " + j.getVida(), 10, yPos);
//                yPos += 20;
//            }
        }
    }
}
