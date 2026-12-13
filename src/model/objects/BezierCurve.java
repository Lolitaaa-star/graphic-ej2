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
public class BezierCurve extends CurveMesh{
    
    public BezierCurve(int steps, Point3D... p) {
        super(Cubic.BEZIER, steps, p);
    }
    
    
}
