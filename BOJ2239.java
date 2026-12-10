import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class BOJ2239 {
    static int[][] map = new int[9][9];
    static ArrayList<int[]> arr = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        for(int i = 0; i < 9; i++){
            String input = br.readLine();

            for(int j = 0; j < 9; j++){
                map[i][j] = input.charAt(j) - '0';

                // 빈칸의 좌표 저장
                if(map[i][j] == 0){
                    arr.add(new int[]{i, j});
                }
            }
        }

        dfs(0);
    }

    static void dfs(int depth){

        // 모든 빈칸을 채웠을 경우
        if(depth == arr.size()){
            print();
            System.exit(0);
        }

        int x = arr.get(depth)[0];
        int y = arr.get(depth)[1];

        for(int i = 1; i <= 9; i++){

            if(check(x, y, i)){
                map[x][y] = i;

                dfs(depth + 1);

                map[x][y] = 0;
            }
        }
    }

    static boolean check(int x, int y, int num){

        // 가로, 세로 확인
        for(int i = 0; i < 9; i++){
            if(map[x][i] == num) return false;
            if(map[i][y] == num) return false;
        }

        // 3 x 3 영역의 시작 좌표
        int startX = (x / 3) * 3;
        int startY = (y / 3) * 3;

        // 3 x 3 영역 확인
        for(int i = startX; i < startX + 3; i++){
            for(int j = startY; j < startY + 3; j++){
                if(map[i][j] == num) return false;
            }
        }

        return true;
    }

    static void print(){
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                sb.append(map[i][j]);
            }
            sb.append("\n");
        }

        System.out.print(sb);
    }
}