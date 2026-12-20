import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {
    static class Student {
        String name;
        double[] marks;

        Student(String name, double[] marks) {
            this.name = name;
            this.marks = marks;
        }

        double average() {
            double total = 0;
            for (double mark : marks) total += mark;
            return total / marks.length;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\n=== STUDENT GRADE TRACKER ===");
            System.out.println("1. Add student");
            System.out.println("2. Show all student reports");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter 1, 2, or 3.");
                continue;
            }

            if (choice == 1) {
                System.out.print("Enter student name: ");
                String name = sc.nextLine().trim();
                if (name.isEmpty()) {
                    System.out.println("Name cannot be empty.");
                    continue;
                }

                double[] marks = new double[3];
                String[] subjects = {"Java", "Math", "English"};
                boolean valid = true;

                for (int i = 0; i < marks.length; i++) {
                    System.out.print("Enter " + subjects[i] + " marks (0-100): ");
                    try {
                        marks[i] = Double.parseDouble(sc.nextLine());
                        if (marks[i] < 0 || marks[i] > 100) {
                            System.out.println("Marks must be between 0 and 100.");
                            valid = false;
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number.");
                        valid = false;
                        break;
                    }
                }

                if (valid) {
                    students.add(new Student(name, marks));
                    System.out.println("Student added successfully.");
                }
            } else if (choice == 2) {
                if (students.isEmpty()) {
                    System.out.println("No student records yet. Add a student first.");
                    continue;
                }

                double highest = -1;
                double lowest = 101;
                double totalAverage = 0;

                System.out.println("\n--- STUDENT REPORT ---");
                for (Student s : students) {
                    double avg = s.average();
                    highest = Math.max(highest, avg);
                    lowest = Math.min(lowest, avg);
                    totalAverage += avg;

                    System.out.printf("%s | Java: %.1f | Math: %.1f | English: %.1f | Average: %.2f | Grade: %s%n",
                            s.name, s.marks[0], s.marks[1], s.marks[2], avg, grade(avg));
                }

                System.out.printf("%nClass average: %.2f%n", totalAverage / students.size());
                System.out.printf("Highest student average: %.2f%n", highest);
                System.out.printf("Lowest student average: %.2f%n", lowest);
            } else if (choice == 3) {
                System.out.println("Thank you for using Student Grade Tracker.");
                break;
            } else {
                System.out.println("Invalid option. Please choose 1, 2, or 3.");
            }
        }
        sc.close();
    }

    static String grade(double average) {
        if (average >= 90) return "A+";
        if (average >= 80) return "A";
        if (average >= 70) return "B";
        if (average >= 60) return "C";
        if (average >= 50) return "D";
        return "F";
    }
}
