/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jugador;

/**
 *
 * @author COCOL2
 */
public abstract class Jugador 
{
    //atributos comunes
    protected String nombre;
    protected int vida;
    protected int x, y;
    protected int velocidad;
    protected int ancho, alto;
    
    //constructor
    public Jugador(String nombre, int vida, int x, int y, int velocidad, int ancho, int alto)
    {
        this.nombre=nombre;
        this.vida=vida;
        this.x=x;
        this.y=y;
        this.velocidad=velocidad;
        this.ancho=ancho;
        this.alto=alto;
    }
    
    //metodo bastracto implementado diferente para humano y computadora
    public abstract void mover();
    
    //restar vida
    public void recibirDaño()
    {
        vida--;
    }
    
    //revisar si sigue vivo
    public boolean estarVivo()
    {
        return vida>0;
    }
    
    //getters y setters
    public String getNombre() {return nombre; }
    public int getVida(){return vida; }
    public int getX(){return x; }
    public int getY(){return y; }
    public int getAncho() {return ancho; }
    public int getAlto(){return alto; }
    
    public void setX(int x) {this.x=x; }
    public void setY(int y) {this.y = y; }
    
}
