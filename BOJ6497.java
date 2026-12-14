import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class BOJ6497 {
    static StringBuilder sb = new StringBuilder();
    static int[] parents;
    static int m, n;
    static int sum, count, result;
    static PriorityQueue<int[]> pq;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        while (true) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            m = Integer.parseInt(st.nextToken());
            n = Integer.parseInt(st.nextToken());
            if(m == 0 && n == 0) break;

            parents = new int[m];
            make();

            pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[2], b[2])
            );  

            sum = 0;
            count = 0;
            result = 0;

            for(int i = 0; i < n; i++){
                st = new StringTokenizer(br.readLine());
                int x = Integer.parseInt(st.nextToken());
                int y = Integer.parseInt(st.nextToken());
                int z = Integer.parseInt(st.nextToken());
                pq.add(new int[]{x, y, z});
                sum += z;
            }

            while (!pq.isEmpty() && count < n - 1) {
                int[] node = pq.poll();
                int from = node[0];
                int to = node[1];
                int cost = node[2];

                if(union(from, to)){
                    count++;
                    result += cost; 
                }
            }

            sb.append(sum - result).append("\n");
        }

        System.out.println(sb);
    }

    static void make(){
        for(int i = 0; i < m; i++){
            parents[i] = i;
        }
    }

    static int find(int a){
        if(a== parents[a]) return a;
        return parents[a] = find(parents[a]);
    }

    static boolean union(int a, int b){
        int aRoot = find(a);
        int bRoot = find(b);

        if(aRoot == bRoot) return false;
        parents[aRoot] = bRoot;
        return true;
    }
}
