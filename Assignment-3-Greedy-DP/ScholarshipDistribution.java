import java.util.*;

public class ScholarshipDistribution {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Number of students
        int n = sc.nextInt();

        // Total budget
        long budget = sc.nextLong();

        // Store scholarship requirements
        int[] scholarship = new int[n];

        for (int i = 0; i < n; i++) {
            scholarship[i] = sc.nextInt();
        }

        // Sort in increasing order
        Arrays.sort(scholarship);

        int count = 0;

        // Give scholarships starting from smallest requirement
        for (int i = 0; i < n; i++) {

            if (scholarship[i] <= budget) {
                budget -= scholarship[i];
                count++;
            } else {
                break;
            }
        }

        // Maximum number of students
        System.out.println(count);

        sc.close();
    }
}
