package com.main;

import java.util.Scanner;

import com.dao.StudentDAO;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n===== STUDENT REGISTRY MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input. Enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter age: ");
                    int age = Integer.parseInt(sc.nextLine());

                    dao.addStudent(name, email, age);
                    break;

                case 2:
                    dao.getAllStudents();
                    break;

                case 3:
                    System.out.print("Enter student ID: ");
                    int searchId = Integer.parseInt(sc.nextLine());
                    dao.getStudentById(searchId);
                    break;

                case 4:
                    System.out.print("Enter student ID to update: ");
                    int updateId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter new email: ");
                    String newEmail = sc.nextLine();

                    System.out.print("Enter new age: ");
                    int newAge = Integer.parseInt(sc.nextLine());

                    dao.updateStudent(updateId, newEmail, newAge);
                    break;

                case 5:
                    System.out.print("Enter student ID to delete: ");
                    int deleteId = Integer.parseInt(sc.nextLine());
                    dao.deleteStudent(deleteId);
                    break;

                case 6:
                    System.out.println("Exiting... Goodbye.");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

}
