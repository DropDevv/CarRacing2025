/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */    
package Logica;

import java.awt.Rectangle;

/**
 *
 * @author ACER NITRO 5
 */
public class Obstaculo {
    private int x, y;
    private int width, height;
    private int velocidadY;
    
    public Obstaculo(int x, int y, int widht, int height, int velocidadY){
        this.x = x;
        this.y = y;
        this.width = widht;
        this.height = height;
        this.velocidadY = velocidadY;
    }
    
    public void actualizar(){
        y += velocidadY;
    }
    
    public int getX(){return x; }
    public int getY(){ return y;}
    public int getW(){ return width;}
    public int getH(){ return height;}
    
    
    
    public Rectangle obtenerLim(){
        return new Rectangle(x, y, width, height);
    }
    
}
