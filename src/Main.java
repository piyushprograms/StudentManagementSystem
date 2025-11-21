package src;

public class Main {
    public static void main(String[] args) {
        
        StudentManager manager = new StudentManager();
        MenuHandler menu = new MenuHandler(manager);
        
        
        System.out.println("===========================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM   ");
        System.out.println("===========================================\n");
        
        
        menu.displayMenu();
        
        System.out.println("\nThank you for using Student Management System!");
        System.out.println("Goodbye!");
    }
}
