import java.util.*;

public class Problem2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int M = sc.nextInt();
        int D = sc.nextInt();

        // Create graph
        ArrayList<Integer>[] graph = new ArrayList[N + 1];

        for (int i = 1; i <= N; i++) {
            graph[i] = new ArrayList<>();
        }

        // Read roads
        for (int i = 0; i < M; i++) {

            int u = sc.nextInt();
            int v = sc.nextInt();

            graph[u].add(v);
            graph[v].add(u);
        }

        // Distance array
        int[] distance = new int[N + 1];

        // -1 means city has not been visited
        Arrays.fill(distance, -1);

        // BFS queue
        Queue<Integer> queue = new LinkedList<>();

        // Start BFS from City 1
        distance[1] = 0;
        queue.add(1);

        int count = 0;

        while (!queue.isEmpty()) {

            int city = queue.poll();

            // Count cities within D roads
            if (distance[city] <= D) {
                count++;
            }

            // Visit neighbouring cities
            for (int next : graph[city]) {

                if (distance[next] == -1) {

                    distance[next] = distance[city] + 1;

                    queue.add(next);
                }
            }
        }

        System.out.println(count);

        sc.close();
    }
}
