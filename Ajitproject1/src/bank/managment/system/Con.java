package bank.managment.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Con {
    public Connection connection;
    public Statement statement;

    public Con() {
        try {
            // Load MySQL driver (optional for JDBC 4+, but good practice)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to DB
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankSystem", "root", "ajit3128");
            statement = connection.createStatement();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
