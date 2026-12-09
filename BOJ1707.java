import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class BOJ1707 {
    static int test_case;
    static ArrayList<Integer>[] arr;
    static int[] isVisited;
    static int n, m;
    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        test_case = Integer.parseInt(br.readLine());
        
        for(int t = 0; t < test_case; t++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            n = Integer.parseInt(st.nextToken());
            m = Integer.parseInt(st.nextToken());

            arr = new ArrayList[n + 1];
            isVisited = new int[n + 1];
            for(int i = 0; i <= n; i++){
                arr[i] = new ArrayList<>();
            }

            for(int i = 0; i < m; i++){
                st = new StringTokenizer(br.readLine());
                int x = Integer.parseInt(st.nextToken());
                int y = Integer.parseInt(st.nextToken());
                addGraph(x, y);
            }
            boolean canBGraph = true;
            for(int i = 1; i <= n; i++){
                if(isVisited[i] == 0){
                    if(!bfs(i)){
                        canBGraph = false;
                        break;
                    }
                }
            }

            if(canBGraph){
                sb.append("YES").append("\n");
            }
             else {
                sb.append("NO").append("\n");
            }
        }

        System.out.println(sb);

    }
    


    static void addGraph(int x, int y){
        arr[x].add(y);
        arr[y].add(x);
    }

    static boolean bfs(int start){
        Queue<Integer> q = new LinkedList<>();
        isVisited[start] = 1;
        q.add(start);

        while (!q.isEmpty()) {
            int node = q.poll();
            for(int i = 0; i < arr[node].size(); i++){
                int next = arr[node].get(i);
                if(isVisited[next] == 0){
                    q.add(next);
                    isVisited[next] = -isVisited[node];
                    
                } else if(isVisited[node] == isVisited[next]){
                    return false;
                }
            }
        }

        return true;
    }
}
