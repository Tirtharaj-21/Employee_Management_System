
package employee.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;


public class RemoveEmployee extends JFrame implements ActionListener{
    Choice cEmpId;
    JButton delete,back;
    RemoveEmployee(){
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel lableempId = new JLabel ("Employee Id");
        lableempId.setBounds(50,50,100,30);
        add(lableempId);
        
        cEmpId = new Choice();
        cEmpId.setBounds(200,50,100,30);
        add(cEmpId);
        
        try{
        
            Conn c = new Conn();
            String query = "select * from employeemain ";
            ResultSet rs = c.s.executeQuery(query);
            while(rs.next()){
                cEmpId.add(rs.getString("empId"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
          
        JLabel lableName = new JLabel ("Name");
        lableName.setBounds(50,100,100,30);
        add(lableName);
        
        JLabel lbleName = new JLabel ();
        lbleName.setBounds(200,100,100,30);
        add(lbleName);
        
        JLabel lablePhone = new JLabel ("Phone");
        lablePhone.setBounds(50,150,100,30);
        add(lablePhone);
        
        JLabel lblePhone = new JLabel ();
        lblePhone.setBounds(200,150,100,30);
        add(lblePhone);
        
        JLabel lablemail = new JLabel ("Email Id");
        lablemail.setBounds(50,200,100,30);
        add(lablemail);
        
        JLabel lblemail = new JLabel ();
        lblemail.setBounds(200,200,100,30);
        add(lblemail);
        
        try{
        
            Conn c = new Conn();
            String query = "select * from employeemain where  \"empId\" = '"+cEmpId.getSelectedItem()+"'";
            ResultSet rs = c.s.executeQuery(query);
            while(rs.next()){
                lbleName.setText(rs.getString("name"));
                lblePhone.setText(rs.getString("phone"));
                lblemail.setText(rs.getString("email"));
                
                
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        cEmpId.addItemListener(new ItemListener(){
            public void itemStateChanged (ItemEvent ie){
                 try{
        
                        Conn c = new Conn();
                        String query = "select * from employeemain where  \"empId\" = '"+cEmpId.getSelectedItem()+"'";
                        ResultSet rs = c.s.executeQuery(query);
                        while(rs.next()){
                            lbleName.setText(rs.getString("name"));
                            lblePhone.setText(rs.getString("phone"));
                            lblemail.setText(rs.getString("email"));
                        }
                    }catch(Exception e){
                            e.printStackTrace();
                    }
            }
        });
        
        
        delete = new JButton("Delete");
        delete.setBounds(80,300,100,30);
        delete.setBackground(Color.BLACK);
        delete.setForeground(Color.WHITE);
        delete.addActionListener(this);
        add(delete);
        
        back = new JButton("Back");
        back.setBounds(200,300,100,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/delete.png"));
        Image i2 = i1.getImage().getScaledInstance(600,400, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3); // JLabel always accept imageicon object as a parameter
        image.setBounds(300,10,600,400);
        add(image);
        
        setSize(1000,400);
        setLocation(300,150);
        setVisible(true);
    }
     public void actionPerformed(ActionEvent ae){
      if(ae.getSource() == delete ){
          try{
        
            Conn c = new Conn();
            String query = "delete from employeemain where \"empId\" = '"+cEmpId.getSelectedItem()+"'";
            c.s.executeUpdate(query);
            JOptionPane.showMessageDialog(null,"Employee Information Deleted Successfully");
            setVisible(false);
           
        }catch(Exception e){
            e.printStackTrace();
        }
      }else{
          setVisible(false);
          new Home();
      }
     };
    public static void main(String [] args){
        new RemoveEmployee();
    }
}
