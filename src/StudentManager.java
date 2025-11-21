package src;
import java.io.*;
import java.util.ArrayList;

public class StudentManager {
    
    private ArrayList<Student> students;
    private static final String FILE_NAME = "students.csv";
    
    
    public StudentManager() {
        students = new ArrayList<>();
        loadFromFile();  // Load saved data
    }
    
    
    public void addStudent(int id, String name, int age, String course, double grade) {
        
        if (findStudentById(id) != null) {
            System.out.println("❌ Error: Student with ID " + id + " already exists!");
            return;
        }
        
        Student newStudent = new Student(id, name, age, course, grade);
        students.add(newStudent);
        saveToFile();  // Save after adding
        System.out.println("✅ Student added successfully!");
    }
    
    
    public void deleteStudent(int id) {
        Student student = findStudentById(id);
        
        if (student == null) {
            System.out.println("❌ Error: Student with ID " + id + " not found!");
            return;
        }
        
        students.remove(student);
        saveToFile();  // Save after deleting
        System.out.println("✅ Student deleted successfully!");
    }
    
    
    public void updateStudent(int id, String newName, int newAge, String newCourse, double newGrade) {
        Student student = findStudentById(id);
        
        if (student == null) {
            System.out.println("❌ Error: Student with ID " + id + " not found!");
            return;
        }
        
        student.setName(newName);
        student.setAge(newAge);
        student.setCourse(newCourse);
        student.setGrade(newGrade);
        
        saveToFile();  // Save after updating
        System.out.println("✅ Student updated successfully!");
    }

    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("📋 No students in the system.");
            return;
        }
        
        System.out.println("\n========== STUDENT LIST ==========");
        
        for (Student student : students) {
            System.out.println(student);  
        }
        System.out.println("==================================\n");
    }
    
    
    public void searchStudent(int id) {
        Student student = findStudentById(id);
        
        if (student == null) {
            System.out.println("❌ Student with ID " + id + " not found!");
            return;
        }
        
        System.out.println("\n========== STUDENT DETAILS ==========");
        System.out.println(student);
        System.out.println("=====================================\n");
    }
    
    
    private Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getStudentId() == id) {
                return student;  
            }
        }
        return null; 
    }
    
    
    public int getTotalStudents() {
        return students.size();
    }
    
    // ========== FILE STORAGE METHODS ==========
    
  
    private void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            // Write header
            writer.println("ID,Name,Age,Course,Grade");
            
            // Write each student
            for (Student s : students) {
                writer.printf("%d,%s,%d,%s,%.2f%n",
                    s.getStudentId(),
                    escapeCsv(s.getName()),
                    s.getAge(),
                    escapeCsv(s.getCourse()),
                    s.getGrade()
                );
            }
            
        } catch (IOException e) {
            System.out.println("⚠️ Warning: Could not save data to file.");
        }
    }
   
    private void loadFromFile() {
        File file = new File(FILE_NAME);
        
        // If file doesn't exist, start fresh
        if (!file.exists()) {
            return;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            boolean firstLine = true;
            
            while ((line = reader.readLine()) != null) {
                // Skip header row
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                
               
                String[] parts = line.split(",");
                
                if (parts.length == 5) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    int age = Integer.parseInt(parts[2]);
                    String course = parts[3];
                    double grade = Double.parseDouble(parts[4]);
                    
                    students.add(new Student(id, name, age, course, grade));
                }
            }
            
            System.out.println("📂 Loaded " + students.size() + " students from file.");
            
        } catch (IOException e) {
            System.out.println("⚠️ Warning: Could not load data from file.");
        } catch (NumberFormatException e) {
            System.out.println("⚠️ Warning: Data file is corrupted.");
        }
    }
    
   
    private String escapeCsv(String value) {
        if (value.contains(",") || value.contains("\"")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}