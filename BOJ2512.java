import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class BOJ2512 {
    static int n;
    static int r;
    static long max = Long.MIN_VALUE;
    static long min = Long.MAX_VALUE;
    static long sum;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        int[] arr = new int[n];
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++){
            arr[i] = Integer.parseInt(st.nextToken());
            if(arr[i] > max){
                max = arr[i];
            }

            if(arr[i] < min){
                min = arr[i];
            }
        }

        r = Integer.parseInt(br.readLine());

        
        Arrays.sort(arr);

        for(int i = 0; i < n; i++){
            sum += arr[i];
        }

        if(sum <= r){
            System.out.println(arr[n - 1]);
            return ;
        }

        int left = 0;
        int right = arr[n - 1];
        int result = 0;
        while (left <= right) {
            int mid = (left + right) / 2;
            
            sum = 0;
            for(int i = 0; i < n; i++){
                if(arr[i] >= mid){
                    sum += mid;
                } else {
                    sum += arr[i];
                }
            }

            if(sum <= r){ // 좀 더 늘려도 됨
                left = mid + 1;
                result = mid;
            } else {
                right = mid - 1;
            } 
        }

        System.out.println(result);
    }
}
