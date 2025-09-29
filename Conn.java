
package travel.management.system;

//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.Statement;
import java.sql.*;

public class Conn {
    Connection c;
    Statement s;

    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");  // Load MySQL driver
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/TravelManagementSystem?useSSL=false&serverTimeZone=UTC","root", "CSM@1630");
            
            s = c.createStatement();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



