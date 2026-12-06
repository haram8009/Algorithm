import java.util.*;

public class Main {
    static int n;
    static int m;
    static int[] numbers;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        numbers = new int[m];
        dfs(0, 1);
    }

    static void dfs(int depth, int start){
        if(depth == m){
            for(int num : numbers){
                System.out.print(num+" ");
            }
        System.out.println();
        return;
        }

        for(int i=start; i<=n; i++){
            numbers[depth] = i;
            dfs(depth+1, i+1);        
        }
    }
}