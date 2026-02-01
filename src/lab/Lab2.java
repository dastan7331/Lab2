package lab;

import java.util.ArrayList;
import java.util.Scanner;

public class Lab2 {

    static ArrayList<String> subjects = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String studentName = sc.nextLine();

        System.out.println("Enter your subjects (type STOP to finish entering):");

        boolean prog = true;  //

        while (prog) {
            String StudentSubject = sc.nextLine();

            if (StudentSubject.equalsIgnoreCase("stop")) {
                prog = false;
            } else {
                subjects.add(StudentSubject);
            }
        }

        int[] grades = new int[subjects.size()];

        System.out.println("Enter your grades:");

        for (int i = 0; i < grades.length; i++) {
            System.out.print(subjects.get(i) + ": ");
            grades[i] = sc.nextInt();
        }

        int sum = 0;
        for (int i = 0; i < grades.length; i++) {
            sum += grades[i];
        }

        double averageGrade = (double) sum / grades.length;

        System.out.println("Student's name: " + studentName);
        System.out.println("Subjects: " + subjects);
        System.out.println("Average grade: " + averageGrade);
    }
}