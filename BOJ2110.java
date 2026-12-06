import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class BOJ2110 {
    static int n, c;
    static int[] arr;
    static int[] arr2;
    static int min = Integer.MAX_VALUE;
    static int result;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        c = Integer.parseInt(st.nextToken());

        arr = new int[n];
        arr2 = new int[c];
        for(int i = 0; i < n; i++){
            arr[i] = Integer.parseInt(br.readLine());
        }

        Arrays.sort(arr);

        dfs(0, 0);

        System.out.println(result);
    }

    static void dfs(int cnt, int depth){
        if(depth == c){
            int min = Integer.MAX_VALUE;
            for(int i = 0; i < c - 1; i++){
                int r = arr2[i + 1] - arr2[i];
                min = Math.min(min, r);
            }
            result = Math.max(result, min);
            return ;
        }

        for(int i = cnt; i < n; i++){
            arr2[depth] = arr[i];
            dfs(i + 1, depth + 1);
        }
    }
}
