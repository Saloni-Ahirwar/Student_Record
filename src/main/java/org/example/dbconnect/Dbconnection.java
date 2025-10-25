package org.example.dbconnect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbconnection {

    public static Connection takeConnection(){
        Connection con=null;

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            String path="jdbc:mysql://localhost:3306/library_db";
            String user="root";
            String password="saloni";

            con= DriverManager.getConnection(path,user,password);



        } catch (Exception e) {
           System.out.println(e);
        }
        return  con;
    }

}
