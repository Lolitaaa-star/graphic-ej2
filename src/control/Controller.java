/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.SwingUtilities;
import model.objects.*;
import model.raster.*;
import view.*;
import model.Renderer3D;
import model.raster.GraphicLiner;
import transforms.Camera;
import transforms.Mat4;
import transforms.Mat4OrthoRH;
import transforms.Mat4PerspRH;
import transforms.Mat4RotX;
import transforms.Mat4RotY;
import transforms.Mat4RotZ;
import transforms.Mat4Scale;
import transforms.Mat4Transl;
import transforms.Point3D;
import transforms.Vec3D;

/**
 *
 * @author lgome
 */
//METHOD TO IDENTIFY THE OBJECT TO SELECT IT, LIKE AN AREA TU CLICK IN IT, WHEN CLICK CHANGE COLOR
//CAMERA MOVE WITH WSAD, QE, SHIFT, CTRL
public class Controller {

    Axis axis;
    Mesh arrow, object, cube, cone, torus, butterfly;
    CoonsCurve curveCube;
    FergusonCurve curveCone;
   BezierCurve curveTorus;
    Renderer3D renderer3D;
    Liner liner;
    Camera camera;
    Mat4 proj;
    int oldX = 0, oldY = 0;
    List<String> lastAction = new ArrayList<>();
    boolean selecting = false, globalChange = true;

    public Controller(Panel panel, Window window) {
        panel.getRaster().clear();

        initObjects((RasterBI) panel.getRaster());

        initListeners(panel,(RasterBI) panel.getRaster(), window);

    }

