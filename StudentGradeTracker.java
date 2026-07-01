import java.util.*;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] names = new String[n];
        int[] marks = new int[n];

        int total = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;
        int passCount=0;
        int failCount=0;

        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter Name: ");
            names[i] = sc.nextLine();
while (true) {
    System.out.print("Enter Mark (0-100): ");
    marks[i] = sc.nextInt();
    sc.nextLine();

    if (marks[i] >= 0 && marks[i] <= 100) {
        break;
    } else {
        System.out.println("Invalid mark! Please enter a value between 0 and 100.");
    }
}

            total += marks[i];

            if (marks[i] > highest)
                highest = marks[i];

            if (marks[i] < lowest)
                lowest = marks[i];
        }

        double average = (double) total / n;

        System.out.println("\n========== STUDENT REPORT ==========");
        System.out.printf("%-15s %-10s %-10s\n", "Name", "Mark", "Grade");

        for (int i = 0; i < n; i++) {

            String grade;

            if (marks[i] >= 90)
                grade = "A";
            else if (marks[i] >= 75)
                grade = "B";
            else if (marks[i] >= 50)
                grade = "C";
            else
                grade = "Fail";
            if (marks[i]>=50)
                passCount++;
            else
                failCount++;

            System.out.printf("%-15s %-10d %-10s\n", names[i], marks[i], grade);
        }

        System.out.printf("\nAverage Marks : %.2f\n", average);
        System.out.println("Highest Marks : " + highest);
        System.out.println("Lowest Marks  : " + lowest);
        System.out.println("Passed Students:"+passCount);
        System.out.println("Failed Students:"+failCount);

        sc.close();
    }
}