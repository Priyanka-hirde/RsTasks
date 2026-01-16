import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {

    public static void main(String[] args) {
        String mysqlDriver = "com.mysql.cj.jdbc.Driver";

        String mysqlurl = "jdbc:mysql://localhost:3306/MyProject";
        String userName = "root";
        String password = "Priyanka@123";
        try {
            Class.forName(mysqlDriver);

            Connection con = DriverManager.getConnection(mysqlurl,userName,password);

            System.out.println("Connection Successful..!!");
        }
        catch(Exception e) {
            e.printStackTrace();
        }

    }

}
