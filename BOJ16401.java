import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class BOJ16401 {
    static int n, m;
    static int[] arr;
    static int result;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        arr = new int[m];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < m; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(arr);

        

        int left = 1;
        int right = arr[arr.length - 1];

        while (left <= right) {
            int mid = (left + right) / 2;
            int count = 0;

            for(int i = 0; i < m; i++){
                count += (arr[i] / mid);
            }

            if(count < n){
                right = mid - 1;
            } else {
                left = mid + 1;
                result = mid;
            }
        }
        
        System.out.println(result);
    }
}
