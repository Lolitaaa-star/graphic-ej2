
import transforms.*;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lgome
 */
public class Test {
    public static void main(String[] args){
        Point2D a = new Point2D();
        Point2D b = new Point2D(4, 3);
        
        Vec2D ab = new Vec2D(
                b.getX() - a.getX(),
                b.getY() - a.getY());
        
        IO.println(a);
        IO.println(b);
        IO.println(ab);
        
    }
}
