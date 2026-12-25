import java.io.BufferedReader;
import java.io.InputStreamReader;

public class BOJ14581 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();

        StringBuilder sb = new StringBuilder();

        sb.append(":fan::fan::fan:").append("\n");
        sb.append(":fan::").append(s).append("::fan:").append("\n");
        sb.append(":fan::fan::fan:").append("\n");


        System.out.println(sb);
    }
}
