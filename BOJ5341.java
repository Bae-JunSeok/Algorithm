import java.io.BufferedReader;
import java.io.InputStreamReader;

public class BOJ5341 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        while(true){
            int n = Integer.parseInt(br.readLine());
            int result = 0;

            if(n == 0) break;

            for(int i = n; i >= 1; i--){
                result += i;
            }

            sb.append(result).append("\n");
        }

        System.out.print(sb);
    }
}