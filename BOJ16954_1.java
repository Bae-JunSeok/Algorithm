import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;

public class BOJ16954_1 {
    static int[] dx = new int[]{-1, 0, 1, 0, -1, -1, 1, 1, 0};
    static int[] dy = new int[]{0, -1, 0, 1, -1, 1, -1, 1, 0};
    static char[][] map = new char[8][8];
    static boolean[][] isVisited;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        for(int i = 0; i < 8; i++){
            String s = br.readLine();
            for(int j = 0; j < 8; j++){
                map[i][j] = s.charAt(j);
            }
        }

        System.out.println(bfs(7, 0));
    }

    static int bfs(int startX, int startY){
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{startX, startY});

        int time = 0;

        while (!q.isEmpty()) {
            isVisited = new boolean[8][8];
            
        }
    }

    static void move(){
        for(int i = 0; i < 8; i++){
            for(int j = 0; j < 8; j++){
                if(map[i][j] == '#'){

                }
            }
        }
    }
}
