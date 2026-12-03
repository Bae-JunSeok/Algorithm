import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ2343 {
    static int n, m;
    static int[] arr;
    static int result;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        arr = new int[n];
        st = new StringTokenizer(br.readLine());
        int sum = 0;
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++){
            arr[i] = Integer.parseInt(st.nextToken());
            sum += arr[i];
            if(max < arr[i]){
                max = arr[i];
            }
        }

        int left = max;
        int right = sum;

        while (left <= right) {
            int mid = (left + right) / 2;

            int count = 1;
            int total = 0;
            for(int i = 0; i < n; i++){
                if(total + arr[i] > mid){
                    count++;
                    total = arr[i];
                } else {
                    total += arr[i];
                }
            }

            if(count <= m){ // count가 m보다 작다는 것 -> 더 작게할 수 있다는 뜻
                right = mid - 1;
                result = mid;
            } else { // count가 m보다 크거나 같다는 의미 -> 더 크게 해야한다는 의미
                left = mid + 1;
            }

        }

        System.out.println(result);
    }
}
