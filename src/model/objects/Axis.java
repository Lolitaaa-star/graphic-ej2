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
public class Axis extends Mesh{
    
    //x-red (0,0,0) to (2,0,0)
    //y-green (0,0,0) to (0,2,0)
    //z-blue (0,0,0) to (0,0,2)
    int[] colors = {0xff0000, 0x00ff00, 0x0000ff};
    
    public Axis(){
        Point3D org = new Point3D(0, 0, 0);
        Point3D x = new Point3D(2, 0, 0);
        Point3D y = new Point3D(0, 2, 0);
        Point3D z = new Point3D(0, 0, 2);
        
        vertxBuffer.add(org); //0
        vertxBuffer.add(x);   //1
        vertxBuffer.add(y);   //2
        vertxBuffer.add(z);   //3
        
        //org - x
        indexBuffer.add(0);
        indexBuffer.add(1);
        //org - y
        indexBuffer.add(0);
        indexBuffer.add(2);
        //org - z
        indexBuffer.add(0);
        indexBuffer.add(3);
    }
    
    public int getColor(int index){
        return colors[index];
    }
    
}
