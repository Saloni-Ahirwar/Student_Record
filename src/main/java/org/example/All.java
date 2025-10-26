package org.example;

import org.example.dbconnect.Dbconnection;

import java.awt.print.Book;
import java.sql.*;
import java.util.List;
import java.util.Scanner;

//import static jdk.javadoc.internal.doclets.formats.html.markup.HtmlStyle.title;


public class All {

    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        try {

            Connection con = Dbconnection.takeConnection();
            Statement st = con.createStatement();

//            String q="insert into books (title,author,genre,price) values('dsa','narshima','data',500)";



            while (true) {
                System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Book");
                System.out.println("2. View All Books");
                System.out.println("3. Search Book");
                System.out.println("4. Update Book");
                System.out.println("5. Delete Book");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");
                int ch = sc.nextInt();

                switch (ch) {
                    case 1 -> {
                        sc.nextLine();
                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();
                        System.out.print("Enter Genre: ");
                        String genre = sc.nextLine();
                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();


                        String q = "INSERT INTO book (title, author, genre, price) VALUES (?, ?, ?, ?)";
                        PreparedStatement ps = con.prepareStatement(q);
                        ps.setString(1, title);
                        ps.setString(2, author);
                        ps.setString(3, genre);
                        ps.setDouble(4, price);

                        int rows = ps.executeUpdate(); // returns number of rows affected
                        if (rows > 0) {
                            System.out.println(" Data inserted successfully!");
                        } else {
                            System.out.println(" Data not inserted, something went wrong!");
                        }
//



                    }

                    case 2 -> {
                        String q="select * from book";
                        ResultSet rs=st.executeQuery(q);
                        boolean found = false;
                        while (rs.next()) {
                            found = true;
                            System.out.println(
                                    rs.getInt("id") + "\t" +
                                            rs.getString("title") + "\t" +
                                            rs.getString("author") + "\t\t" +
                                            rs.getString("genre") + "\t\t" +
                                            rs.getDouble("price")
                            );
                        }

                        if (!found) {
                            System.out.println(" No student records found!");
                        }

                        System.out.println("-----------------------------------------------------------");


                        rs.close();
                        st.close();
//
                    }

                    case 3 -> {


                        sc.nextLine();
                        System.out.print("Enter Book Title or Author to Search: ");
                        String keyword = sc.nextLine();

                        String q = "SELECT * FROM book WHERE title LIKE ? OR author LIKE ?";
                        PreparedStatement ps = con.prepareStatement(q);
                        ps.setString(1,  "%" + keyword + "%" );
                        ps.setString(2,"%" + keyword + "%");

                        ResultSet rs = ps.executeQuery();
                        boolean found = false;

                        System.out.println("\n--- Search Results ---");
                        while (rs.next()) {
                            found = true;
                            System.out.println(
                                    rs.getInt("id") + " | " +
                                            rs.getString("title") + " | " +
                                            rs.getString("author") + " | " +
                                            rs.getString("genre") + " | " +
                                            rs.getDouble("price")
                            );
                        }

                        if (!found) {
                            System.out.println("No books found matching: " + keyword);
                        }

                        rs.close();
                        ps.close();
                    }

                    case 4 -> {
//                        System.out.print("Enter Book ID to Update: ");
//                        int id = sc.nextInt();
//                        sc.nextLine();
//                        System.out.print("New Title: ");
//                        String title = sc.nextLine();
//                        System.out.print("New Author: ");
//                        String author = sc.nextLine();
//                        System.out.print("New Genre: ");
//                        String genre = sc.nextLine();
//                        System.out.print("New Price: ");
//                        double price = sc.nextDouble();


                            System.out.print("Enter Book ID to Update: ");
                            int id = sc.nextInt();
                            sc.nextLine(); // consume newline

                            // Check if book exists first
                            String checkQuery = "SELECT * FROM book WHERE id = ?";
                            PreparedStatement checkPs = con.prepareStatement(checkQuery);
                            checkPs.setInt(1, id);
                            ResultSet rs = checkPs.executeQuery();

                            if (!rs.next()) {
                                System.out.println("No book found with ID: " + id);
                                rs.close();
                                checkPs.close();
                                break;
                            }

                            System.out.println("Current Book Details: " + rs.getString("title") + " by " + rs.getString("author"));
                            rs.close();
                            checkPs.close();

                            // Take new details
                            System.out.print("Enter New Title: ");
                            String title = sc.nextLine();
                            System.out.print("Enter New Author: ");
                            String author = sc.nextLine();
                            System.out.print("Enter New Genre: ");
                            String genre = sc.nextLine();
                            System.out.print("Enter New Price: ");
                            double price = sc.nextDouble();

                            String updateQuery = "UPDATE book SET title=?, author=?, genre=?, price=? WHERE id=?";
                            PreparedStatement ps = con.prepareStatement(updateQuery);
                            ps.setString(1, title);
                            ps.setString(2, author);
                            ps.setString(3, genre);
                            ps.setDouble(4, price);
                            ps.setInt(5, id);

                            int rowsAffected = ps.executeUpdate();

                            if (rowsAffected > 0) {
                                System.out.println(" Book updated successfully!");
                            } else {
                                System.out.println(" Failed to update book.");
                            }

                            ps.close();

                        }




                    case 5 -> {

                        sc.nextLine();
                        System.out.print("Enter book title to Delete: ");
                        String title = sc.nextLine();
                        String q = "DELETE FROM book WHERE title='" +title + "'";


                        int rowsAffected=st.executeUpdate(q);
                        st.execute(q);

                        if(rowsAffected>0){
                            System.out.println(" delete successfully");
                        }else{
                            System.out.println("no record found with this title."+title);

                        }




                    }


                    case 6 -> {
                        System.out.println("Exiting... Bye!");
                        System.exit(0);
                    }

                    default -> System.out.println("Invalid choice!");
                }
            }




        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
