class Solution {
    private boolean isPossible(int[] bloomDay,int day,int m,int k){
        int cnt=0;
        int n=bloomDay.length;
        int noofdays=0;
        for(int i=0;i<n;i++){
            if(bloomDay[i]<=day){
                cnt++;
            }else{
                noofdays+=cnt/k;
                cnt=0;
            }
        }
        noofdays+=cnt/k;
        if(noofdays>=m){
            return true;
        }else{
            return false;
        }
    }
    public int minDays(int[] bloomDay,int m, int k) {
        int n=bloomDay.length;
        int low=bloomDay[0];
        int high=bloomDay[0];
        if(n<(long)m*k){
            return -1;
        }
        for(int b:bloomDay){
            low=Math.min(low,b);
            high=Math.max(high,b);
        }
        while(low<high){
            int mid=low+(high-low)/2;
            if(isPossible(bloomDay,mid,m,k)==true){
                high=mid;
            }else{
                low=mid+1;
            }
        }
        return low;
    }
}