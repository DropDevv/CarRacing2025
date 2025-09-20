/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import jugador.Jugador;

/**
 *
 * @author ACER NITRO 5
 */
public class Juego {
    private final List<Obstaculo> obstaculos = new ArrayList<>();
    private final List<Jugador> jugadores;
    private final Random rand = new Random();
    
    private final int anchoPantalla;
    private final int altoPantalla;
    private final int carreteraX;
    private final int carreteraWidth;
    
    public Juego(List<Jugador> jugadores, int anchoPantalla, int altoPantalla,  int carreteraX, int carreteraWidth){
        this.jugadores = jugadores;
        this.anchoPantalla = anchoPantalla;
        this.altoPantalla = altoPantalla;
        this.carreteraX = carreteraX;
        this.carreteraWidth = carreteraWidth;
    }
    
    //Genera un obstáculo en la parte superior
    public void generarObstaculo(){
        int minWidth = 30, maxWidth = 80;
        int minHeight = 20, maxHeight = 50;
        
        int w = rand.nextInt(maxWidth - minWidth) + minWidth;
        int h = rand.nextInt(maxHeight - minHeight) + minHeight;
        
        int posicionX = carreteraX + rand.nextInt(Math.max(1, carreteraWidth - w));
        int posicionY = -h;
        
        int velocidad = rand.nextInt(5)+2; // 2 a 6
        
        Obstaculo o = new Obstaculo(posicionX, posicionY, w, h, velocidad);
        obstaculos.add(o);
    }
    
    public void actualizar(){
        //Mover bostáculos
        try {
           //Mover jugadores
            for (Jugador j : jugadores) {
                j.mover();
            }
            
            //Actualizar obstáculos
            Iterator<Obstaculo> itObstaculos = obstaculos.iterator();
            while (itObstaculos.hasNext()) {     
                Obstaculo o = itObstaculos.next();
                o.actualizar();
                
                //Eliminar si sale de la pantalla
                if (o.getY() > altoPantalla) {
                    itObstaculos.remove();
                    continue;
                }
                
                //Colisiones
                boolean eliminado = false;
                for (Jugador j : jugadores) {
                    Rectangle rectJ = obtenerLimJugador(j);
                    if (o.obtenerLim().intersects(rectJ)) {
                        j.recibirDaño();
                        System.out.println(j.getNombre() + " chocó conun obstáculo. Vidas: " + j.getVida());
                        eliminado = true;
                    } else{
                           //Depuración opcional: ver posiciones
                           System.out.println("Jugador " + j.getNombre() + 
                           " en (" + j.getX() + "," + j.getY() + 
                           "), obstáculo en (" + o.getX() + "," + o.getY() + ")");
                    }
                }
                //Si hubo al menos un choque, se elimina el obstáculo
                if (eliminado) {
                    itObstaculos.remove();
                }
            }
        } catch (Exception e) {
            System.out.println("Error al actualizar el juego: " + e.getMessage());
            e.printStackTrace();
            
        }
        /*Iterator<Obstaculo> itObstaculos = obstaculos.iterator();
        while (itObstaculos.hasNext()) {    
            Obstaculo o = itObstaculos.next();
            o.actualizar();
            if (o.getY() > altoPantalla) {
                itObstaculos.remove();
                continue;
            }
            
            //Colisiones con jugadores
            for (Jugador j : jugadores) {
                j.mover(); //Mueve humano y computadora
                Rectangle rectJ = obtenerLimJugador(j);
                if (o.obtenerLim().intersects(rectJ)) {
                    j.recibirDaño();
                    System.out.println(j.getNombre() + " chocó con un obstáculo." + j.getVida());
                    itObstaculos.remove();
                    break;
                }
            }
        }*/
    }
    
    //Revisa fin del juego
    public boolean finDeJuego(){
        int vivos = 0;
        for (Jugador j : jugadores) {
            if (j.estarVivo()) vivos++;
        }
        return vivos <= 1;
    }
    
    public Jugador obtenerGanador(){
        // si queda uno vivo, ese es el ganador
        Jugador vivo = null;
        int vivos = 0;
        for (Jugador j : jugadores) {
            if (j.estarVivo()) {
                vivo = j;
                vivos++;
            }
        }
        if (vivos == 1) return vivo;
        if (vivos == 0) return null;

        // si aún hay varios, gana el que tenga más vidas
        Jugador mejor = jugadores.get(0);
        for (Jugador j : jugadores) {
            if (j.getVida() > mejor.getVida()) {
                mejor = j;
            }
        }
        return mejor;
    }
    
    public List<Obstaculo> obtenerObstaculos(){
        return obstaculos;
    }
    
    public List<Jugador> obtenerJugadores() {
    return jugadores;
}
    
    private Rectangle obtenerLimJugador(Jugador j){
        return new Rectangle(j.getX(), j.getY(), j.getAncho(), j.getAlto());
    }
    
}
