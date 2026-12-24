import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class BOJ2887 {
    static int n;
    static int[] parents;

    static PriorityQueue<int[]> pq = new PriorityQueue<>(
        (a, b) -> Integer.compare(a[2], b[2])
    );

    static ArrayList<int[]> arr = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());

        parents = new int[n];

        make();

        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            int z = Integer.parseInt(st.nextToken());

            arr.add(new int[]{i, x, y, z});
        }

        // x좌표 기준 정렬 및 간선 생성
        arr.sort((a, b) -> Integer.compare(a[1], b[1]));

        for (int i = 0; i < n - 1; i++) {
            int[] a = arr.get(i);
            int[] b = arr.get(i + 1);

            pq.offer(new int[]{a[0], b[0], b[1] - a[1]});
        }

        // y좌표 기준 정렬 및 간선 생성
        arr.sort((a, b) -> Integer.compare(a[2], b[2]));

        for (int i = 0; i < n - 1; i++) {
            int[] a = arr.get(i);
            int[] b = arr.get(i + 1);

            pq.offer(new int[]{a[0], b[0], b[2] - a[2]});
        }

        // z좌표 기준 정렬 및 간선 생성
        arr.sort((a, b) -> Integer.compare(a[3], b[3]));

        for (int i = 0; i < n - 1; i++) {
            int[] a = arr.get(i);
            int[] b = arr.get(i + 1);

            pq.offer(new int[]{a[0], b[0], b[3] - a[3]});
        }

        // 크루스칼 알고리즘
        int count = 0;
        long result = 0;

        while (!pq.isEmpty()) {
            if (count == n - 1) break;

            int[] cur = pq.poll();

            if (union(cur[0], cur[1])) {
                result += cur[2];
                count++;
            }
        }

        System.out.println(result);
    }

    static void make() {
        for (int i = 0; i < n; i++) {
            parents[i] = i;
        }
    }

    static int find(int a) {
        if (a == parents[a]) return a;
        return parents[a] = find(parents[a]);
    }

    static boolean union(int a, int b) {
        int aRoot = find(a);
        int bRoot = find(b);

        if (aRoot == bRoot) return false;

        parents[aRoot] = bRoot;
        return true;
    }
}