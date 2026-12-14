import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class BOJ2239_1 {
    static int[][] map = new int[9][9];
    static ArrayList<int[]> path = new ArrayList<>();
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        for(int i = 0; i < 9; i++){
            String[] s = br.readLine().split("");
            for(int j = 0; j < 9; j++){
                map[i][j] = Integer.parseInt(s[j]);
                if(map[i][j] == 0){
                    path.add(new int[]{i, j});
                }
            }
        }

        dfs(0);
    }

    static void dfs(int depth){
        if(depth == path.size()){
            print();
            System.exit(0);
        }

        int x = path.get(depth)[0];
        int y = path.get(depth)[1];

        for(int i = 1; i <= 9; i++){
            if(check(x, y, i)){
                map[x][y] = i;

                dfs(depth + 1);

                map[x][y] = 0;
            }
        }
    }

    static boolean check(int x, int y, int z){

        for(int i = 0; i < 9; i++){
            
            if(map[x][i] == z) return false;
            if(map[i][y] == z) return false;
        }

        int startX = (x / 3) * 3;
        int startY = (y / 3) * 3;

        for(int i = startX; i < startX + 3; i++){
            for(int j = startY; j < startY + 3; j++){
                if(map[i][j] == z) return false;
            }
        }

        return true;
    }


    static void print(){
        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                System.out.print(map[i][j]);
            }
            System.out.println();
        }
    }
}
