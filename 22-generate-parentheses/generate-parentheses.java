class Solution {
    private void parenthesis(List<String> ls,int op,int cp,String temp,int n){
        if(op==n && cp==n){
            ls.add(temp);
        }
        if(op<n){
            parenthesis(ls,op+1,cp,temp+"(",n);
        }
        if(cp<op){
            parenthesis(ls,op,cp+1,temp+")",n);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> ls=new ArrayList<>();
        int op=0;
        int cp=0;
        String temp="";
        parenthesis(ls,op,cp,temp,n);
        return ls;
    }
}