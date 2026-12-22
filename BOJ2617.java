import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class BOJ2617 {
    static int n, m;
    static ArrayList<Integer>[] arr1;
    static ArrayList<Integer>[] arr2;
    static boolean[] isVisited;
    static int result;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        arr1 = new ArrayList[n];
        arr2 = new ArrayList[n];
        for(int i = 0; i < n; i++){
            arr1[i] = new ArrayList<>();
            arr2[i] = new ArrayList<>();
        }

        for(int i = 0; i < m; i++){
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken()) - 1;
            int y = Integer.parseInt(st.nextToken()) - 1;
            addGraph1(x, y);
            addGraph2(x, y);
        }

        int standard = (n / 2) + 1;

        for(int i = 0; i < n; i++){
            int countSmall = 0, countBig = 0;
            isVisited = new boolean[n];
            bfs1(i);
            for(int j = 0; j < n; j++){
                if(i == j) continue;
                if(isVisited[j]) countSmall++;
            }
            isVisited = new boolean[n];
            bfs2(i);
            for(int j = 0; j < n; j++){
                if(i == j) continue;
                if(isVisited[j]) countBig++;
            }

            if(countSmall >= standard || countBig >= standard) result++;
        }


        System.out.println(result);
    }


    static void addGraph1(int x, int y){
        arr1[x].add(y);
    }

    static void addGraph2(int x, int y){
        arr2[y].add(x);
    }

    static void bfs1(int start){
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        isVisited[start] = true;

        while (!q.isEmpty()) {
            int node = q.poll();
            for(int i = 0; i < arr1[node].size(); i++){
                int next = arr1[node].get(i);
                if(isVisited[next]) continue;
                q.add(next);
                isVisited[next] = true;
            }
        }
    }

    static void bfs2(int start){
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        isVisited[start] = true;

        while (!q.isEmpty()) {
            int node = q.poll();
            for(int i = 0; i < arr2[node].size(); i++){
                int next = arr2[node].get(i);
                if(isVisited[next]) continue;
                q.add(next);
                isVisited[next] = true;
            }
        }
    }
}
