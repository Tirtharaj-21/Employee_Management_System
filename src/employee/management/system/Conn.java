
package employee.management.system;


import java.sql.*;
public class Conn {
    Connection conn;
    Statement s;
    
    public Conn(){
        String url = "jdbc:postgresql://localhost:5432/employeemanagement";
        String user = "postgres";
        String password = "root";

        try {
            // Load driver (optional in newer versions)
            Class.forName("org.postgresql.Driver");

            // Create connection
             conn = DriverManager.getConnection(url, user, password);
             s = conn.createStatement();
           
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

