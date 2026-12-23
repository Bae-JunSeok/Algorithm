import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class BOJ5214 {
    static int n, k, m;
    static ArrayList<Integer>[] arr;
    static boolean[] isVisited;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        arr = new ArrayList[n + m + 1];
        isVisited = new boolean[n + m + 1];

        for(int i = 0; i <= n + m; i++){
            arr[i] = new ArrayList<>();
        }

        for(int i = 1; i <= m; i++){
            st = new StringTokenizer(br.readLine());

            int tube = n + i;

            for(int j = 0; j < k; j++){
                int station = Integer.parseInt(st.nextToken());

                arr[station].add(tube);
                arr[tube].add(station);
            }
        }

        System.out.println(bfs(1));
    }

    static int bfs(int startX){
        Queue<int[]> q = new LinkedList<>();
        isVisited[startX] = true;
        q.add(new int[]{startX, 1});

        while(!q.isEmpty()){
            int[] node = q.poll();
            int curX = node[0];
            int curStationCount = node[1];

            if(curX == n) return curStationCount;

            for(int i = 0; i < arr[curX].size(); i++){
                int next = arr[curX].get(i);

                if(isVisited[next]) continue;
                isVisited[next] = true;

                if(next <= n){
                    // 실제 역으로 이동
                    q.add(new int[]{next, curStationCount + 1});
                } else {
                    // 하이퍼튜브로 이동
                    q.add(new int[]{next, curStationCount});
                }
            }
        }

        return -1;
    }
}