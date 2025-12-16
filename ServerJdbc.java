import java.sql.*;
public class ServerJdbc{
    // adding previous chat
    ServerJdbc(String s,projecct p){
        // previous data adding
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            System.out.println(ex.getMessage());
        }
        try{
            String url="jdbc:mysql://localhost:3306/whatsapp";
            String user="root";
            String pass="01042005";
            Connection con= DriverManager.getConnection(url,user,pass);
            Statement stmt=con.createStatement();
            String query="select * from "+s;
            ResultSet rs= stmt.executeQuery(query);
            while(rs.next()){
                p.t1.append(rs.getString("chats"));
                p.t1.append("\n");
            }
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // deleting the row
    ServerJdbc(String s){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            System.out.println(ex.getMessage());
        }
        try{
            String url="jdbc:mysql://localhost:3306/whatsapp";
            String user="root";
            String pass="01042005";
            Connection con=DriverManager.getConnection(url,user,pass);
            Statement stmt=con.createStatement();
            String query="delete from "+s;
            stmt.executeUpdate(query);
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }
    // insert the chats in mysql
    ServerJdbc(String s,String n) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            System.out.println(ex.getMessage());
        }
        try{
            String url="jdbc:mysql://localhost:3306/whatsapp";
            String user="root";
            String pass="01042005";
            Connection con=DriverManager.getConnection(url,user,pass);
            Statement stmt=con.createStatement();
            String query="insert into "+n+" values('"+s+"');";
            int rows=stmt.executeUpdate(query);
        }
         catch (SQLException e) {
             System.out.println(e.getMessage());
        }

    }

    public static void main(String[] args) {

    }
}
