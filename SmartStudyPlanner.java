import java.util.*;
import java.io.FileWriter;
import java.io.IOException;
public class SmartStudyPlanner {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        /* Student Details */
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        /* Study Hours */
        System.out.print("Enter study hours per day: ");
        int hours = sc.nextInt();

        if (hours > 18) {
            System.out.println("⚠ Hours capped to 15 for a healthy schedule.");
            hours = 15;
        }

        /* Number of subjects */
        System.out.print("Number of subjects: ");
        int subjectCount = sc.nextInt();
        sc.nextLine();

        List<String> subjectPool = new ArrayList<>();

        /* Subject input */
        for (int i = 1; i <= subjectCount; i++) {

            System.out.print("Subject " + i + " name: ");
            String subject = sc.nextLine();

            System.out.print("Difficulty (Easy / Medium / Hard): ");
            String diff = sc.nextLine();

            if (diff.equalsIgnoreCase("Hard")) {
                subjectPool.add(subject);
                subjectPool.add(subject);
                subjectPool.add(subject);
            } else if (diff.equalsIgnoreCase("Medium")) {
                subjectPool.add(subject);
                subjectPool.add(subject);
            } else {
                subjectPool.add(subject);
            }
        }

        /* Break rules */
        int[] breaks;

        if (hours < 5)
            breaks = new int[]{2};
        else if (hours <= 10)
            breaks = new int[]{2, 6};
        else
            breaks = new int[]{2, 6, 12};

        String[] days = {
                "Monday", "Tuesday", "Wednesday",
                "Thursday", "Friday", "Saturday", "Sunday"
        };

        Random rand = new Random();

        System.out.println("\n===== WEEKLY STUDY TIMETABLE =====");
        System.out.println("Student: " + name);
        System.out.println("Email: " + email);
        System.out.println("Hours per day: " + hours);
        System.out.println();

        /* Table Header */
        System.out.printf("%-12s", "Day");

        for (int p = 1; p <= hours; p++) {
            System.out.printf("%-12s", "P" + p);

            for (int b : breaks) {
                if (b == p) {
                    System.out.printf("%-12s", "Break");
                }
            }
        }

        System.out.println();

        /* Table Rows */
        for (String day : days) {

            System.out.printf("%-12s", day);

            for (int p = 1; p <= hours; p++) {

                String subject = subjectPool.get(rand.nextInt(subjectPool.size()));
                System.out.printf("%-12s", subject);

                for (int b : breaks) {
                    if (b == p) {
                        System.out.printf("%-12s", "Break");
                    }
                }
            }

            System.out.println();
        }

        sc.close();
        try {
            FileWriter writer = new FileWriter("student_data.txt");

            writer.write("Name: " + name + "\n");
            writer.write("Email: " + email + "\n");
            writer.write("Study Hours: " + hours + "\n");
            writer.write("Subjects:\n");

            for (String subject : subjectPool) {
                writer.write(subject + "\n");
            }

            writer.close();

            System.out.println("Data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving data.");
        }

    }
}