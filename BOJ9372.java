import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class BOJ9372 {
    static int test_case;
    static int n, m;
    static boolean[] isVisited;
    static ArrayList<Integer>[] arr;
    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        test_case = Integer.parseInt(br.readLine());
        for(int t = 0; t < test_case; t++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            n = Integer.parseInt(st.nextToken());
            m = Integer.parseInt(st.nextToken());

            arr = new ArrayList[n];
            for(int i = 0; i < n; i++){
                arr[i] = new ArrayList<>();
            }

            isVisited = new boolean[n];
            for(int i = 0; i < m; i++){
                st = new StringTokenizer(br.readLine());
                int x = Integer.parseInt(st.nextToken()) - 1;
                int y = Integer.parseInt(st.nextToken()) - 1;
                addGraph(x, y);
            }

            sb.append(bfs(0)).append("\n");
        }

        System.out.println(sb);
    }

    static void addGraph(int x, int y){
        arr[x].add(y);
        arr[y].add(x);
    }

    static int bfs(int start){
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        isVisited[start] = true;

        int count = 0;

        while (!q.isEmpty()) {
            int node = q.poll();
            
            for(int i = 0; i < arr[node].size(); i++){
                int next = arr[node].get(i);
                if(isVisited[next]) continue;
                isVisited[next] = true;
                count++;
                q.add(next);
            }
        }

        return count;
    }
}
