package employee.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conn {
    
    public Connection connection;
    public Statement statement;

    public Conn(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = System.getProperty(
                "employee.db.url",
                "jdbc:mysql://localhost:3306/employeemanagement?useSSL=false&allowPublicKeyRetrieval=true"
            );
            String user = System.getProperty("employee.db.user", "root");
            String password = System.getProperty("employee.db.password", "");
            connection = DriverManager.getConnection(
                url,
                user,
                password
            );
            statement=connection.createStatement();
        } catch (ClassNotFoundException | SQLException e) {
            throw new IllegalStateException(
                "Unable to connect to the employee database. "
                + "Set employee.db.url, employee.db.user and employee.db.password if needed.",
                e
            );
        }
    }

    public void close() {
        try {
            if (statement != null) statement.close();
        } catch (SQLException ignored) {
        }
        try {
            if (connection != null) connection.close();
        } catch (SQLException ignored) {
        }
    }
} 
