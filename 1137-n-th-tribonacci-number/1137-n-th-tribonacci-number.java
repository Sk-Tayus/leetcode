class Solution {
    static int[] dp;
    public int fn(int n) {
        if(n==0) return 0;
        if(n==1 || n==2) return 1;
        if(dp[n]!=0) return dp[n];
        return dp[n] = fn(n-3) + fn(n-2) + fn(n-1);
    }
    public int tribonacci(int n) {
        dp = new int[n+1];
        // Arrays.fill(dp,-1);
        return fn(n);
    }
}