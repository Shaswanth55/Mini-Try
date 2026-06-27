import java.util.*;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== UNIVERSITY MANAGEMENT SYSTEM =====");
        System.out.println("1. Student Login");
        System.out.println("2. Faculty Login");
        System.out.print("Enter Choice : ");
        int choice = sc.nextInt();
        sc.nextLine();

        // Student Login
        if(choice == 1) {

            System.out.print("Enter Student ID : ");
            String id = sc.nextLine();

            System.out.print("Enter Password : ");
            String pass = sc.nextLine();

            if(id.equals("cse123") && pass.equals("xxxx")) {

                System.out.println("\nLogin Successful!");

                System.out.println("\n===== STUDENT DETAILS =====");
                System.out.println("Student ID   : 23CSE001");
                System.out.println("Name         : Arun Kumar");
                System.out.println("Department   : CSE");
                System.out.println("Year         : III");
                System.out.println("Phone        : 9876543210");
                System.out.println("Course       : Java Programming");
                System.out.println("Semester Mark: 92");
                System.out.println("Grade        : A");

            } else {

                System.out.println("Invalid Student ID or Password");
            }
        }

        // Faculty Login
        else if(choice == 2) {

            System.out.print("Enter Faculty ID : ");
            String id = sc.nextLine();

            System.out.print("Enter Password : ");
            String pass = sc.nextLine();

            if(id.equals("Fac123") && pass.equals("xyxy")) {

                System.out.println("\nLogin Successful!");

                System.out.println("\n===== FACULTY DETAILS =====");
                System.out.println("Faculty ID : FAC101");
                System.out.println("Name       : professor V.karthi");
                System.out.println("Department : CSE");
                System.out.println("Subject    : Java Programming");
                System.out.println("Experience : 10 Years");
                System.out.println("Email      : karthi@university.edu");

            } else {

                System.out.println("Invalid Faculty ID or Password");
            }
        }

        else {
            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}