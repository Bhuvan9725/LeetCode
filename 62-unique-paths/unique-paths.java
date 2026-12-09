class Solution {
    public int paths(int i,int j,int m,int n,int table[][]){
        if(i>=m || j>=n){
            return 0;
        } 
        if(i==m-1 || j==n-1){
            return 1;
        }
        if(table[i][j]!=-1){
            return table[i][j];
        }
        return table[i][j]=paths(i+1,j,m,n,table)+paths(i,j+1,m,n,table);

    }
    public int uniquePaths(int m, int n) {
        int table[][]=new int[m][n];
        for(int t[]:table){
            Arrays.fill(t,-1);
        }
        return paths(0,0,m,n,table);
    }
}