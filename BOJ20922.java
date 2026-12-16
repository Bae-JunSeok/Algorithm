import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ20922 {
    static int n, k;
    static int[] arr;
    static int[] numbers = new int[100001];
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());

        arr = new int[n];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int left = 0;
        int right = 0;
        int result = 0;

        while (right < n) {
            numbers[arr[right]]++;

            while(numbers[arr[right]] > k){
                numbers[arr[left]]--;
                left++;
            }

            result = Math.max(result, right - left + 1);
            right++;
        }

        System.out.println(result);
    }
}
