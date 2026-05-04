
package employee.management.system;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;


public class viewEmployee extends JFrame implements ActionListener{
    JTable table;
    Choice cemployeeId;
    JButton search,print,update,back;
    
    viewEmployee(){
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        table = new JTable();
        cemployeeId = new Choice();
        cemployeeId.setBounds(210,20,150,20);
        add(cemployeeId);
        
        JLabel lvlemp = new JLabel("Search by employee Id :");
        lvlemp.setBounds(50,20,150,20);
        add(lvlemp);
        
        try{
            Conn con = new Conn();
            ResultSet rs = con.s.executeQuery("select * from employeemain");
            while(rs.next()){
               cemployeeId.add(rs.getString("empId")); 
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        try{
            Conn con = new Conn();
            ResultSet rs = con.s.executeQuery("select * from employeemain");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e){
            e.printStackTrace();
        }
        
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0,100,900,600);
        add(jsp);
        
        search = new JButton("Search");
        search.setBounds(20,70,80,20);
        search.addActionListener(this);
        add(search);
        
        print = new JButton("Print");
        print.setBounds(120,70,80,20);
        print.addActionListener(this);
        add(print);
        
        
        update = new JButton("Update");
        update.setBounds(220,70,80,20);
        update.addActionListener(this);
        add(update);
        
         
        back = new JButton("Back");
        back.setBounds(320,70,80,20);
        back.addActionListener(this);
        add(back);
        
        setSize(900,700);
        setLocation(300,100);
        setVisible(true);
        
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()== search){
            
            try{
            Conn c = new Conn();
            String query = "select * from employeemain where \"empId\" ='"+cemployeeId.getSelectedItem()+"'";
            ResultSet rs = c.s.executeQuery(query);
            table.setModel(DbUtils.resultSetToTableModel(rs));
            }catch(Exception e){
                e.printStackTrace();
            }
        
        }else if(ae.getSource()== update){
            
            new updateEmployee(cemployeeId.getSelectedItem());
            setVisible(false);
            
        }else if (ae.getSource() == print){
            try{
            table.print();
            }catch(Exception e){
                e.printStackTrace();
            }
        }else{
            setVisible(false);
            new Home();
        }
    };
    
    public static void main (String [] args){
        new viewEmployee();
    }
    
}