    private void initListeners(Panel panel, RasterBI img, Window window) {
        
        panel.setFocusable(true);
        panel.requestFocusInWindow();
        
        //BUTTONS 
        //Select an object 
        window.getBSelect().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                selecting = true; 
            }
        }
        );
        
        //ROTATION
        //  Z RIGHT
        window.getBRotateZR().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                object.setModel(applyTrans(object.getModel(), new Mat4RotZ(Math.toRadians(45))));
                repaint(panel);
                lastAction.add("ZR");
                IO.println("OBJECT ROTATED TO THE Z RIGHT");
            }
        });

        // Z LEFT
        window.getBRotateZL().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                object.setModel(applyTrans(object.getModel(), new Mat4RotZ(Math.toRadians(-45))));
                repaint(panel);
                lastAction.add("ZL");
                IO.println("OBJECT ROTATED TO THE Z LEFT");
            }
        });
        
        //  X RIGHT
        window.getBRotateXR().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                object.setModel(applyTrans(object.getModel(), (new Mat4RotX(Math.toRadians(45)))));
 
                repaint(panel);
                lastAction.add("XR");
                IO.println("OBJECT ROTATED TO THE X RIGHT"); 
            }
        }
        );
        
        //  X LEFT
        window.getBRotateXL().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                object.setModel(applyTrans(object.getModel(), (new Mat4RotX(Math.toRadians(-45)))));
 
                repaint(panel);
                lastAction.add("XL");
                IO.println("OBJECT ROTATED TO THE X LEFT");
            }
        }
        );
        
        //  Y RIGHT
        window.getBRotateYR().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                object.setModel(applyTrans(object.getModel(), (new Mat4RotY(Math.toRadians(45)))));
 
                repaint(panel);
                lastAction.add("YR");
                IO.println("OBJECT ROTATED TO THE Y RIGHT"); 
            }
        }
        );
        
        //  Y LEFT
        window.getBRotateYL().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                object.setModel(applyTrans(object.getModel(), (new Mat4RotY(Math.toRadians(-45)))));
 
                repaint(panel);
                lastAction.add("YL");
                IO.println("OBJECT ROTATED TO THE Y LEFT");; 
            }
        }
        );
        
        //SCALE
        //  BIGGER
        window.getBScaleM().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                object.setModel(applyTrans(object.getModel(), (new Mat4Scale(2))));
 
                repaint(panel);
                lastAction.add("B");
                IO.println("OBJECT BIGGER");
            }
        }
        );
        
        //  SMALLER
        window.getBScaleL().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                object.setModel(applyTrans(object.getModel(), (new Mat4Scale(0.5))));
 
                repaint(panel);
                lastAction.add("B");
                IO.println("OBJECT SMALLER");
            }
        }
        );
        
        //TRANSLATION
        //  UP
        window.getBMoveU().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                object.setModel(object.getModel().mul(new Mat4Transl(0.1,0,0)));
                       
                repaint(panel);
                lastAction.add("U");
                IO.println("OBJECT MOVED UP");
            }
        }
        );
        
        //  DOWN
        window.getBMoveD().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                object.setModel(object.getModel().mul(new Mat4Transl(-0.1,0,0)));
                       
                repaint(panel);
                lastAction.add("D");
                IO.println("OBJECT MOVED DOWN"); 
            }
        }
        );
        
        //  LEFT
        window.getBMoveL().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                object.setModel(object.getModel().mul(new Mat4Transl(0,0.1,0)));
                       
                repaint(panel);
                lastAction.add("L");
                IO.println("OBJECT MOVED LEFT"); 
            }
        }
        );
        
        //  RIGHT
        window.getBMoveR().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                object.setModel(object.getModel().mul(new Mat4Transl(0,-0.1,0)));
                       
                repaint(panel);
                lastAction.add("R");
                IO.println("OBJECT MOVED RIGHT");
            }
        }
        );
        
         panel.setFocusable(true);
        panel.requestFocusInWindow();
        
        //MOVE THE CAMERA BY CLICKING THE SCENE
        panel.addMouseListener(new MouseAdapter(){
            
            @Override
            public void mousePressed(MouseEvent e){
                super.mousePressed(e);
                oldX = e.getX();
                oldY = e.getY();
                if (selecting) {
                    Mesh found = selectObject(e.getX(), e.getY(), panel);
                    if (found != null) {
                        object = found;
                        object.setColor(0xff0000);
                        repaint(panel);
                        System.out.println("Objeto seleccionado");
        
                    } else {
                        System.out.println("No has seleccionado nada");
                    }
                    selecting = false;
                }   
               
            }
        });
        
        panel.addMouseMotionListener(new MouseAdapter(){
            @Override
            public void mouseDragged(MouseEvent e){
                super.mouseDragged(e);
                if(SwingUtilities.isLeftMouseButton(e)){
                    
                    int dx = e.getX() - oldX;
                    int dy = e.getY() - oldY;
                    
                    oldX = e.getX();
                    oldY = e.getY();
                    
                    int w = panel.getRaster().getWidth();
                    int h = panel.getRaster().getHeight();
                    
                    // azimuth - width 180 deg = PI FOR ROTATION
                    double azimuth = camera.getAzimuth() - (Math.PI/2 * dx)/w;
                    
                    // zenith - height 
                    double zenith = camera.getZenith() - ((Math.PI/2) * dy)/h ;
                    
                    camera = camera.withAzimuth(azimuth).withZenith(zenith);;
                    renderer3D.setView(camera.getViewMatrix());
                    repaint(panel);
                }
            }
        });
        
         panel.setFocusable(true);
        panel.requestFocusInWindow();
        
       panel.addKeyListener(new KeyAdapter() {
           @Override
           public void keyPressed(KeyEvent e) {
               super.keyPressed(e);
               
               switch (e.getKeyCode()) {
                    //CHANGE THE PROYECTION O -> ORTHO P -> PERSPECTIVE con el proj poner uno u otro
                   case KeyEvent.VK_O ->{
                       proj = new Mat4OrthoRH(4, 3, 0.1, 30);
                       renderer3D.setProj(proj);
                       repaint(panel);
                       IO.println("PROYECTION ORTHO");
                   }
                   case KeyEvent.VK_P ->{
                       proj = new Mat4PerspRH(Math.toRadians(60), (double)img.getHeight()/img.getWidth(), 0.7, 60);
                       renderer3D.setProj(proj);
                       repaint(panel);
                       IO.println("PROYECTION PERSPECTIVE");
                   }
                   
                   //CHANGE GLOBAL OR LOCALY CHANGE
                   //local
                   case KeyEvent.VK_L ->{
                       globalChange = false;
                       IO.println("CHANGES ARE NOW LOCAL");
                   }
                   //global
                   case KeyEvent.VK_G ->{
                       globalChange = true;
                       IO.println("CHANGES ARE NOW GLOBAL");
                   }
                   
                   //CHANGE IN THE CAMARA
                   //-y
                   case KeyEvent.VK_D ->{
                       Vec3D newMove = camera.getEye().add(new Vec3D(0.0, -0.1, 0.0));
                       camera = new Camera(newMove, Math.toRadians(0), Math.toRadians(-40), 2.0, true);
        
                        renderer3D.setView(camera.getViewMatrix());
                        repaint(panel);
                   }
                   //x
                   case KeyEvent.VK_W ->{
                       Vec3D newMove = camera.getEye().add(new Vec3D(0.1, 0.0, 0.0));
                       camera = new Camera(newMove, Math.toRadians(0), Math.toRadians(-40), 2.0, true);
        
                        renderer3D.setView(camera.getViewMatrix());
                        repaint(panel);
                   }
                   //y
                   case KeyEvent.VK_A ->{
                       Vec3D newMove = camera.getEye().add(new Vec3D(0.0, 0.1, 0.0));
                       camera = new Camera(newMove, Math.toRadians(0), Math.toRadians(-40), 2.0, true);
        
                       renderer3D.setView(camera.getViewMatrix());
                       repaint(panel);
                   }
                   //-x
                   case KeyEvent.VK_S ->{
                       Vec3D newMove = camera.getEye().add(new Vec3D(-0.1, 0.0, 0.0));
                       camera = new Camera(newMove, Math.toRadians(0), Math.toRadians(-40), 2.0, true);
        
                       renderer3D.setView(camera.getViewMatrix());
                       repaint(panel);
                   }
                   //ROTATE CAMERA
                   //left
                   case KeyEvent.VK_Q ->{
                       double az = camera.getAzimuth() + Math.toRadians(-1);
                       camera = new Camera(camera.getEye(), az, Math.toRadians(-40), 2.0, true);
        
                       renderer3D.setView(camera.getViewMatrix());
                       repaint(panel);
                   }
                   //right
                   case KeyEvent.VK_E ->{
                       double az = camera.getAzimuth() + Math.toRadians(1);
                       camera = new Camera(camera.getEye(), az, Math.toRadians(-40), 2.0, true);
        
                       renderer3D.setView(camera.getViewMatrix());
                       repaint(panel);
                   }
                   //up
                    case KeyEvent.VK_SHIFT ->{
                       double ze = camera.getZenith() + Math.toRadians(1);
                       camera = new Camera(camera.getEye(), Math.toRadians(0), ze, 2.0, true);
        
                       renderer3D.setView(camera.getViewMatrix());
                       repaint(panel);
                   }
                    //dowm
                    case KeyEvent.VK_CONTROL ->{
                        double ze = camera.getZenith() + Math.toRadians(-1);
                        camera = new Camera(camera.getEye(), Math.toRadians(0), ze, 2.0, true);
        
                       renderer3D.setView(camera.getViewMatrix());
                       repaint(panel);
                   }
                   
                   //original camara
                   case KeyEvent.VK_ENTER ->{
                       camera = new Camera(new Vec3D(-3.0, 0.0, 3.0), Math.toRadians(0), Math.toRadians(-40), 2.0, true);
                       
                       renderer3D.setView(camera.getViewMatrix());
                       repaint(panel);
                   }
                    
                    //eliminate everything
                    case KeyEvent.VK_C->{
                        Mesh realArrow = new Arrow();
                        panel.getRaster().clear();
                       
                       renderer3D.render(realArrow); 
                       renderer3D.render(cube);
                       renderer3D.showAxis(axis);
                       arrow = new Arrow(); 
                    }
                    //eliminate last action
                    case KeyEvent.VK_BACK_SPACE ->{
                        IO.println("ACTION REMOVED");
                        if(lastAction.size() == 0) {
                            IO.println("No more actions to eliminate");
                            return;}
                        switch(lastAction.getLast()){
                            case "ZR" ->{
                                object.setModel(object.getModel().mul(new Mat4RotZ(Math.toRadians(-45))));
                                repaint(panel);
                                lastAction.removeLast();
                            }
                            case "ZL" ->{
                                object.setModel(object.getModel().mul(new Mat4RotZ(Math.toRadians(45))));
                                repaint(panel);
                                lastAction.removeLast();
                            }
                            case "XR" ->{
                                object.setModel(object.getModel().mul(new Mat4RotX(Math.toRadians(-45))));
                                repaint(panel);
                                lastAction.removeLast();
                            }
                            case "XL" ->{
                                object.setModel(object.getModel().mul(new Mat4RotX(Math.toRadians(45))));
                                repaint(panel);
                                lastAction.removeLast();
                            }
                            case "YR" ->{
                                object.setModel(object.getModel().mul(new Mat4RotY(Math.toRadians(-45))));
                                repaint(panel);
                                lastAction.removeLast();
                            }
                            case "YL" ->{
                                object.setModel(object.getModel().mul(new Mat4RotY(Math.toRadians(45))));
                                repaint(panel);
                                lastAction.removeLast();
                            }
                            case "L" ->{
                                object.setModel(object.getModel().mul(new Mat4Transl(0.1,0,0)));
                                repaint(panel);
                                lastAction.removeLast();
                            }
                            case "R" ->{
                                object.setModel(object.getModel().mul(new Mat4Transl(-0.1,0,0)));
                                repaint(panel);
                                lastAction.removeLast();
                            }
                            case "U" ->{
                                object.setModel(object.getModel().mul(new Mat4Transl(0,-0.1,0)));
                                repaint(panel);
                                lastAction.removeLast();
                            }
                            case "D" ->{
                                object.setModel(object.getModel().mul(new Mat4Transl(0,0.1,0)));
                                repaint(panel);
                                lastAction.removeLast();
                            }
                            case "B" ->{
                                object.setModel(object.getModel().mul(new Mat4Scale(0.5)));
                                repaint(panel);
                                lastAction.removeLast();
                            }
                            case "V" ->{
                                object.setModel(object.getModel().mul(new Mat4Scale(2)));
                                repaint(panel);
                                lastAction.removeLast();
                            }
                        }
                    }
               }
           }
       });
       
       
    }

    private Mat4 applyTrans(Mat4 model, Mat4 transform){
        if(!globalChange){
            return model.mul(transform);
        }
        if(globalChange){
            return transform.mul(model);
        }
        
        return null;
    }
    
    private Point3D butterflyCurve(double t) {

        double r = Math.exp(Math.sin(t))
            - 2 * Math.cos(4 * t)
            + Math.pow(Math.sin((2 * t - Math.PI) / 24), 5);
        double scale = 0.2;

        double x = scale * r * Math.sin(t);
        double y = scale * r * Math.cos(t);

        return new Point3D(x, y, 0);
    }
    
    private void initObjects(RasterBI img) {
        proj = new Mat4OrthoRH(4, 3, 0.1, 30);
        
        liner = new GraphicLiner(img);
        renderer3D = new Renderer3D(liner);

        camera = new Camera(new Vec3D(-3.0, 0.0, 3.0), Math.toRadians(0), Math.toRadians(-40), 2.0, true);
        
        renderer3D.setView(camera.getViewMatrix());
        renderer3D.setProj(proj);
        
        arrow = new Arrow();
        cube = new Mesh();
        cone = new Mesh();
        torus = new Mesh();
        
        //CREATION OF THE OBJECT
        //CUBIC
        // 8 vertices of the cube
        cube.getVB().add(new Point3D(1.5, 1.5, -0.3));
        cube.getVB().add(new Point3D( 2.0, 1.5, -0.3));
        cube.getVB().add(new Point3D( 2.0,  2.0, -0.3));
        cube.getVB().add(new Point3D(1.5,  2.0, -0.3));

        cube.getVB().add(new Point3D(1.5, 1.5,  0.3));
        cube.getVB().add(new Point3D( 2.0, 1.5,  0.3));
        cube.getVB().add(new Point3D( 2.0,  2.0,  0.3));
        cube.getVB().add(new Point3D(1.5,  2.0,  0.3));
        
        int[] indCubic = {
            0, 1,  1, 2,  2, 3,  3, 0,
            4, 5,  5, 6,  6, 7,  7, 4,
            0, 4,  1, 5,  2, 6,  3, 7
        };

        for (int i : indCubic) 
            cube.getIB().add(i);
        

        // oposite points
        Point3D p0Cu = cube.getVB().get(0);
        Point3D p3Cu = cube.getVB().get(6);

        //intermidiary points
        Point3D p1Cu = new Point3D(1.2, 2.3, -0.8);
        Point3D p2Cu = new Point3D(2.4, 1.2,  0.8);
        
        curveCube = new CoonsCurve(50, p0Cu, p1Cu, p2Cu, p3Cu);
        
        curveCube.setModel(cube.getModel());
        renderer3D.render(curveCube);

        //CONE
        // high point
        cone.getVB().add(new Point3D(0.0, -1.3, 1.0)); //0

        // Base for cone in base to the high point
        double coorX = 0.0, coorY = -1.3, coorZ = 0.0, radius = 0.5;
        int segments = 15;

        for (int i = 0; i < segments; i++) {
            double angle = 2.0 * Math.PI * i / segments;
            double x = coorX + radius * Math.cos(angle);
            double y = coorY + radius * Math.sin(angle);
            cone.getVB().add(new Point3D(x, y, coorZ));
        }   

        int[] indCone = {
            0, 1, 0, 2, 0, 3, 0, 4,
            0, 5, 0, 6, 0, 7, 0, 8,
            0, 9, 0, 10, 0, 11, 0, 12,
            0, 13, 0, 14, 0, 15,
            1, 2, 2, 3, 3, 4, 4, 5,
            5, 6, 6, 7, 7, 8, 8, 9,
            9, 10, 10, 11, 11, 12, 12, 13,
            13, 14, 14, 15, 15, 1
        };

        //oposite points
        Point3D p0Co = cone.getVB().get(0);
        Point3D p3Co = cone.getVB().get(8);
        
        //intermidate
        Point3D p1Co = new Point3D(1.4,  0.6, -0.4);
        Point3D p2Co = new Point3D(-1.2, -1.3,  0.8);
        
        curveCone = new FergusonCurve(50, p0Co, p3Co, p1Co, p2Co);
        
        curveCone.setModel(cone.getModel());
        renderer3D.render(curveCone);
        
        for (int i : indCone) 
            cone.getIB().add(i);
        
        //TORUS
        double cx = 1.0;
        double cy = -1.0;
        double cz = 0.7;

        int rings = 5;
        int seg = 16;

        //5 circules in a ratio from -PI/2 to PI/2 
        for (int i = 0; i < rings; i++) {
            double v = -Math.PI / 2.0 + Math.PI * i / (rings - 1);
            double rad = 0.2 + 0.2 * Math.cos(v);
            double z = cz + 0.1 * Math.sin(v);

            for (int j = 0; j < seg; j++) {
                double u = 2.0 * Math.PI * j / seg;
                double x = cx + rad * Math.cos(u);
                double y = cy + rad * Math.sin(u);
                torus.getVB().add(new Point3D(x, y, z));
            }
        }
        
        int[] indTorus = {
            // --- LÍNEAS HORIZONTALES (ANILLOS) ---
            // Circule 1 (0 - 15)
            0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8,
            8, 9, 9, 10, 10, 11, 11, 12, 12, 13, 13, 14, 14, 15, 15, 0,

            // Circule 2 (16 - 31)
            16, 17, 17, 18, 18, 19, 19, 20, 20, 21, 21, 22, 22, 23, 23, 24,
            24, 25, 25, 26, 26, 27, 27, 28, 28, 29, 29, 30, 30, 31, 31, 16,

            // Circule 3 (32 - 47)
            32, 33, 33, 34, 34, 35, 35, 36, 36, 37, 37, 38, 38, 39, 39, 40,
            40, 41, 41, 42, 42, 43, 43, 44, 44, 45, 45, 46, 46, 47, 47, 32,

            // Circule 4 (48 - 63)
            48, 49, 49, 50, 50, 51, 51, 52, 52, 53, 53, 54, 54, 55, 55, 56,
            56, 57, 57, 58, 58, 59, 59, 60, 60, 61, 61, 62, 62, 63, 63, 48,

            // Circule 5 (64 - 79)
            64, 65, 65, 66, 66, 67, 67, 68, 68, 69, 69, 70, 70, 71, 71, 72,
            72, 73, 73, 74, 74, 75, 75, 76, 76, 77, 77, 78, 78, 79, 79, 64,

            // connections
            // cirucle 1 and 2
            0, 16, 1, 17, 2, 18, 3, 19, 4, 20, 5, 21, 6, 22, 7, 23,
            8, 24, 9, 25, 10, 26, 11, 27, 12, 28, 13, 29, 14, 30, 15, 31,

            // circule 2 and 3
            16, 32, 17, 33, 18, 34, 19, 35, 20, 36, 21, 37, 22, 38, 23, 39,
            24, 40, 25, 41, 26, 42, 27, 43, 28, 44, 29, 45, 30, 46, 31, 47,

            // cirucle 3 and 4
            32, 48, 33, 49, 34, 50, 35, 51, 36, 52, 37, 53, 38, 54, 39, 55,
            40, 56, 41, 57, 42, 58, 43, 59, 44, 60, 45, 61, 46, 62, 47, 63,

            // circule 4 and 5
            48, 64, 49, 65, 50, 66, 51, 67, 52, 68, 53, 69, 54, 70, 55, 71,
            56, 72, 57, 73, 58, 74, 59, 75, 60, 76, 61, 77, 62, 78, 63, 79
        };

        
        for (int i : indTorus) 
            torus.getIB().add(i);
        
        // Definimos los 4 puntos de control
        Point3D p0To = torus.getVB().get(75);
        Point3D p1To = new Point3D(1.0, -1.0, 0.7);
        Point3D p2To = new Point3D(1.0, -1.0, 0.0);
        Point3D p3To = torus.getVB().get(0);

        curveTorus = new BezierCurve(50, p0To, p1To, p2To, p3To);
        
        curveTorus.setModel(torus.getModel());
        renderer3D.render(curveTorus);
        
        
        //PARAMETRIC CURVE
        //butterfly
        butterfly = new Mesh();
        for (double t = 0; t <= 12 * Math.PI; t += 0.01) 
            butterfly.getVB().add(butterflyCurve(t));
        
        for (int i = 0; i < butterfly.getVB().size() - 1; i++){
            butterfly.getIB().add(i);
            butterfly.getIB().add(i + 1);
        }
        renderer3D.render(butterfly);

        object=torus;
        renderer3D.render(cone); 
        renderer3D.render(cube);
        renderer3D.render(torus);
        axis = new Axis();
        renderer3D.showAxis(axis);
    }

    public void repaint(Panel panel){
        panel.getRaster().clear();
        
        renderer3D.render(cone); 
        renderer3D.render(cube);
        renderer3D.render(torus);
        renderer3D.showAxis(axis);
        curveCube.setModel(cube.getModel());
        renderer3D.render(curveCube);
        curveCone.setModel(cone.getModel());
        renderer3D.render(curveCone);
        curveTorus.setModel(torus.getModel());
        renderer3D.render(curveTorus);
        renderer3D.render(butterfly);
        
        panel.repaint();
    }
    

    public Mesh selectObject(double x, double y, Panel panel) {
        cube.setColor(0xffffff);
        cone.setColor(0xffffff);
        torus.setColor(0xffffff);

        Mat4 viewProj = camera.getViewMatrix().mul(proj);

        if (isPointInProjectedBounds(x, y, cube, viewProj)) {
            return cube;
        }

        if (isPointInProjectedBounds(x, y, cone, viewProj)) {
            return cone;
        }

        if (isPointInProjectedBounds(x, y, torus, viewProj)) {
            return torus;
        }

        return null;
    }

