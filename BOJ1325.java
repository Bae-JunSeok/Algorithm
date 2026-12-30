import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class BOJ1325 {
    static int n, m;
    static ArrayList<Integer>[] arr;
    static boolean[] isVisited;
    static int[] result;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        arr = new ArrayList[n];
        for(int i = 0; i < n; i++){
            arr[i] = new ArrayList<>();
        }
        result = new int[n];
        for(int i = 0; i < m; i++){
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken()) - 1;
            int y = Integer.parseInt(st.nextToken()) - 1;
            addGraph(x, y);
        }

        for(int i = 0; i < n; i++){
            isVisited = new boolean[n];
            result[i] = bfs(i);
        }

        int max = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++){
            if(result[i] > max) max = result[i];
        }

        for(int i = 0; i < n; i++){
            if(result[i] == max){
                System.out.print((i + 1) + " ");
            }
        }

    }


    static void addGraph(int x, int y){
        arr[y].add(x);
    }

    static int bfs(int startX){
        int count = 0;
        Queue<Integer> q = new LinkedList<>();
        q.add(startX);
        isVisited[startX] = true;

        while (!q.isEmpty()) {
            int node = q.poll();
            for(int i = 0; i < arr[node].size(); i++){
                int next = arr[node].get(i);
                if(isVisited[next]) continue;
                q.add(next);
                isVisited[next] = true;
                count++;
            }
        }

        return count;
    }
}
