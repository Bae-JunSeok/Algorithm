import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;

public class BOJ16954 { // 시뮬레이션 + bfs
    // 8방으로 움직이거나, 움직이지 않을 수 있음
    static char[][] map = new char[8][8];
    static boolean[][] isVisited;
    static int[] dx = new int[]{-1, 0, 1, 0, 1, 1, -1, -1, 0};
    static int[] dy = new int[]{0, -1, 0, 1, -1, 1, -1, 1, 0};
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        for(int i = 0; i < 8; i++){
            String input = br.readLine();
            for(int j = 0; j < 8; j++){
                map[i][j] = input.charAt(j);
            }
        }

        System.out.println(bfs(7, 0));
        
    }

    static int bfs(int startX, int startY){
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{startX, startY});

        int time = 0;

        while (!q.isEmpty()) {
            if(time == 8){
                return 1;
            }

            isVisited = new boolean[8][8];

            int size = q.size();

            for(int i = 0; i < size; i++){
                int[] node = q.poll();

                int curX = node[0];
                int curY = node[1];
                if(map[curX][curY] == '#') continue;
                
                for(int dir = 0; dir < 9; dir++){
                    int nx = curX + dx[dir];
                    int ny = curY + dy[dir];
                    if(nx < 0 || nx >= 8 || ny < 0 || ny >= 8) continue;
                    if(isVisited[nx][ny] || map[nx][ny] == '#') continue;
                    q.add(new int[]{nx, ny}); 
                    isVisited[nx][ny] = true;
                }
            }

            move();

            time++;
        }

        return 0;
    }

    static void move(){
        for(int i = 7; i >= 0; i--){
            for(int j = 0; j < 8; j++){
                int nx = -1;
                if(map[i][j] == '#'){
                    nx = i + 1;
                    if(nx >= 8){
                        map[i][j] = '.';
                    } else {
                        map[i][j] = '.';
                        map[nx][j] = '#';
                    }
                }
            }
        }
    }
}
