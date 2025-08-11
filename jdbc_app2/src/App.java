import Dao.StudentDaoImplement;
import Helper.QueryBuilder;
import model.Student;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class App {


    public static void main(String[] args) {
        System.out.println("Main Execution");
        Scanner sc = new Scanner(System.in);
        StudentDaoImplement std = new StudentDaoImplement();


        System.out.println("Select an operation to perform");
        System.out.println("1.insert \n2.getById \n3.update \n4.delete \n5.getAll");
        System.out.print("Choose operation: ");
        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1: {
                // insert
                createStudent(sc, std);
                break;
            }
            case 2: {
                // getById
                getStudentById(sc, std);
                break;
            }
            case 3: {
                // Update
                updateStudent(sc, std);
                break;
            }
            case 4: {
                // delete
                deleteStudentById(sc, std);
                break;
            }
            case 5: {
                // getAll
                getAllStudent(std);
                break;
            }
            default: {
                System.out.println("Enter correct query");
                break;
            }
        }
    }

    private static void getAllStudent(StudentDaoImplement std) {
        List<Student> list = std.getAllStudent();
        for (Student student : list) {
            System.out.println(student);
        }
    }

    private static void deleteStudentById(Scanner sc, StudentDaoImplement std) {
        System.out.print("Enter the id: ");
        int id = sc.nextInt();
        boolean val = std.deleteStudent(id);
        System.out.println(val ? "student deleted successfully" : "OOPs !! something went wrong");
    }

    private static void updateStudent(Scanner sc, StudentDaoImplement std) {
        System.out.print("Enter the id: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter the new name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter the new age: ");
        int age = sc.nextInt();

        boolean val = std.updateStudent(id, name, age);
        System.out.println(val ? "student updated successfully" : "OOPs !! something went wrong");
    }

    private static void getStudentById(Scanner sc, StudentDaoImplement std) {
        System.out.print("Enter the id: ");
        int id = sc.nextInt();
        Student student = std.getStudentById(id);
        System.out.println(student.toString());
    }

    private static void createStudent(Scanner sc, StudentDaoImplement std) {
        System.out.print("Enter the name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter the age: ");
        int age = sc.nextInt();

        boolean val = std.createStudent(name, age);
        System.out.println(val ? "student created successfully" : "OOPs !! something went wrong");
    }
}
