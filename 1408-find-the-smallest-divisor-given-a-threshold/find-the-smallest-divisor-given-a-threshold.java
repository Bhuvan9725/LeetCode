class Solution {
    private boolean canDivide(int[] nums,int div,int threshold){
        int total=0;
        for(int num:nums){
            total+=(num+div-1)/div;
            if(total>threshold){
                return false;
            }
        }
        return total<=threshold;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        long totalsum=0;
        int high=0;
        for(int n:nums){
            totalsum+=n;
            high=Math.max(high,n);
        }
        if(threshold>=totalsum){
            return 1;
        }
        if (threshold == nums.length) {
          return high;
        }
        int low=1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(canDivide(nums,mid,threshold)){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return low;
    }
}