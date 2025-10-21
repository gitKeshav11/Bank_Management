package Bank_Management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Conn {

    Connection c;
    Statement s;

    public Conn() {
        try {
            // Load the MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to the database (make sure 'bankmanagement' exists)
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankmanagement", "root", "Ke$#@v2005");
            s = c.createStatement();

        } catch (Exception e) {
            System.out.print(e);
        }
    }

}
