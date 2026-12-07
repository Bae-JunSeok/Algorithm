import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class BOJ17396 {
    static int n, m;
    static ArrayList<int[]>[] arr;
    static boolean[] canSee;
    static long[] dist;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        arr = new ArrayList[n];
        for(int i = 0; i < n; i++){
            arr[i] = new ArrayList<>();
        }
        canSee = new boolean[n];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++){
            if(Integer.parseInt(st.nextToken()) == 0){
                canSee[i] = false;
            } else {
                canSee[i] = true;
            }
        }

        for(int i = 0; i < m; i++){
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            int z = Integer.parseInt(st.nextToken());
            addGraph(x, y, z);
        }

        Dijkstra(0);

        if(dist[n - 1] == Long.MAX_VALUE){
            System.out.println(-1);
        } else {
            System.out.println(dist[n - 1]);
        }
    }


    static void addGraph(int x, int y, int z){ // 연결은 양방향
        arr[x].add(new int[]{y, z});
        arr[y].add(new int[]{x, z});
    }

    static void Dijkstra(int start){
        PriorityQueue<long[]> pq = new PriorityQueue<>(new Comparator<long[]>() {
            @Override 
            public int compare(long[] a, long[] b){
                return Long.compare(a[1], b[1]);
            }
        });

        dist = new long[n];
        // for(int i = 0; i < n; i++){
        //     dist[i] = Integer.MAX_VALUE;
        // }
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[start] = 0;
        pq.add(new long[]{start, dist[start]});

        while (!pq.isEmpty()) {
            long[] node = pq.poll();
            int curX = (int)node[0];
            long curDist = node[1];
            if(curDist > dist[curX]) continue;
            if(curX == n - 1) return;
            for(int i = 0; i < arr[curX].size(); i++){
                int[] next = arr[curX].get(i);
                int nextX = next[0];
                int nextDist = next[1];
                if(nextX != n - 1 && canSee[nextX]) continue; // 마지막이 아닌데 시야에 보이면
                if(dist[nextX] > curDist + nextDist){
                    dist[nextX] = curDist + nextDist;
                    pq.add(new long[]{nextX, dist[nextX]});
                }
            }
        }
    }

}
