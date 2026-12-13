/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.objects;

import transforms.Cubic;
import transforms.Point3D;

/**
 *
 * @author lgome
 */
public class FergusonCurve extends CurveMesh{
    
    public FergusonCurve(int steps, Point3D... p) {
        super(Cubic.FERGUSON, steps, p);
    }
    
    
}