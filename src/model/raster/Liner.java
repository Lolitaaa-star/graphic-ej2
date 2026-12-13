/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.raster;
import transforms.*;
/**
 *
 * @author lgome
 */
public abstract class Liner {
    //algoritmos naive, DDA, bresenhma, antialiase, dotted, etc...
    
    Raster raster;
    int color; //color de la linea
    
    public Liner(Raster raster){
        this.raster = raster;
        color = 0xFFFFFF; // white
    }
    
    protected abstract void rasterized(int x1, int y1, int x2, int y2);
    
    //method overload HACER LOS TRES
    public void drawLine(int x1, int y1, int x2, int y2){
        rasterized(x1, y1, x2, y2);
    } 
    
    public void drawLine(Point2D a, Point2D b){
        rasterized((int)a.getX(), (int)a.getY(), (int)b.getX(), (int)b.getY());
    }
    
    public void drawLine(Vec3D line1, Vec3D line2){
        Vec3D subBA = line2.sub(line1);
        rasterized(0, 0, (int)subBA.getX(), (int)subBA.getY());
    }
    
    public void changeColor(int color){
        this.color = color;
    }
}
