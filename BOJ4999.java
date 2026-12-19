import java.io.BufferedReader;
import java.io.InputStreamReader;

public class BOJ4999 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        String s2 = br.readLine();
        if(s.length() >= s2.length()){
            System.out.println("go");
        } else {
            System.out.println("no");
        }
    }
}
