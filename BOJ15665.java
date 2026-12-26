import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.StringTokenizer;

public class BOJ15665 {
    static int n, m;
    static ArrayList<Integer> arr = new ArrayList<>();
    static int[] result;
    static HashMap<Integer, Integer> hash = new HashMap<>();
    static int size;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        result = new int[m];
        st = new StringTokenizer(br.readLine());

        for(int i = 0; i < n; i++){
            int input = Integer.parseInt(st.nextToken());
            hash.put(input, hash.getOrDefault(input, 0) + 1);
        }

        for(int key : hash.keySet()){
            arr.add(key);
        }

        size = arr.size();

        Collections.sort(arr);

        dfs(0);

        System.out.print(sb);
    }

    static void dfs(int cnt){
        if(cnt == m){
            for(int i = 0; i < m; i++){
                sb.append(result[i]).append(" ");
            }
            sb.append("\n");
            return;
        }

        for(int i = 0; i < size; i++){
            result[cnt] = arr.get(i);
            dfs(cnt + 1);
        }
    }
}