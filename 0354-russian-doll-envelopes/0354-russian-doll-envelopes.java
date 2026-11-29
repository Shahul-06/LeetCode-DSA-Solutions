class Solution {
    public int maxEnvelopes(int[][] envelopes) {
        Arrays.sort(envelopes,(a,b)->{
            if(a[0]==b[0]){
                return b[1]-a[1];
            }
            else{
                return a[0]-b[0];
            }
        });
        int tail[]=new int[envelopes.length];
        int size=0;
        for(int [] eve : envelopes){
            int num = eve[1];
            int left=0;
            int right=size;
            while(left<right){
                int mid = left+(right-left)/2;
                if(tail[mid]<num){
                    left=mid+1;
                }
                else{
                    right=mid;
                }
            }
            tail[left]=num;
            if(left==size){
                size++;
            }
        }
        return size;
    }
}