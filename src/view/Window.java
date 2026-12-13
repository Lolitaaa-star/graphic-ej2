/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;
import java.awt.*;
import javax.swing.*;

/**
 *
 * @author lgome
 */
public class Window extends JFrame{
    
    private final Panel panel;
    private static final int WIDTH = 800, HEIGHT = 600; 
    private JButton bSelect, bRotateZR, bRotateZL, bRotateXL, bRotateXR,
            bRotateYR, bRotateYL, bScaleM, bScaleL, bMoveU, bMoveD, bMoveL, bMoveR;
    
    public Window(){
        //Data for the window, the title and the option for closing it 
        setTitle("APGR Line drawing app");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        
        panel = new Panel(WIDTH, HEIGHT);
        add(panel, BorderLayout.CENTER);
        
        //Buttons
        JPanel buttons1 = new JPanel();
        JPanel buttons2 = new JPanel();
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        
        bSelect = new JButton("Select object");
        bRotateZR = new JButton("Rotate Z right");
        bRotateXR = new JButton("Rotate X right");
        bRotateYR = new JButton("Rotate Y right");
        bScaleM = new JButton("+");
        bScaleL = new JButton("-");
        bMoveU= new JButton("UP");
        bMoveD = new JButton("DOWN");
        bMoveL = new JButton("LEFT");
        bMoveR = new JButton("RIGHT");
        bRotateXL = new JButton("Rotate X left");
        bRotateZL = new JButton("Rotate Z left");
        bRotateYL = new JButton("Rotate Y left");
        
        bSelect.setFocusable(false);
        bRotateZR.setFocusable(false);
        bRotateXR.setFocusable(false);
        bRotateYR.setFocusable(false);
        bScaleM.setFocusable(false);
        bScaleL.setFocusable(false);
        bMoveU.setFocusable(false);
        bMoveD.setFocusable(false);
        bMoveL.setFocusable(false);
        bMoveR.setFocusable(false);
        bRotateXL.setFocusable(false);
        bRotateZL.setFocusable(false);
        bRotateYL.setFocusable(false);
        
        buttons1.add(bSelect);
        buttons1.add(bMoveU);
        buttons1.add(bMoveD);
        buttons1.add(bMoveL);
        buttons1.add(bMoveR);
        buttons1.add(bScaleL);
        buttons1.add(bScaleM);
        buttons2.add(bRotateZR);
        buttons2.add(bRotateZL);
        buttons2.add(bRotateXR);
        buttons2.add(bRotateXL);
        buttons2.add(bRotateYR);
        buttons2.add(bRotateYL);
        
        topPanel.add(buttons1);
        topPanel.add(buttons2);
        add(topPanel, BorderLayout.NORTH);
        
        pack(); 
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    public Panel getPanel(){
        return panel;
    }

    /**
     * Method for get the button for changing the mode to Line
     * @return bLine
     */
    public JButton getBSelect(){
        return bSelect;
    }
    
    /**
     * Method for get the button for changing the mode to Polygon
     * @return bPolyg
     */
    public JButton getBRotateZR(){
        return bRotateZR;
    }
    
    /**
     * Method for get the button for changing the window size
     * @return bChangeS
     */
    public JButton getBRotateXR(){
        return bRotateXR;
    }
    
    /**
     * Method for get the button for changing the clear color 
     * @return bChange
     */
    public JButton getBRotateYR(){
        return bRotateYR;
    }
    
    public JButton getBRotateZL(){
        return bRotateZL;
    }
        
    public JButton getBRotateXL(){
        return bRotateXL;
    }
    
    public JButton getBRotateYL(){
        return bRotateYL;
    }
        
    public JButton getBScaleM(){
        return bScaleM;
    }
    
    public JButton getBScaleL(){
        return bScaleL;
    }
        
    public JButton getBMoveU(){
        return bMoveU;
    }
            
    public JButton getBMoveD(){
        return bMoveD;
    }
    
    public JButton getBMoveL(){
        return bMoveL;
    }
    
    public JButton getBMoveR(){
        return bMoveR;
    }
}
