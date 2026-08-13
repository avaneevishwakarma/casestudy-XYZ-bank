import java.util.*;

public class MaximumLearningPoints {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] points = new int[n];

        for (int i = 0; i < n; i++) {
            points[i] = sc.nextInt();
        }

        if (n == 1) {
            System.out.println(points[0]);
            return;
        }

        int prev2 = points[0];
        int prev1 = Math.max(points[0], points[1]);

        for (int i = 2; i < n; i++) {

            int current = Math.max(
                prev1,
                points[i] + prev2
            );

            prev2 = prev1;
            prev1 = current;
        }

        System.out.println(prev1);

        sc.close();
    }
}
