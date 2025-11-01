package electricity.billing.system;

import java.sql.*;

public class database {
    Connection connection;
    Statement statement;

    public database() {
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/Bill_system1", "root", "root@1234");
            statement = connection.createStatement();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
