import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Stack;

public class BOJ2668 {
    static int n;
    static ArrayList<Integer>[] arr;
    static ArrayList<Integer> result = new ArrayList<>();
    static boolean[] isVisited;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        arr = new ArrayList[n + 1];
        for(int i = 1; i <= n; i++){
            arr[i] = new ArrayList<>();
        }

        for(int i = 1; i <= n; i++){
            int y = Integer.parseInt(br.readLine());
            addGraph(i, y);
        }

        
        for(int i = 1; i <= n; i++){
            isVisited = new boolean[n + 1];
            if(dfs(i)){
                result.add(i);
            }
        }

        System.out.println(result.size());
        for(int i = 0; i < result.size(); i++){
            System.out.println(result.get(i));
        }
        
    }

    static void addGraph(int x, int y){
        arr[x].add(y);
    }

    static boolean dfs(int startX){
        Stack<int[]> s = new Stack<>();
        s.add(new int[]{startX, 0});

        while (!s.isEmpty()) {
            int[] node = s.pop();
            int curX = node[0];
            int curCount = node[1];
            if(curCount != 0 && curX == startX) return true;
            for(int i = 0; i < arr[curX].size(); i++){
                int next = arr[curX].get(i);
                if(isVisited[next]) continue;
                isVisited[next] = true;
                s.add(new int[]{next, curCount + 1});
            }
        }


        

        return false;
    }
    
}
