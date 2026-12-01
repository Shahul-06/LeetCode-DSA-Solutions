class Solution {
    public int maxSumAfterPartitioning(int[] arr, int k) {
       int n = arr.length;
       int dp[]=new int[n+1];
       for(int i=n-1;i>=0;i--){
         int maxval=0;
         for(int j=i;j<Math.min(n,i+k);j++){
              maxval=Math.max(maxval,arr[j]);
              int len = j-i+1;
              int maxsum=(maxval*len)+dp[j+1];
              dp[i]=Math.max(dp[i],maxsum);
         }
       }
       return dp[0];
    }
}