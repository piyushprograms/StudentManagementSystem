package src;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuHandler {
    private StudentManager manager;
    private Scanner scanner;
    
    
    public MenuHandler(StudentManager manager) {
        this.manager = manager;
        this.scanner = new Scanner(System.in);
    }
    
   
    public void displayMenu() {
        boolean running = true;
        
    
        while (running) {
            try {
                System.out.println("\n╔════════════════════════════════════╗");
                System.out.println("║     STUDENT MANAGEMENT MENU        ║");
                System.out.println("╔════════════════════════════════════╗");
                System.out.println("║ 1. Add Student                     ║");
                System.out.println("║ 2. Delete Student                  ║");
                System.out.println("║ 3. Update Student                  ║");
                System.out.println("║ 4. View All Students               ║");
                System.out.println("║ 5. Search Student                  ║");
                System.out.println("║ 6. Total Students Count            ║");
                System.out.println("║ 0. Exit                            ║");
                System.out.println("╚════════════════════════════════════╝");
                System.out.print("Enter your choice: ");
                
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                
                
                switch (choice) {
                    case 1:
                        addStudentMenu();
                        break;
                    case 2:
                        deleteStudentMenu();
                        break;
                    case 3:
                        updateStudentMenu();
                        break;
                    case 4:
                        manager.viewAllStudents();
                        break;
                    case 5:
                        searchStudentMenu();
                        break;
                    case 6:
                        System.out.println("\n📊 Total Students: " + manager.getTotalStudents());
                        break;
                    case 0:
                        running = false; // Exit the loop
                        break;
                    default:
                        System.out.println("⚠️  Invalid choice! Please enter 0-6.");
                }
            } catch (InputMismatchException e) {
                System.out.println("❌ Invalid input! Please enter a number.");
                scanner.nextLine(); // Clear invalid input
            }
        }
        
        scanner.close();
    }
    
    // Add Student
    private void addStudentMenu() {
        try {
            System.out.println("\n--- ADD NEW STUDENT ---");
            
            System.out.print("Enter Student ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            
            System.out.print("Enter Age: ");
            int age = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter Course: ");
            String course = scanner.nextLine();
            
            System.out.print("Enter Grade (0-100): ");
            double grade = scanner.nextDouble();
            scanner.nextLine();
            
            // Validate grade
            if (grade < 0 || grade > 100) {
                System.out.println("❌ Invalid grade! Must be between 0 and 100.");
                return;
            }
            
            manager.addStudent(id, name, age, course, grade);
            
        } catch (InputMismatchException e) {
            System.out.println("❌ Invalid input! Please enter correct data types.");
            scanner.nextLine();
        }
    }
    
    //  Delete Student
    private void deleteStudentMenu() {
        try {
            System.out.println("\n--- DELETE STUDENT ---");
            System.out.print("Enter Student ID to delete: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            
            manager.deleteStudent(id);
            
        } catch (InputMismatchException e) {
            System.out.println("❌ Invalid input! Please enter a valid ID.");
            scanner.nextLine();
        }
    }
    
    //  Update Student
    private void updateStudentMenu() {
        try {
            System.out.println("\n--- UPDATE STUDENT ---");
            
            System.out.print("Enter Student ID to update: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter New Name: ");
            String name = scanner.nextLine();
            
            System.out.print("Enter New Age: ");
            int age = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter New Course: ");
            String course = scanner.nextLine();
            
            System.out.print("Enter New Grade (0-100): ");
            double grade = scanner.nextDouble();
            scanner.nextLine();
            
            // Validate grade
            if (grade < 0 || grade > 100) {
                System.out.println("❌ Invalid grade! Must be between 0 and 100.");
                return;
            }
            
            manager.updateStudent(id, name, age, course, grade);
            
        } catch (InputMismatchException e) {
            System.out.println("❌ Invalid input! Please enter correct data types.");
            scanner.nextLine();
        }
    }
    
    //  Search Student
    private void searchStudentMenu() {
        try {
            System.out.println("\n--- SEARCH STUDENT ---");
            System.out.print("Enter Student ID to search: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            
            manager.searchStudent(id);
            
        } catch (InputMismatchException e) {
            System.out.println("❌ Invalid input! Please enter a valid ID.");
            scanner.nextLine();
        }
    }
}