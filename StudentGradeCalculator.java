import java.util.ArrayList;
import java.util.Scanner;
class Student {
    private String name;
    private String studentID;
    private double[] grades;
    public Student(String name, String studentID, double[] grades) {
        this.name      = name;
        this.studentID = studentID;
        this.grades    = grades;
    }
    public String getName()      { return name; }
    public String getStudentID() { return studentID; }
    public double[] getGrades()  { return grades; }
    public double calculateAverage() {
        if (grades.length == 0) return 0;
        double sum = 0;
        for (double g : grades) sum += g;
        return sum / grades.length;
    }
    public void displayGrades() {
        System.out.println("  Grades for " + name + " (ID: " + studentID + "):");
        for (int i = 0; i < grades.length; i++) {
            System.out.printf("    Subject %d : %.2f%n", i + 1, grades[i]);
        }
    }
    public String getStatus() {
        return calculateAverage() >=50 ? "PASSED" : "FAILED";
    }
    public void displayReport() {
        System.out.printf ("║  Name       : %-22s║%n", name);
        System.out.printf ("║  Student ID : %-22s║%n", studentID);
        displayGrades();
        System.out.printf ("  Average      : %.2f%n", calculateAverage());
        System.out.printf ("  Status       : %s%n",   getStatus());
        System.out.println();
    }
}
public class StudentGradeCalculator{
    public static double classAverage(ArrayList<Student> students) {
        if (students.isEmpty()) return 0;
        double total = 0;
        for (Student s : students) total += s.calculateAverage();
        return total / students.size();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        System.out.println("WELCOME TO STUDENT GRADE MANAGEMENT SYSTEM");
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); 
        for (int i = 1; i <= n; i++) {
            System.out.println("\n--- Student " + i + " ---");
            System.out.print("  Name       : ");
            String name = sc.nextLine(); 
            System.out.print("  Student ID : ");
            String id = sc.nextLine();

            System.out.print("  Number of subjects: ");
            int numSubjects = sc.nextInt();
            sc.nextLine();
            double[] grades = new double[numSubjects];
            for (int j = 0; j < numSubjects; j++) {
                System.out.printf("  Grade for Subject %d: ", j + 1);
                grades[j] = sc.nextDouble();
            }
            sc.nextLine();
            students.add(new Student(name, id, grades));
        }
        System.out.println("\n\n====STUDENT REPORTS ====\n");
        for (Student s : students) {
            s.displayReport();
        }
        System.out.println("===== CLASS SUMMARY =====");
        System.out.printf("  Total Students  : %d%n", students.size());
        System.out.printf("  Class Average   : %.2f%n", classAverage(students));
        long passed = students.stream()
                              .filter(s -> s.calculateAverage() >= 50)
                              .count();
        System.out.printf("  Passed          : %d%n", passed);
        System.out.printf("  Failed          : %d%n", students.size() - passed);


        sc.close();
    }
}