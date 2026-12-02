class Solution {
    public int twoCitySchedCost(int[][] costs) {
        int N = costs.length;
        Arrays.sort(costs, (a,b)->
        Long.compare((long) a[0]-a[1] , (long) b[0]-b[1])
        );
        int total =0;
        int n = costs.length/2;
        for(int i=0; i<N;i++){
            if(i<n){
                total +=costs[i][0];
            }
            else{
                total +=costs[i][1];
            }
        }
        return total;
    }
}