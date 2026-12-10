class Solution {
    public double calc(double x,long n){
        if(n==0){
            return 1.0;
        }
        double half=calc(x,n/2);
        if(n%2==0){
            return half*half;
        }
        return x*half*half;
    }
    public double myPow(double x, int n) {
        if(n < 0){
          return 1/calc(x,-n);
        }
        return calc(x,n);
    }
}