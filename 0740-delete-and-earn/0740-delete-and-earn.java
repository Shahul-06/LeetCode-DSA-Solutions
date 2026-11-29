class Solution {
    public int deleteAndEarn(int[] nums) {
           int max=0;
           for(int num :nums){
            max=Math.max(max,num);
           }
           int point []= new int [max+1];
           for(int num:nums){
            point[num]+=num;
           }
           int dp[]= new int[max+1];
           dp[0]=point[0];
           if(max >=1){
            dp[1]=Math.max(point[0],point[1]);
           }
           for(int i=2;i<=max;i++){
            dp[i]=Math.max(dp[i-1],dp[i-2]+point[i]);
           }
           return dp[max];
    }
}