import java.util.Scanner;

public class Student {
    int rollNo;
    String name;
    int[] marks = new int[5];

    // Parameterized Constructor
   public Student(int rollNo, String name, int[] marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    // Calculate Average
    double calculateAverage() {
        int sum = 0;

        for (int i = 0; i < 5; i++) {
            sum += marks[i];
        }

        return sum / 5.0;
    }

    // Calculate Grade
    char calculateGrade() {
        double avg = calculateAverage();

        if (avg >= 90) {
            return 'A';
        } else if (avg >= 75) {
            return 'B';
        } else if (avg >= 60) {
            return 'C';
        } else {
            return 'D';
        }
    }

    // Display Details
    void displayDetails() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Average: " + calculateAverage());
        System.out.println("Grade: " + calculateGrade());
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();

        sc.nextLine(); // Consume newline

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        int[] marks = new int[5];

        System.out.println("Enter marks : ");

        for (int i = 0; i < 5; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }

        // Creating Student Object
        Student s1 = new Student(rollNo, name, marks);

        // Display Details
        s1.displayDetails();

        sc.close();
    }
}
