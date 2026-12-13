import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class BOJ14621 {
    static int n, m;
    static char[] sex;
    static PriorityQueue<int[]> pq;
    static int[] parents;
    static int count, result;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        parents = new int[n];
        sex = new char[n];
        make();
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++){
            sex[i] = st.nextToken().charAt(0);
        }
        pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[2], b[2])
        );
        for(int i = 0; i < m; i++){
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken()) - 1;
            int y = Integer.parseInt(st.nextToken()) - 1;
            int z = Integer.parseInt(st.nextToken());
            if(sex[x] == sex[y]){
                continue; // 성별이 같으면 그냥 넘어가기
            } else {
                pq.add(new int[]{x, y, z});
            }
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

        if(count == n - 1){
            System.out.println(result);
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
