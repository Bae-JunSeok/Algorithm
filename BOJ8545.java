import java.io.BufferedReader;
import java.io.InputStreamReader;

public class BOJ8545 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();

        String s1 = "";

        for(int i = s.length() - 1; i >= 0; i--){
            s1 += s.charAt(i);
        }

        System.out.println(s1);
    }
}