import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String USN;
    String Name;
    Integer Marks;
    Result Status;

    Student(String usn, String name, Integer marks) {
        USN = usn;
        Name = name;
        Marks = marks;
    }

    void calculateResult() {
        // Unboxing
        int m = Marks;

        if (m == -1) {
            Status = Result.ABSENT;
        } else if (m >= 40) {
            Status = Result.PASS;
        } else {
            Status = Result.FAIL;
        }
    }

    void display() {
        System.out.println("\nStudent Details");
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Marks: " + Marks);
        System.out.println("Result: " + Status);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        // Autoboxing: int converted to Integer
        Student s = new Student(usn, name, marks);

        s.calculateResult();
        s.display();

        sc.close();
        
        System.out.println("\nIshan L. Patil\n1WN25CS096");
    }
}
