/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import model.objects.Axis;
import model.objects.Mesh;
import model.raster.Liner;
import transforms.Mat4;
import transforms.Point3D;
import transforms.Vec3D;

/**
 *
 * @author lgome
 */
public class Renderer3D {
    
    Liner liner;
    Mat4 view, proj;
    
    public Renderer3D(Liner liner){
        this.liner = liner;
    }
    
    public void setView(Mat4 view){
        this.view = view;
    }
    
    public void setProj(Mat4 proj){
        this.proj = proj;
    }
    
    public Mat4 getView(){
        return view;
    }
    
    public Mat4 getProj(){
        return proj;
    }
    
    public void render(Mesh mesh){
        for(int i = 0; i < mesh.getIB().size()-1; i+=2) {

            //get each point
            int index1 = mesh.getIB().get(i);
            int index2 = mesh.getIB().get((i+1));

            Point3D aEndpoint = mesh.getVB().get(index1);
            Point3D bEndpoint = mesh.getVB().get(index2);

            
            //MVP TRANSFORMATION = Point * model matrix * view matrix * proyect matrix
            aEndpoint = aEndpoint.mul(mesh.getModel()).mul(view).mul(proj);
            bEndpoint = bEndpoint.mul(mesh.getModel()).mul(view).mul(proj);
            
            
            if(isInView(aEndpoint, bEndpoint)){

                // dehomog, check if w is not 0
                if(aEndpoint.dehomog().isEmpty() || bEndpoint.dehomog().isEmpty()) {
                    return;
                }

                Vec3D a = new Vec3D(aEndpoint.dehomog().get());
                Vec3D b = new Vec3D(bEndpoint.dehomog().get());

                Vec3D aTransformed = transformToWindow(a);
                Vec3D bTransformed = transformToWindow(b);
                liner.changeColor(mesh.getColor());   
                liner.drawLine(
                    (int) Math.round(aTransformed.getX()),
                    (int) Math.round(aTransformed.getY()),
                    (int) Math.round(bTransformed.getX()),
                    (int) Math.round(bTransformed.getY())
                );
            }

        }
    }
    
    public void showAxis(Axis axis){
        for(int i = 0; i < axis.getIB().size()-1; i+=2) {

            //get each point
            int index1 = axis.getIB().get(i);
            int index2 = axis.getIB().get((i+1));

            Point3D aEndpoint = axis.getVB().get(index1);
            Point3D bEndpoint = axis.getVB().get(index2);
            
            aEndpoint = aEndpoint.mul(axis.getModel()).mul(view).mul(proj);
            bEndpoint = bEndpoint.mul(axis.getModel()).mul(view).mul(proj);
            
            if(isInView(aEndpoint, bEndpoint)){

                // dehomog, check if w is not 0
                if(aEndpoint.dehomog().isEmpty() || bEndpoint.dehomog().isEmpty()) {
                    return;
                }

                Vec3D a = new Vec3D(aEndpoint.dehomog().get());
                Vec3D b = new Vec3D(bEndpoint.dehomog().get());

                Vec3D aTransformed = transformToWindow(a);
                Vec3D bTransformed = transformToWindow(b);
                int iColor=-1;
                if(index2 == 1)
                    iColor = 0;
                if(index2 == 2)
                    iColor = 1;
                if(index2 == 3)
                    iColor = 2;
                int color = axis.getColor(iColor);
                liner.changeColor(color);
                
                liner.drawLine(
                    (int) Math.round(aTransformed.getX()),
                    (int) Math.round(aTransformed.getY()),
                    (int) Math.round(bTransformed.getX()),
                    (int) Math.round(bTransformed.getY())
                );
            }

        }
        liner.changeColor(0xffffff);
    }
    
    public Vec3D transformToWindow(Vec3D a) {
        int w = 800; // send from controller
        int h = 600; // send from controller
        
        Vec3D v1 = new Vec3D(1,-1,1);
        Vec3D v2 = new Vec3D(1,1,0);
        Vec3D v3 = new Vec3D((w-1.0)/2, (h-1.0)/2, 1);
        
        //a = (a * v1) + (v2) * (v3);
        Vec3D mulAV1 = a.mul(v1);
        Vec3D addAV2 = mulAV1.add(v2);
        Vec3D mulAV3 = addAV2.mul(v3);
        
        return mulAV3;

    }
    
    private boolean isInView(Point3D a, Point3D b){
       // check w for each plane    
       boolean isInA = true;
       boolean isInB = true;
       double w = a.getW(); //controller mirar
       
        // a.getX() >= -w && a.getX() <= w
        // a.getY() >= -w && a.getY() <= w
        // a.getZ() >= 0 && a.getZ() <= w
        if((!(a.getX() >= -w && a.getX() <= w) || !(a.getY() >= -w && a.getY() <= w) || !(a.getZ() >= 0 && a.getZ() <= w)))
            isInA = false;
        
        if((!(b.getX() >= -w && b.getX() <= w) || !(b.getY() >= -w && b.getY() <= w) || !(b.getZ() >= 0 && b.getZ() <= w)))
            isInB = false;

        return isInA && isInB;
    }
}
