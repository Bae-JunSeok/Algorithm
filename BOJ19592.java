import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ19592 {
    static int test_case;
    static int n, x, y;
    static int[] arr;
    static double[] result;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder(); // 결과
        test_case = Integer.parseInt(br.readLine()); // 테케 입력
        for(int t = 0; t < test_case; t++){
            StringTokenizer st = new StringTokenizer(br.readLine()); // n, x, y 입력
            n = Integer.parseInt(st.nextToken()); // 몇 개가 있는지
            x = Integer.parseInt(st.nextToken()); // 트랙의 거리
            y = Integer.parseInt(st.nextToken()); // 부스터
            arr = new int[n];
            result = new double[n];
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < n; j++){
                arr[j] = Integer.parseInt(st.nextToken());
            }

            for(int j = 0; j < n; j++){
                result[j] = (double) x / arr[j];
            }

            boolean canWinWithoutBoost = true;
            for(int j = 0; j < n - 1; j++){ // 먼저 부스터 안쓰고 우승 가능한지에 대해서 판단
                if(result[n - 1] >= result[j]) {
                    canWinWithoutBoost = false;
                    break;
                }
            }

            if(canWinWithoutBoost){
                sb.append(0).append("\n");
                continue;
            }

            double minTime = Double.MAX_VALUE;

            for(int j = 0; j < n - 1; j++){
                minTime = Math.min(minTime, result[j]);
            }

            int left = 1;
            int right = y;
            int answer = -1;

            while(left <= right){
                int mid = (left + right) / 2;

                double time = 1 + (double)(x - mid) / arr[n - 1];

                if(time < minTime){
                    answer = mid;
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }

            sb.append(answer).append("\n");
        }

        System.out.println(sb);
    }
}
