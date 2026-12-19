class Solution {
    public boolean checkValidString(String s) {
        int min=0,max=0;
        char[] arr=s.toCharArray();
        for(int i=0;i<arr.length;i++){
            if(arr[i]=='(') {
                max++;
                min++;
            }
            else if(arr[i]==')'){
                max--;
                min--;
            }
            else{
                max++;
                min--;
            }
              if(max<0) return false;
              if(min<0) min=0;
        }
      
        return min==0;
    }
}
