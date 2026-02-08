package org.example;

public class Main {

    // Method to calculate total marks
    public static int calculateTotal(int[] marks) {
        int total = 0;
        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];
        }
        return total;
    }

    // Method to decide grade using switch
    public static void printGrade(char grade) {
        switch (grade) {
            case 'A':
                System.out.println("Grade: A (Excellent)");
                break;
            case 'B':
                System.out.println("Grade: B (Good)");
                break;
            case 'C':
                System.out.println("Grade: C (Average)");
                break;
            default:
                System.out.println("Grade: Fail");
        }
    }

    public static void main(String[] args) {

        // 1⃣ Variables & Data Types
        String studentName = "Tony";
        int age = 22;
        boolean isPresent = true;

        // 2️ Array (marks of 4 subjects)
        int[] marks = {70, 65, 80, 75};

        // 3️ Method call
        int total = calculateTotal(marks);
        double average = (double) total / marks.length; // important cast

        // 4️ if / else (Pass or Fail)
        String result;
        char grade;

        if (average >= 60) {
            result = "Pass";
        } else {
            result = "Fail";
        }

        // 5️ Operators + conditions
        if (average >= 75) {
            grade = 'A';
        } else if (average >= 60) {
            grade = 'B';
        } else if (average >= 50) {
            grade = 'C';
        } else {
            grade = 'F';
        }

        // 6️ Output using String methods
        System.out.println("Student Name: " + studentName.toUpperCase());
        System.out.println("Age: " + age);
        System.out.println("Present: " + isPresent);

        // 7️ Loop to print marks
        System.out.println("Marks:");
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Subject " + (i + 1) + ": " + marks[i]);
        }

        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        System.out.println("Result: " + result);

        // 8️ switch usage
        printGrade(grade);
    }
}
