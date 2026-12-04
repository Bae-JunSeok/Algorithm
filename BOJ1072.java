import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ1072 {
    static int x, y;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        x = Integer.parseInt(st.nextToken());
        y = Integer.parseInt(st.nextToken());
        int z = (int) ((long) y * 100 / x);
        
        // 만약에 최대 판수를 했는데 승률이 안바뀌면 -1로 하는 걸로 
        if(z >= 99){
            System.out.println(-1);
            return;
        }

        long left = 1;
        long right = 1000000000;
        long result = 0;
        while (left <= right) {
            long mid = (left + right) / 2;

            int percent = (int)((long) (y + mid) * 100 / (x + mid));  

            if(percent == z){ // 승률이 변하지 않으면
                left = mid + 1;
            } else { // 승률이 변하면
                right = mid - 1;
                result = mid;
            }
        }

        System.out.println(result);
    }
}
