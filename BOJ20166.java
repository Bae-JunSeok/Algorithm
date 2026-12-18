import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.StringTokenizer;

public class BOJ20166 {
    static int n, m, k;
    static String[][] map;
    static HashMap<String, Integer> hash = new HashMap<>();
    static StringBuilder sb = new StringBuilder();

    static int[] dx = new int[]{-1, 0, 1, 0, -1, -1, 1, 1};
    static int[] dy = new int[]{0, -1, 0, 1, -1, 1, -1, 1};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());

        map = new String[n][m];

        for(int i = 0; i < n; i++){
            String[] s = br.readLine().split("");
            for(int j = 0; j < m; j++){
                map[i][j] = s[j];
            }
        }

        // 모든 위치에서 DFS 시작
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                dfs(i, j, map[i][j]);
            }
        }

        // 신이 좋아하는 문자열 입력 및 조회
        for(int i = 0; i < k; i++){
            String str = br.readLine();
            sb.append(hash.getOrDefault(str, 0)).append("\n");
        }

        System.out.print(sb);
    }

    static void dfs(int curX, int curY, String str){

        // 만들어진 문자열의 등장 횟수 증가
        hash.put(str, hash.getOrDefault(str, 0) + 1);

        // 최대 길이가 5이므로 탐색 종료
        if(str.length() == 5) return;

        for(int dir = 0; dir < 8; dir++){
            int nx = curX + dx[dir];
            int ny = curY + dy[dir];

            if(nx < 0) nx = n - 1;
            if(nx >= n) nx = 0;
            if(ny < 0) ny = m - 1;
            if(ny >= m) ny = 0;

            dfs(nx, ny, str + map[nx][ny]);
        }
    }
}