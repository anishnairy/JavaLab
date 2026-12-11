import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

class Student {
    private String usn;
    private String name;
    private String branch;
    private double cgpa;

    public Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    public String getUsn() {
        return usn;
    }

    @Override
    public String toString() {
        return String.format("USN: %-12s | Name: %-15s | Branch: %-6s | CGPA: %.2f", 
                             usn, name, branch, cgpa);
    }
}

public class PlacementRegistrationSystem {
    public static void main(String[] args) {
        ArrayList<Student> studentList = new ArrayList<>();
        HashMap<String, Student> studentMap = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- College Placement Registration System ---");
            System.out.println("1. Register a Student");
            System.out.println("2. Search Student by USN");
            System.out.println("3. Remove Student Record");
            System.out.println("4. Display All Registered Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine().toUpperCase();
                    if (studentMap.containsKey(usn)) {
                        System.out.println("Error: Student with USN " + usn + " is already registered.");
                        break;
                    }
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine().toUpperCase();
                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();

                    Student newStudent = new Student(usn, name, branch, cgpa);
                    studentList.add(newStudent);
                    studentMap.put(usn, newStudent);
                    System.out.println("Student registered successfully!");
                    break;

                case 2:
                    System.out.print("Enter USN to search: ");
                    String searchUsn = sc.nextLine().toUpperCase();
                    Student found = studentMap.get(searchUsn);
                    if (found != null) {
                        System.out.println("Record Found -> " + found);
                    } else {
                        System.out.println("No student found with USN: " + searchUsn);
                    }
                    break;

                case 3:
                    System.out.print("Enter USN to remove: ");
                    String removeUsn = sc.nextLine().toUpperCase();
                    Student removedStudent = studentMap.remove(removeUsn);
                    if (removedStudent != null) {
                        studentList.remove(removedStudent);
                        System.out.println("Record for USN " + removeUsn + " removed successfully.");
                    } else {
                        System.out.println("No student found with USN: " + removeUsn);
                    }
                    break;

                case 4:
                    if (studentList.isEmpty()) {
                        System.out.println("No students registered yet.");
                    } else {
                        System.out.println("\n--- Registered Students ---");
                        Iterator<Student> iterator = studentList.iterator();
                        while (iterator.hasNext()) {
                            System.out.println(iterator.next());
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting Placement Registration System.");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}
