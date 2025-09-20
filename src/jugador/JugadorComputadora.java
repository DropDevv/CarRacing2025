/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jugador;
import java.util.Random;

/**
 *
 * @author COCOL2
 */
public class JugadorComputadora extends Jugador 
{
    private Random rand = new Random();
    
    //constructor
    public JugadorComputadora(String nombre, int vida, int x, int y, int velocidad, int ancho, int alto)
    {
        super(nombre, vida, x, y, velocidad, ancho, alto);
    }
    
    @Override
    public void mover()
    {
        int direccion = rand.nextInt(4);
        
        switch(direccion)
        {
            case 0: y -= velocidad; break;
            case 1: y += velocidad; break;
            case 2: x -= velocidad; break;
            case 3: x += velocidad; break;
        }
    }
    
}
