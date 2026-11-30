import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ1654 {
    static int n, k;
    static int[] arr;
    static long result;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());

        arr = new int[n];
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++){
            arr[i] = Integer.parseInt(br.readLine());
            if(arr[i] > max) max = arr[i];
        }

        long left = 1;
        long right = max;

        while (left <= right) {
            long mid = (left + right) / 2;
            long sum = 0;
            for(int i = 0; i < n; i++){
                sum += (arr[i] / mid);
            }

            if(sum < k){
                right = mid - 1;
            } else {
                result = mid;
                left = mid + 1;
            }
        }


        System.out.println(result);
    }
}
