import java.util.Scanner;
public class StudentReport {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] names = new String[3];
        int[] ages = new int[3];
        int[] grades = new int[3];
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter student name: ");
            names[i] = sc.next();
            System.out.print("Enter student age: ");
            ages[i] = sc.nextInt();
            do {
                System.out.print("Enter student grade: ");
                grades[i] = sc.nextInt();
                if (grades[i] < 0 || grades[i] > 100) {
                    System.out.println("Invalid grade! Try again.");
                }
            } while (grades[i] < 0 || grades[i] > 100);
        }
        int sum = 0;
        for (int i = 0; i < 3; i++) {
            sum += grades[i];
        }
        double average = sum / 3.0;
        StringBuilder report = new StringBuilder();
        report.append("===== STUDENT REPORT =====\n");
        for (int i = 0; i < 3; i++) {
            report.append(i + 1)
                  .append(". ")
                  .append(names[i])
                  .append(" | Age: ")
                  .append(ages[i])
                  .append(" | Grade: ")
                  .append(grades[i])
                  .append("\n");
        }
        report.append("Average grade: ")
              .append(average);
        System.out.println(report.toString());
    }
}
