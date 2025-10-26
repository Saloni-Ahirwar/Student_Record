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
                            sc.nextLine();
                            System.out.print("Enter subject: ");
                            String subject = sc.nextLine();
                            System.out.print("Enter rollno: ");
                            int rollno = sc.nextInt();


//                            String q="insert into student (name,standard,subject,rollno) values('saloni',11,'PCMB',1150)";


                            String q = "INSERT INTO student (name, standard, subject, rollno) VALUES (?, ?, ?, ?)";
                            PreparedStatement ps = con.prepareStatement(q);
                            ps.setString(1, name);
                            ps.setInt(2, standard);
                            ps.setString(3, subject);
                            ps.setInt(4, rollno);

                            int rows = ps.executeUpdate(); // returns number of rows affected
                            if (rows > 0) {
                                System.out.println(" Data inserted successfully!");
                            } else {
                                System.out.println(" Data not inserted, something went wrong!");
                            }
//                            con.close();


                        }

                        case 2 -> {



//
//                            String q="select * from student";
//                            ResultSet rs=st.executeQuery(q);
//
//                            while(rs.next()){
//                                System.out.print(rs.getString(1)+"\t");
//                                System.out.print(rs.getString("name")+"\t");
//                                System.out.print(rs.getString("standard")+"\t");
//                                System.out.print(rs.getString("subject")+"\t");
//                                System.out.print(rs.getString("rollno")+"\t");
//                                System.out.println();
//
//                            }



                            String q="select * from student";
                            ResultSet rs=st.executeQuery(q);
                            boolean found = false;
                            while (rs.next()) {
                                found = true;
                                System.out.println(
                                        rs.getInt("id") + "\t" +
                                                rs.getString("name") + "\t" +
                                                rs.getInt("standard") + "\t\t" +
                                                rs.getString("subject") + "\t\t" +
                                                rs.getInt("rollno")
                                );
                            }

                            if (!found) {
                                System.out.println(" No student records found!");
                            }

                            System.out.println("-----------------------------------------------------------");


                            rs.close();
                            st.close();
//                 con.close();
                        }

                        case 3 -> {


                            sc.nextLine();
                            System.out.print("Enter Student name or Roll no. to Search: ");
                            String keyword = sc.nextLine();

                            String q = "SELECT * FROM student WHERE name LIKE ? OR rollno LIKE ?";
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
                                                rs.getString("name") + " | " +
                                                rs.getString("standard") + " | " +
                                                rs.getString("subject") + " | " +
                                                rs.getInt("rollno")
                                );
                            }

                            if (!found) {
                                System.out.println("No student  matching to your given record: " + keyword);
                            }

                            rs.close();
                            ps.close();
                        }

                        case 4 -> {




                            System.out.print("Enter Book ID to Update: ");
                            int id = sc.nextInt();
                            sc.nextLine();


                            String checkQuery = "SELECT * FROM student WHERE id = ?";
                            PreparedStatement checkPs = con.prepareStatement(checkQuery);
                            checkPs.setInt(1, id);
                            ResultSet rs = checkPs.executeQuery();

                            if (!rs.next()) {
                                System.out.println("No student found with ID: " + id);
                                rs.close();
                                checkPs.close();
                                break;
                            }

                            System.out.println("Current student Details: " +  rs.getString("name") +"|"+   rs.getInt("standard") + " | " +
                                    rs.getString("subject") + " | " +
                                    rs.getInt("rollno"));
                            rs.close();
                            checkPs.close();

                            // Take new details
                            System.out.print("Enter New Name: ");
                            String name = sc.nextLine();
                            System.out.print("Enter New standard: ");
                            String standard = sc.nextLine();
                            System.out.print("Enter New subject: ");
                            String subject = sc.nextLine();
                            System.out.print("Enter New Rollno: ");
                           int rollno= sc.nextInt();

                            String updateQuery = "UPDATE student SET name=?, standard=?, subject=?, rollno=? WHERE id=?";
                            PreparedStatement ps = con.prepareStatement(updateQuery);
                            ps.setString(1, name);
                            ps.setString(2, standard);
                            ps.setString(3, subject);
                            ps.setDouble(4, rollno);
                            ps.setInt(5, id);

                            int rowsAffected = ps.executeUpdate();

                            if (rowsAffected > 0) {
                                System.out.println("Record update Successfully");
                            } else {
                                System.out.println("Failed to update student record.");
                            }

                            ps.close();

                        }




                        case 5 -> {

                            sc.nextLine();
                            System.out.print("Enter student name to Delete: ");
                            String name = sc.nextLine();
                            String q = "DELETE FROM student WHERE name='" + name + "'";


                            int rowsAffected=st.executeUpdate(q);
                            st.execute(q);

                            if(rowsAffected>0){
                                System.out.println(" delete successfully");
                            }else{
                                System.out.println("no record found with this name."+name);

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



//            if (con != null)
//                System.out.println("connection established");
//            else
//                System.out.print("connection is not stablished");

//            3.create  statement object
//            String query = "insert into student(name,class,subject ,rollno) values('james' ,11,'pcb',123)";
//            Statement st = con.createStatement();

//            4 query execution

//            st.execute(query);
//            System.out.println("data stored");
            con.close();
        } catch (Exception e) {
            System.out.println(e);

        }
    }
}
