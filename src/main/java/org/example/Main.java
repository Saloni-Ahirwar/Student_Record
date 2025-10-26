package org.example;

import org.example.dbconnect.Dbconnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {

        try {

            Connection con = Dbconnection.takeConnection();
            Statement st = con.createStatement();


            String q="insert into books (title,author,genre,price) values('dsa','narshima','data',500)";
            st.execute(q);
            con.close();

            System.out.println("saloni ahirwar");
        } catch (SQLException e) {
           System.out.println(e);
        }
    }
}