
package employee.management.system;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import javax.swing.*;


public class updateEmployee extends JFrame implements ActionListener{
    
    JTextField tfeducation, tffname,tfsal, tfaddress, tfphone, tfaadhar,tfemail, tfDesignation;
    JLabel lblempId;
    JButton add,back;
    String empId ;
    updateEmployee(String empId){
        
        this.empId = empId;
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel ("Update Employee Details");
        heading.setBounds(320, 30,500,50);
        heading.setFont(new Font("SAN_SERIF",Font.BOLD,25));
        
        JLabel labelname = new JLabel("Name");
        labelname.setBounds(50,150,150,30);
        labelname.setFont(new Font("serif",Font.PLAIN,20));
        add(labelname);
        
        JLabel lblname = new JLabel();
        lblname.setBounds(200,150,150,30);
        lblname.setFont(new Font("serif",Font.PLAIN,20));
        add(lblname);
        
      
        JLabel labelfname = new JLabel("Father's Name");
        labelfname.setBounds(400,150,150,30);
        labelfname.setFont(new Font("serif",Font.PLAIN,20));
        add(labelfname);
        
        tffname = new JTextField();
        tffname.setBounds(600,150,150,30);
        add(tffname);
        
        JLabel labeldob = new JLabel("Date of Birth");
        labeldob.setBounds(50,200,150,30);
        labeldob.setFont(new Font("serif",Font.PLAIN,20));
        add(labeldob);
        
        JLabel lbldob = new JLabel();
        lbldob.setBounds(200,200,150,30);
        add(lbldob);
        
        JLabel labelsal = new JLabel("Salary");
        labelsal.setBounds(400,200,150,30);
        labelsal.setFont(new Font("serif",Font.PLAIN,20));
        add(labelsal);
        
        tfsal = new JTextField();
        tfsal.setBounds(600, 200,150,30);
        add(tfsal);
        
        JLabel labelAddress = new JLabel("Address");
        labelAddress.setBounds(50,250,150,30);
        labelAddress.setFont(new Font("serif",Font.PLAIN,20));
        add(labelAddress);
        
        tfaddress = new JTextField ();
        tfaddress.setBounds(200, 250,150,30);
        add(tfaddress);
        
        JLabel labelPhone = new JLabel("Phone No");
        labelPhone.setBounds(400,250,150,30);
        labelPhone.setFont(new Font("serif",Font.PLAIN,20));
        add(labelPhone);
        
        tfphone = new JTextField ();
        tfphone.setBounds(600, 250,150,30);
        add(tfphone);
        
        JLabel labelEmail = new JLabel("Email");
        labelEmail.setBounds(50,300,150,30);
        labelEmail.setFont(new Font("serif",Font.PLAIN,20));
        add(labelEmail);
        
        tfemail = new JTextField();
        tfemail.setBounds(200, 300,150,30);
        add(tfemail);
        
        JLabel labelEducation = new JLabel("Highest Education");
        labelEducation.setBounds(400,300,150,30);
        labelEducation.setFont(new Font("serif",Font.PLAIN,20));
        add(labelEducation);
        
        tfeducation = new JTextField();
        tfeducation.setBounds(600, 300,150,30);
        tfeducation.setBackground(Color.WHITE);
        add(tfeducation);
        
        JLabel labelDesignation = new JLabel("Designation");
        labelDesignation.setBounds(50,350,150,30);
        labelDesignation.setFont(new Font("serif",Font.PLAIN,20));
        add(labelDesignation);
        
        tfDesignation = new JTextField();
        tfDesignation.setBounds(200, 350,150,30);
        add(tfDesignation);
        
        JLabel labelAadharno = new JLabel("Aadhar No");
        labelAadharno.setBounds(400,350,150,30);
        labelAadharno.setFont(new Font("serif",Font.PLAIN,20));
        add(labelAadharno);
        
        JLabel lblAadhar = new JLabel();
        lblAadhar.setBounds(600,350,150,30);
        add(lblAadhar);
        
        JLabel labelempId = new JLabel("EmpId");
        labelempId.setBounds(50,400,150,30);
        labelempId.setFont(new Font("serif",Font.PLAIN,20));
        add(labelempId);
        
        lblempId = new JLabel(); 
        lblempId.setBounds(200,400,150,30);
        lblempId.setFont(new Font("serif",Font.PLAIN,20));
        add(lblempId);
        
        try{
            Conn c = new Conn();
            String query = "select * from employeemain where \"empId\" ='"+empId+"'";
            ResultSet rs = c.s.executeQuery(query);
            while(rs.next()){
                lblname.setText(rs.getString("name"));
                tffname.setText(rs.getString("fname"));
                lbldob.setText(rs.getString("dob"));
                tfsal.setText(rs.getString("salary"));
                tfaddress.setText(rs.getString("address"));
                tfphone.setText(rs.getString("phone"));
                tfemail.setText(rs.getString("email"));
                tfeducation.setText(rs.getString("education"));
                tfDesignation.setText(rs.getString("designation"));
                lblAadhar.setText(rs.getString("aadhar"));
                lblempId.setText(rs.getString("empId"));
            }
        
        }catch(Exception e ){
            e.printStackTrace();
        }
        
        add = new JButton("Update Details");
        add.setBounds(250,550,150,40);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        add(add);
        
        back = new JButton("Back");
        back.setBounds(450,550,150,40);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);
        
        add(heading);
        setSize(900,700);
        setLocation(300,50);
        setVisible(true);
    }
     public void actionPerformed(ActionEvent ae){
     if(ae.getSource() == add){
         String fname = tffname.getText();
         String salary = tfsal.getText();
         String address = tfaddress.getText();
         String phone = tfphone.getText();
         String email = tfemail.getText();
         String education = tfeducation.getText();
         String designation = tfDesignation.getText();
         try{
          Conn c = new Conn();
          String query = "update employeemain set fname = '"+fname+"',salary = '"+salary+"' , address = '"+address+"',phone = '"+phone+"',email ='"+email+"', education = '"+education+"', designation = '"+designation+"' where \"empId\" = '"+empId+"' ";
          c.s.executeUpdate(query);
          JOptionPane.showMessageDialog(null, "Details Updated successfully");
             setVisible(false);
             new Home();
         }catch(Exception e){
         e.printStackTrace();
        }
     }else{
         setVisible(false);
         new viewEmployee();
     }
     };
    public static void main(String [] args){
    new updateEmployee("");
    }
    
    
}
