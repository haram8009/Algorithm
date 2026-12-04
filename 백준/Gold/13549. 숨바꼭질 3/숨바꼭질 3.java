import java.util.*;

public class Main {
    public static void main(String[] args) {
        int MAXN = 100000;
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] dp = new int[MAXN+1];
        Arrays.fill(dp, Integer.MAX_VALUE); 

        Deque<Node> q = new ArrayDeque<>();
        dp[n]=0;
        q.offer(new Node(n, 0));

        while(!q.isEmpty()){
            Node node = q.poll();
            int num = node.num;
            int cnt = node.cnt;

            if(dp[num]!=cnt) continue;
            
            if(num==k){
                System.out.println(cnt);
                return;
            }
            

            if (num * 2 <= MAXN && dp[num * 2] > cnt) {
                dp[num * 2] = cnt;
                q.offerFirst(new Node(num * 2, cnt));
            }

            if (num > 0 && dp[num - 1] > cnt + 1) {
                dp[num - 1] = cnt + 1;
                q.offerLast(new Node(num - 1, cnt + 1));
            }

            if (num < MAXN && dp[num + 1] > cnt + 1) {
                dp[num + 1] = cnt + 1;
                q.offerLast(new Node(num + 1, cnt + 1));
            }
            
        }
    }

    static class Node{
        int num;
        int cnt;
        Node(int num, int cnt){
            this.num = num;
            this.cnt = cnt;
        }
    }
}