private boolean isPointInProjectedBounds(double px, double py, Mesh mesh, Mat4 viewProj) {
    if (mesh == null || mesh.getVB() == null || mesh.getVB().isEmpty()) 
        return false;

    Mat4 mvp = mesh.getModel().mul(viewProj);
    
    double minX = Double.POSITIVE_INFINITY, maxX = Double.NEGATIVE_INFINITY;
    double minY = Double.POSITIVE_INFINITY, maxY = Double.NEGATIVE_INFINITY;
    boolean anyValid = false;

    //for each point of the object we search the min x and y and also the max x and y
    //to see if the points of the parameter are beetwen them
    for (Point3D p : mesh.getVB()) {
        double[] pt = projectToScreen(p, mvp);
        if (pt == null) continue;
        anyValid = true;
        if (pt[0] < minX) minX = pt[0];
        if (pt[0] > maxX) maxX = pt[0];
        if (pt[1] < minY) minY = pt[1];
        if (pt[1] > maxY) maxY = pt[1];
    }

    if (!anyValid) 
        return false;

    return px >= minX && px <= maxX && py >= minY && py <= maxY;
}

    //get the values for the screen of the coordinates of the point
    public double[] projectToScreen(Point3D p, Mat4 mvp) {
        Point3D clip = p.mul(mvp);
        if (clip.dehomog().isEmpty()) 
            return null;
    
        Vec3D ndc = new Vec3D(clip.dehomog().get());
        Vec3D win = renderer3D.transformToWindow(ndc);
        return new double[]{win.getX(), win.getY()};
    }

}