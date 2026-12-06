import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class BOJ1253_1 {
    static int n;
    static int[] arr;
    static int result;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());

        arr = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(arr);

        for(int i = 0; i < n; i++){
            int left = 0;
            int right = n - 1;

            while (left < right) {
                if(left == i){
                    left++;
                    continue;
                }

                if(right == i){
                    right--;
                    continue;
                }

                int sum = arr[left] + arr[right];

                if(sum < arr[i]){
                    left++;
                } else if(sum > arr[i]){
                    right--;
                } else if(sum == arr[i]){
                    result++;
                    break;
                }
            }
        }

        System.out.println(result);
    }
}
