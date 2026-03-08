
import java.sql.*;
public class dbCon {
    public Connection conect(){
        String url ="jdbc:mysql://localhost:3306/employee";
        String user = "root";
        String pass = "deepak##$demon";
        Connection con = null;
        try{
             con = DriverManager.getConnection(url,user,pass);
            System.out.println("Connection successful");

        }
        catch (Exception e){
            System.out.println(e);
        }
        return con;
    }
}
