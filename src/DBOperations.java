
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DBOperations {

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/MyProject","root","Priyanka@123");
            System.out.println("Connection Successful..!!");
con.setAutoCommit(false);

            PreparedStatement stmt1 = con.prepareStatement("INSERT INTO employee2 values(4,'kasturi','mno@123','Sambhajinagar','9584949944')");
            PreparedStatement stmt2 = con.prepareStatement("INSERT INTO employee2 values(5,'Rani','stu@123','jalana','7483393384')");
            PreparedStatement stmt3 = con.prepareStatement("INSERT INTO employee2 values(7,'Gauri','pqr@123','Nashik','4483929296')");
            PreparedStatement stmt4 = con.prepareStatement("Update employee2 set city= 'Goa' where id ='5'");
            PreparedStatement stmt5 = con.prepareStatement("Delete from employee2 where id ='4'");


            int insertcount = stmt1.executeUpdate();
            insertcount=insertcount+stmt2.executeUpdate();
            insertcount=insertcount+stmt3.executeUpdate();
            int updatecount = stmt4.executeUpdate();
            int deletecount = stmt5.executeUpdate();

            if(insertcount==3&& updatecount>=1&& deletecount>=1)
            {
                con.commit();
            }
            else{
                con.rollback();
            }

            System.out.println( "Total value inserted"+insertcount+ ": ");
            System.out.println( "Total value updated"+updatecount+ ": ");
            System.out.println( "Total value deleted"+deletecount+ ": ");
            con.close();
        }
        catch(Exception e) {
            e.printStackTrace();
        }



    }

}
