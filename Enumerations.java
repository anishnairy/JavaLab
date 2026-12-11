import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    private String usn;
    private String name;

    private Integer marks;
    private Result resultStatus;

    public Student(String usn, String name, int marks) {
        this.usn = usn;
        this.name = name;
       
        this.marks = marks;
       
        this.resultStatus = calculateResult();
    }

    private Result calculateResult() {
        if (this.marks == -1) {
            return Result.ABSENT;
        } else if (this.marks >= 40) {
            return Result.PASS;
        } else {
            return Result.FAIL;
        }
    }

    public void displayResult() {
        System.out.println("\n--- Examination Result ---");
        System.out.println("USN:           " + usn);
        System.out.println("Name:          " + name);
       
        String marksDisplay = (this.marks == -1) ? "N/A" : String.valueOf(this.marks);
        System.out.println("Marks Secured: " + marksDisplay);
        System.out.println("Status:        " + resultStatus);
        System.out.println("--------------------------");
    }
}

public class Enumerations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Online Examination Result System");
        System.out.print("Enter Student USN: ");
        String usn = scanner.nextLine();

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Marks (or -1 if ABSENT): ");
        int inputMarks = scanner.nextInt();

        Student student = new Student(usn, name, inputMarks);

        student.displayResult();

        scanner.close();
    }
}
