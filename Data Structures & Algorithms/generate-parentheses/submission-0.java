class Solution {
    public void generate(int open,int close,int n,String str,List<String> res){
        if(str.length()==2*n){
            res.add(str);
            return;
        }
        if(open<n){
            generate(open+1,close,n,str+"(",res);
        }
        if(close<open){
            generate(open,close+1,n,str+")",res);

        }
    }
    public List<String> generateParenthesis(int n) {
        int open=0,close=0;
        List<String> res=new ArrayList<>();
        generate(0,0,n,"",res);
        return res;
    }
}
