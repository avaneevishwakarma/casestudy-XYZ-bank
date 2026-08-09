import java.util.*;

public class Problem1 {

    static ArrayList<Integer>[] tree;
    static long[] key;
    static long K;
    static int count = 0;

    static void dfs(int node, int parent, long currentXor) {

        // Check if current server is trusted
        if (currentXor >= K) {
            count++;
        }

        // Visit all connected servers
        for (int child : tree[node]) {

            // Do not go back to the parent
            if (child != parent) {

                long newXor = currentXor ^ key[child];

                dfs(child, node, newXor);
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        K = sc.nextLong();

        key = new long[N + 1];

        // Read security keys
        for (int i = 1; i <= N; i++) {
            key[i] = sc.nextLong();
        }

        // Create tree
        tree = new ArrayList[N + 1];

        for (int i = 1; i <= N; i++) {
            tree[i] = new ArrayList<>();
        }

        // Read N-1 edges
        for (int i = 0; i < N - 1; i++) {

            int u = sc.nextInt();
            int v = sc.nextInt();

            tree[u].add(v);
            tree[v].add(u);
        }

        // Start DFS from Server 1
        dfs(1, 0, key[1]);

        System.out.println(count);

        sc.close();
    }
}
