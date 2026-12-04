class Solution {
    private boolean isvalid(int[] nums,int maxsum,int k){
        int sum=0;
        int count=1;
        for(int n:nums){
            if(sum+n<=maxsum){
                sum+=n;
            }else{
                sum=n;
                count++;
            }
        }
        return count<=k;
    }
    public int splitArray(int[] nums, int k) {
        int low=0;
        int high=0;
        for(int n:nums){
            low=Math.max(low,n);
            high+=n;
        }
        while(low<=high){
            int mid=low+(high-low)/2;
            if(isvalid(nums,mid,k)){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return low;
    }
}