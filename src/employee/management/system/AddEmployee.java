
package employee.management.system;

import java.awt.*;
import javax.swing.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;
public class AddEmployee extends JFrame implements ActionListener{
    
    JTextField tfname, tffname, tfAddress,tfPhone,tfAadharno,tfEmail,tfsal,tfDesignation;
    JLabel lblempId;
    JDateChooser dcdob;
    JButton add,back;
    JComboBox cbeducation;
    Random ran = new Random();
    int num = ran.nextInt(999999);
    
    AddEmployee(){
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel ("Add Employee Details");
        heading.setBounds(320, 30,500,50);
        heading.setFont(new Font("SAN_SERIF",Font.BOLD,25));
        
        JLabel labelname = new JLabel("Name");
        labelname.setBounds(50,150,150,30);
        labelname.setFont(new Font("serif",Font.PLAIN,20));
        add(labelname);
        
        tfname = new JTextField();
        tfname.setBounds(200, 150,150,30);
        add(tfname);
        
        JLabel labelfname = new JLabel("Father's Name");
        labelfname.setBounds(400,150,150,30);
        labelfname.setFont(new Font("serif",Font.PLAIN,20));
        add(labelfname);
        
        tffname = new JTextField();
        tffname.setBounds(600, 150,150,30);
        add(tffname);
        
        JLabel labeldob = new JLabel("Date of Birth");
        labeldob.setBounds(50,200,150,30);
        labeldob.setFont(new Font("serif",Font.PLAIN,20));
        add(labeldob);
        
        dcdob = new JDateChooser();
        dcdob.setBounds(200,200,150,30);
        add(dcdob);
        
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
        
        tfAddress = new JTextField();
        tfAddress.setBounds(200, 250,150,30);
        add(tfAddress);
        
        JLabel labelPhone = new JLabel("Phone No");
        labelPhone.setBounds(400,250,150,30);
        labelPhone.setFont(new Font("serif",Font.PLAIN,20));
        add(labelPhone);
        
        tfPhone = new JTextField();
        tfPhone.setBounds(600, 250,150,30);
        add(tfPhone);
        
        JLabel labelEmail = new JLabel("Email");
        labelEmail.setBounds(50,300,150,30);
        labelEmail.setFont(new Font("serif",Font.PLAIN,20));
        add(labelEmail);
        
        tfEmail = new JTextField();
        tfEmail.setBounds(200, 300,150,30);
        add(tfEmail);
        
        JLabel labelEducation = new JLabel("Highest Education");
        labelEducation.setBounds(400,300,150,30);
        labelEducation.setFont(new Font("serif",Font.PLAIN,20));
        add(labelEducation);
        
        String courses []={"BBA","BCA","BTECH","B.COM","BSC","BA","MCA","MBA","MA","MTECH","MSC"};
        cbeducation = new JComboBox(courses);
        cbeducation.setBounds(600, 300,150,30);
        cbeducation.setBackground(Color.WHITE);
        add(cbeducation);
        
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
        
        tfAadharno = new JTextField();
        tfAadharno.setBounds(600, 350,150,30);
        add(tfAadharno);
        
        JLabel labelempId = new JLabel("EmpId");
        labelempId.setBounds(50,400,150,30);
        labelempId.setFont(new Font("serif",Font.PLAIN,20));
        add(labelempId);
        
        lblempId = new JLabel("" + num); //convert the number into string
        lblempId.setBounds(200,400,150,30);
        lblempId.setFont(new Font("serif",Font.PLAIN,20));
        add(lblempId);
        
        add = new JButton("Add Employee");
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
             String name = tfname.getText();
             String fname = tffname.getText();
             String dob = ((JTextField) dcdob.getDateEditor().getUiComponent()).getText();
             String salary = tfsal.getText();
             String address = tfAddress.getText();
             String designation = tfDesignation.getText();
             String email = tfEmail.getText();
             String aadhar = tfAadharno.getText();
             String phone = tfPhone.getText();
             String empId = lblempId.getText();
             String education = (String)cbeducation.getSelectedItem();
             
             try{
                 Conn conn = new Conn();
                 String query = "Insert into employeemain values ('"+name+"','"+fname+"','"+dob+"',"
                         + "'"+salary+"','"+address+"','"+phone+"','"+email+"','"+education+"','"+designation+"','"+aadhar+"','"+empId+"') ";
                 
                 conn.s.executeUpdate(query);
                 JOptionPane.showMessageDialog(null,"Details added successfully");
                 setVisible(false);
                 new Home();
             }catch(Exception e ){
                 e.printStackTrace();
             }
             
             
         }else{
             setVisible(false);
             new Home();
         }
     };
     

    public static void main (String []args){
        new AddEmployee();
    }
}
