package org.example;

import org.example.dbconnect.Dbconnection;

import java.sql.*;
import java.util.Scanner;

public class School {
    public  static void main (String [] args) {
        Scanner sc=new Scanner(System.in);
        try {

//           1 Register driver class
            Class.forName("com.mysql.cj.jdbc.Driver");

//           create connection
            String path = "jdbc:mysql://localhost:3306/school";
            String username = "root";
            String password = "saloni";
            Connection con = DriverManager.getConnection(path, username, password);

            try {



                Statement st = con.createStatement();

//            String q="insert into books (title,author,genre,price) values('dsa','narshima','data',500)";



                while (true) {
                    System.out.println("\n===== Student Record Management System =====");
                    System.out.println("1. Add Student ");
                    System.out.println("2. View All Student");
                    System.out.println("3. Search Student");
                    System.out.println("4. Update Student");
                    System.out.println("5. Delete Student Record");
                    System.out.println("6. Exit");
                    System.out.print("Enter your choice: ");
                    int ch = sc.nextInt();

                    switch (ch) {
                        case 1 -> {
                            sc.nextLine();
                            System.out.print("Enter name: ");
                            String name = sc.nextLine();
                            System.out.print("Enter standard: ");
                            int standard = sc.nextInt();
                            System.out.print("Enter subject: ");
                            String genre = sc.nextLine();
                            System.out.print("Enter rollno: ");



                            String q="insert into student (name,standard,subject,rollno) values('saloni',11,'PCMB',1150)";
                            st.execute(q);
                            con.close();

                        }

                        case 2 -> {
                            String q = "select * from books";

                            ResultSet rs =st.executeQuery(q);
                            while(rs.next()){
                                System.out.println(rs.getInt("id")+" "+rs.getString("title")+" "+rs.getString("author")+" "+rs.getString("genre")+" "+rs.getDouble("price"));
                            }

                            rs.close();
                            st.close();
                            con.close();
                        }

                        case 3 -> {

//                        System.out.print("New Price: ");
//                        double price = sc.nextDouble();
//
//                        String q = "select * from books where price=499";
//
//
//                        ResultSet rs =st.executeQuery(q);
//                        while(rs.next()){
//                            System.out.println(rs.getInt("id")+" "+rs.getString("title")+" "+rs.getString("author")+" "+rs.getString("genre")+" "+rs.getDouble("price"));
//                        }
//
//                        rs.close();
//                        st.close();
//                        con.close();

                            sc.nextLine();
                            System.out.print("Enter Book Title or Author to Search: ");
                            String keyword = sc.nextLine();

                            String q = "SELECT * FROM books WHERE title LIKE ? OR author LIKE ?";
                            PreparedStatement ps = con.prepareStatement(q);
                            ps.setString(1,  keyword );
                            ps.setString(2, keyword );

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
                            String checkQuery = "SELECT * FROM books WHERE id = ?";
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

                            String updateQuery = "UPDATE books SET title=?, author=?, genre=?, price=? WHERE id=?";
                            PreparedStatement ps = con.prepareStatement(updateQuery);
                            ps.setString(1, title);
                            ps.setString(2, author);
                            ps.setString(3, genre);
                            ps.setDouble(4, price);
                            ps.setInt(5, id);

                            int rowsAffected = ps.executeUpdate();

                            if (rowsAffected > 0) {
                                System.out.println("✅ Book updated successfully!");
                            } else {
                                System.out.println("❌ Failed to update book.");
                            }

                            ps.close();
                            con.close();
                        }




                        case 5 -> {
                            System.out.print("Enter Book title to Delete: ");
                            String title = sc.next();
                            String q = "delete from books where title="+title;

                            int rowsAffected=st.executeUpdate(q);
                            st.execute(q);

                            if(rowsAffected>0){
                                System.out.println(" delete successfully");
                            }else{
                                System.out.println("no record found with title."+title);

                            }

                            con.close();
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



            if (con != null)
                System.out.println("connection established");
            else
                System.out.print("connection is not stablished");

//            3.create  statement object
            String query = "insert into student(name,class,subject ,rollno) values('james' ,11,'pcb',123)";
            Statement st = con.createStatement();

//            4 query execution

            st.execute(query);
            System.out.println("data stored");
            con.close();
        } catch (Exception e) {
            System.out.println(e);

        }
    }
}
