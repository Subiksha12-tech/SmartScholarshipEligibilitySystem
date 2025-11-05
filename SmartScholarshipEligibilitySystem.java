import java.util.*;

// Base Scholarship class
class Scholarship {
    String name;
    double amount;

    Scholarship(String name, double amount) {
        this.name = name;
        this.amount = amount;
    }

    // Method to check eligibility (to be overridden)
    boolean isEligible(Student student) {
        return false;
    }

    void display() {
        System.out.println("Scholarship: " + name + ", Amount: $" + amount);
    }
}

// Derived MeritBasedScholarship class
class MeritBasedScholarship extends Scholarship {
    double minMarks;

    MeritBasedScholarship(String name, double amount, double minMarks) {
        super(name, amount);
        this.minMarks = minMarks;
    }

    @Override
    boolean isEligible(Student student) {
        return student.marks >= minMarks;
    }
}

// Derived NeedBasedScholarship class
class NeedBasedScholarship extends Scholarship {
    double maxFamilyIncome;

    NeedBasedScholarship(String name, double amount, double maxFamilyIncome) {
        super(name, amount);
        this.maxFamilyIncome = maxFamilyIncome;
    }

    @Override
    boolean isEligible(Student student) {
        return student.familyIncome <= maxFamilyIncome;
    }
}

// Student class
class Student {
    String name;
    double marks;
    double familyIncome;

    Student(String name, double marks, double familyIncome) {
        this.name = name;
        this.marks = marks;
        this.familyIncome = familyIncome;
    }

    void display() {
        System.out.println("Student: " + name + ", Marks: " + marks + ", Family Income: $" + familyIncome);
    }
}

// Main class to recommend scholarships
public class SmartScholarshipEligibilitySystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Student> students = new ArrayList<>();
        List<Scholarship> scholarships = new ArrayList<>();

        // Add scholarships
        scholarships.add(new MeritBasedScholarship("Merit Scholarship", 1000, 85.0));
        scholarships.add(new NeedBasedScholarship("Need Scholarship", 1500, 40000.0));

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        // Get student details from user
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Student " + (i + 1) + ":");
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Marks: ");
            double marks = sc.nextDouble();
            System.out.print("Family Income: ");
            double income = sc.nextDouble();
            sc.nextLine(); // consume newline
            students.add(new Student(name, marks, income));
        }

        // Evaluate and display scholarship eligibility for each student
        System.out.println("\n===== SCHOLARSHIP ELIGIBILITY RESULTS =====\n");
        for (Student student : students) {
            student.display();
            boolean eligibleForAny = false;

            for (Scholarship scholarship : scholarships) {
                if (scholarship.isEligible(student)) {
                    System.out.print("Eligible for: ");
                    scholarship.display();
                    eligibleForAny = true;
                }
            }
            if (!eligibleForAny) {
                System.out.println("No scholarships available.");
                      System.out.println("----------------------");
        }

        sc.close();
    }
}
}






    
    