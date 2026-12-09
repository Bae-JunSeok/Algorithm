import java.io.BufferedReader;
import java.io.InputStreamReader;

public class BOJ24416 {
    static int n;
    static int recur, dp;
    static int[] arr = new int[41];
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());

        fibRecur(n);
        fibDp(n);
        
        System.out.println(recur + " " + dp);
    }

    static void fibRecur(int n){
        
        if(n == 1 || n == 2){
            recur++;
            return ;
        } else {
            fibRecur(n - 1);
            fibRecur(n - 2);
        }
    }

    static void fibDp(int n){
        arr[1] = 1;
        arr[2] = 1;
        for(int i = 3; i <= n; i++){
            arr[i] = arr[i - 1] + arr[i - 2];
            dp++;
        }
    }
}
