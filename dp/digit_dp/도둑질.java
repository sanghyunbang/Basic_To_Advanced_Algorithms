// https://school.programmers.co.kr/learn/courses/30/lessons/42897

class Solution {
    
    public int solution(int[] money) {
        int n = money.length;
        
        int[][] dp = new int[n][2];
        
        // [0][0] 0번 안뽑는 경우
        final int _zero = 0;
        
        // [0][1] 0번을 뽑는 경우
        final int zero = 1;
        
        dp[0][_zero] = 0;
        dp[0][zero] = money[0];
        
        // _zero case : 1 부터 n-1까지
        dp[1][_zero] = money[1];
        for (int i = 2; i < n; i++) {
            dp[i][_zero] = Math.max(dp[i-1][_zero], dp[i-2][_zero] + money[i]);
        }
        
        // zero case : 2부터 n-2까지
        dp[1][zero] = dp[0][zero]; 
        for (int i = 2; i < n-1; i++) {
            dp[i][zero] = Math.max(dp[i-1][zero], dp[i-2][zero] + money[i]);
        }
        dp[n-1][zero] = dp[n-2][zero];
        
        
        int answer = Math.max(dp[n-1][_zero], dp[n-1][zero]);
        return answer;
    }
}
