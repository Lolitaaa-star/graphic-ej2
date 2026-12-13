/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.objects;

import transforms.Cubic;
import transforms.Mat4;
import transforms.Point3D;

/**
 *
 * @author lgome
 */
//CUBE, CONE, TORUS
public class CurveMesh extends Mesh{
    
    private int steps = 50;
    
    public CurveMesh(Mat4 baseMat, int steps, Point3D... p){
        if(steps < 1)
            return;
        
        this.steps = steps;
        
        // at least 4 control points
        if(p.length >= 4){
        
            Cubic cubic = new Cubic(baseMat, p);
            for(int i=0; i<=this.steps; i++){
                double t = (double) i / this.steps;
                vertxBuffer.add(cubic.compute(t));
            }
            
            for(int i=0; i<this.steps; i++){
                indexBuffer.add(i);
                indexBuffer.add(i+1);
            }    
        }
    }
    
}
