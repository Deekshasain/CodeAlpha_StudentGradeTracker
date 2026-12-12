
import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> marks = new ArrayList<
        >();

        System.out.println("Student Grade Tracker");

        System.out.print("Enter number of students: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter marks: ");
            int mark = Integer.parseInt(sc.nextLine());

            names.add(name);
            marks.add(mark);
        }

        int total = 0;
        int highest = marks.get(0);
        int lowest = marks.get(0);

        System.out.println("\nStudent Report");

        for (int i = 0; i < n; i++) {

            System.out.println(names.get(i) + " : " + marks.get(i));

            total += marks.get(i);

            if (marks.get(i) > highest) {
                highest = marks.get(i);
            }

            if (marks.get(i) < lowest) {
                lowest = marks.get(i);
            }
        }

        double average = (double) total / n;

        System.out.println("\nAverage Marks: " + average);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);

        sc.close();
    }
}
