import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class BOJ7576 {
    static int n, m;
    static int[] dx = new int[]{-1, 0, 1, 0};
    static int[] dy = new int[]{0, -1, 0, 1};
    static int[][] map;
    static boolean[][] isVisited;
    static Queue<int[]> q = new LinkedList<>();
    static int[][] dist;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        m = Integer.parseInt(st.nextToken());
        n = Integer.parseInt(st.nextToken());

        map = new int[n][m];
        isVisited = new boolean[n][m];
        boolean everyTomatoRiped = true;
        dist = new int[n][m];
        for(int i = 0; i < n; i++){
            Arrays.fill(dist[i], -1);
        }

        for(int i = 0; i < n; i++){
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < m; j++){
                map[i][j] = Integer.parseInt(st.nextToken());
                if(map[i][j] == 0){
                    everyTomatoRiped = false;
                }
                if(map[i][j] == 1){
                    q.add(new int[]{i, j});
                    isVisited[i][j] = true;
                    dist[i][j] = 0;
                }
            }
        }

        if(everyTomatoRiped){
            System.out.println(0);
            return ;
        } else {
            while (!q.isEmpty()) {
                int[] node = q.poll();
                int curX = node[0];
                int curY = node[1];
                for(int dir = 0; dir < 4; dir++){
                    int nx = curX + dx[dir];
                    int ny = curY + dy[dir];
                    if(nx < 0 || nx >= n || ny < 0 || ny >= m) continue;
                    if(isVisited[nx][ny] || map[nx][ny] == -1) continue;
                    q.add(new int[]{nx, ny});
                    isVisited[nx][ny] = true;
                    dist[nx][ny] = dist[curX][curY] + 1;
                }
            }

            boolean everyTomatoCanRip = true;
            int max = Integer.MIN_VALUE;
            for(int i = 0; i < n; i++){
                for(int j = 0; j < m; j++){
                    if(dist[i][j] > max){
                        max = dist[i][j];
                    }
                    if(map[i][j] != - 1 && dist[i][j] == -1){
                        everyTomatoCanRip = false;
                    }
                }
            }
            if(everyTomatoCanRip){
                System.out.println(max);
            } else {
                System.out.println(-1);
            }
            
        }
    }
}
