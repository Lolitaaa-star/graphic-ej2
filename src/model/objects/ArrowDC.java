/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.objects;

import transforms.Point3D;

/**
 *
 * @author lgome
 */
public class ArrowDC extends Mesh{
    
    public ArrowDC(){
        Point3D p1 = new Point3D();
        Point3D p2 = new Point3D(400, 300, 0);
        Point3D p3 = new Point3D(450, 200, 0);
        Point3D p4 = new Point3D(450, 600, 0);
        Point3D p5 = new Point3D(500, 400, 0);
        
        vertxBuffer.add(p1); //0
        vertxBuffer.add(p2); //1
        vertxBuffer.add(p3); //2
        vertxBuffer.add(p4); //3
        vertxBuffer.add(p5); //4
        
        //p1-p2
        indexBuffer.add(0);
        indexBuffer.add(1);
        //p3-p4
        indexBuffer.add(2);
        indexBuffer.add(3);
        //p3-p5
        indexBuffer.add(2);
        indexBuffer.add(4);
        //p4-p5
        indexBuffer.add(3);
        indexBuffer.add(4);
    }
}
