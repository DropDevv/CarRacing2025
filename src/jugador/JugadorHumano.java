/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jugador;

import java.awt.event.KeyEvent;

/**
 *
 * @author COCOL2
 */
public class JugadorHumano extends Jugador 
{
    //constructor
    public JugadorHumano(String nombre, int vida, int x, int y, int velocidad, int ancho, int alto) {
        super(nombre, vida, x, y, velocidad, ancho, alto);
    }
    
    //implementación de mover
    @Override
    public void mover()
    {
       
    }
    
    //metodo adicional para mover con teclas
    public void mover(int tecla)
    {
        switch(tecla)
        {
            case KeyEvent.VK_UP -> y -= velocidad;
            case KeyEvent.VK_DOWN -> y += velocidad;
            case KeyEvent.VK_LEFT -> x -= velocidad;
            case KeyEvent.VK_RIGHT -> x += velocidad;
        }
    }
    
}
