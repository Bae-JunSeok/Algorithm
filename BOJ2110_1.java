import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class BOJ2110_1 {
    static int n, c;
    static int[] arr;
    static int result;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        c = Integer.parseInt(st.nextToken());

        arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = Integer.parseInt(br.readLine());
        }

        Arrays.sort(arr);

        int left = 1;
        int right = arr[n - 1] - arr[0];

        while (left <= right) {
            int mid = (left + right) / 2;

            int count = 1;

            int l = 0;
            
            for(int i = 1; i < n; i++){
                int r = arr[i] - arr[l];
                if(r >= mid){
                    count ++;
                    l = i;
                } else {
                    continue;
                }
            }


            if(count < c){
                right = mid - 1;
            } else {
                left = mid + 1;
                result = mid;
            }
        }

        System.out.println(result);
    }
}
