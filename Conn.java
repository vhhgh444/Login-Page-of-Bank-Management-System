package bank.management.system;

import java.sql.*;


public class Conn {
//    public PreparedStatement s;
Connection c;
    Statement s;
    public Conn(){

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c=DriverManager.getConnection("jdbc:mysql://localhost:3306/bankmanagementsystem","root","anuj@2005");
            s=c.createStatement();
        }
        catch (Exception e){
            System.out.println(e);
        }
    }

}
