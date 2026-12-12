import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.PriorityQueue;

public class BOJ1414 {
    static int n;
    static int[] parents;
    static int sum, result, count;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());

        parents = new int[n];
        make();

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[2], b[2])
        );

        for(int i = 0; i < n; i++){
            String input = br.readLine();

            for(int j = 0; j < n; j++){
                char c = input.charAt(j);
                int cost = 0;

                if(c == '0'){
                    continue;
                } else if(c >= 'a' && c <= 'z'){
                    cost = c - 'a' + 1;
                } else {
                    cost = c - 'A' + 27;
                }

                sum += cost;

                if(i == j) continue;

                pq.add(new int[]{i, j, cost});
            }
        }

        // 크루스칼 알고리즘
        while(!pq.isEmpty() && count < n - 1){
            int[] cur = pq.poll();

            int from = cur[0];
            int to = cur[1];
            int cost = cur[2];

            if(union(from, to)){
                result += cost;
                count++;
            }
        }

        if(count == n - 1){
            System.out.println(sum - result);
        } else {
            System.out.println(-1);
        }
    }

    static void make(){
        for(int i = 0; i < n; i++){
            parents[i] = i;
        }
    }

    static int find(int a){
        if(a == parents[a]) return a;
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