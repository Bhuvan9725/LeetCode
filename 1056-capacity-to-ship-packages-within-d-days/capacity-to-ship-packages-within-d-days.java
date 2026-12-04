class Solution {
    private boolean isPossible(int[] weights,int capacity,int days){
        int countDays = 1;
        int load = 0;
        for (int w : weights) {
            if (load + w > capacity) {
                countDays++;
                load = w;
            } else {
                load += w;
            }
        }
        return countDays <= days;
    }
    public int shipWithinDays(int[] weights, int days) {
        int low=0;
        int high=0;
        for(int w:weights){
            high+=w;
            low=Math.max(low,w);
        }
        while(low<=high){
            int mid=low+(high-low)/2;
            if(isPossible(weights,mid,days)){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return low;
    }
}