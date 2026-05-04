
package employee.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


public class Splash extends JFrame implements ActionListener{
    Splash(){
    
        getContentPane().setBackground(Color.WHITE); // change the frame background color
        
        JLabel heading = new JLabel("EMPLOYEE MANAGEMENT SYSTEM"); // To add the name, we use JLabel  
        heading.setForeground(Color.red);// set the Font color, we use setForeground
        heading.setFont(new Font("SansSerif",Font.BOLD,60)); // To add the font style and size , we use setFont
        heading.setBounds(80,30,1200,60); // If you dont the setLayout(null) , setBounds will not work.
        add(heading);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/front.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1100, 700, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3); // JLabel always accept imageicon object as a parameter
        image.setBounds(60,100,1050,510);
        add(image);
        
        JButton clickhere = new JButton("CLICK HERE TO CONTINUE");
        clickhere.setBounds(400,400,300,70);
        clickhere.setBackground(Color.BLACK);
        clickhere.setForeground(Color.WHITE);
        clickhere.addActionListener(this);
        image.add(clickhere);
        
        setLayout(null);
        setUndecorated(true); // Remove the header
        setSize(1170,650); // Size the Frame
        setLocation(200,50); // set the position of the frame
        setVisible(true); //To on Visibility
    
         while(true){
            heading.setVisible(false);
             try{
                 Thread.sleep(500);
             }catch(Exception e ){
                 e.printStackTrace();
             }
             heading.setVisible(true);
             try{
                 Thread.sleep(500);
             }catch(Exception e ){
                 e.printStackTrace();
             }
         }
    }
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new Login();
    };
    public static void main(String [] args){
        new Splash ();
    }
}
