package adonproject;

import java.util.*;

class Student {
    int rollNo;
    String name;
    int marks;
    char grade;

    Student(int rollNo, String name, int marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
        calculateGrade();
    }

    void calculateGrade() {
        if (marks >= 90)
            grade = 'A';
        else if (marks >= 75)
            grade = 'B';
        else if (marks >= 60)
            grade = 'C';
        else if (marks >= 40)
            grade = 'D';
        else
            grade = 'F';
    }
}

public class StudentGradeManagement {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n--- Student Grade Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Show Results");
            System.out.println("3. Highest Score");
            System.out.println("4. Average Score");
            System.out.println("5. Search by Roll Number");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    showResults();
                    break;
                case 3:
                    highestScore();
                    break;
                case 4:
                    averageScore();
                    break;
                case 5:
                    searchStudent();
                    break;
                case 6:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }

    static void addStudent() {
        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        students.add(new Student(roll, name, marks));
        System.out.println("Student added successfully!");
    }

    static void showResults() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\nRoll\tName\tMarks\tGrade");
        for (Student s : students) {
            System.out.println(s.rollNo + "\t" + s.name + "\t" + s.marks + "\t" + s.grade);
        }
    }

    static void highestScore() {
        if (students.isEmpty()) {
            System.out.println("No data available.");
            return;
        }

        int max = students.get(0).marks;
        for (Student s : students) {
            if (s.marks > max)
                max = s.marks;
        }
        System.out.println("Highest Score: " + max);
    }

    static void averageScore() {
        if (students.isEmpty()) {
            System.out.println("No data available.");
            return;
        }

        int sum = 0;
        for (Student s : students) {
            sum += s.marks;
        }
        double avg = (double) sum / students.size();
        System.out.println("Average Score: " + avg);
    }

    static void searchStudent() {
        System.out.print("Enter Roll Number to search: ");
        int roll = sc.nextInt();
        boolean found = false;

        for (Student s : students) {
            if (s.rollNo == roll) {
                System.out.println("Student Found:");
                System.out.println("Name: " + s.name);
                System.out.println("Marks: " + s.marks);
                System.out.println("Grade: " + s.grade);
                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("Student not found.");
    }
}
