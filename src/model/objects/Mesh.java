/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.objects;

import java.util.ArrayList;
import java.util.List;
import transforms.*;

/**
 *
 * @author lgome
 */
public class Mesh {
    List<Point3D> vertxBuffer = new ArrayList<>();
    List<Integer> indexBuffer = new ArrayList<>();
    
    int color = 0xFFFFFF; //white
    protected Mat4 model = new Mat4Identity(); //matrix identity
    
    public List<Point3D> getVB(){
        return vertxBuffer;
    }
    
    public List<Integer> getIB(){
        return indexBuffer;
    }
    
    public void setVB(List<Point3D> newVB){
        vertxBuffer = newVB;
    }
    
    public void setModel(Mat4 newModel){
        model = newModel;
    }
    
    public Mat4 getModel(){
        return model;
    }
    
    public void setColor(int color){
        this.color = color;
    }
    
    public int getColor(){
        return color;
    }
}
