class Solution {
    public int characterReplacement(String s, int k) {
        HashMap <Character,Integer> map=new HashMap<>();
        int maxlen=0;
        int left=0;
            int maxfreq=0;
        for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        map.put(ch,map.getOrDefault(ch,0)+1);
         maxfreq=Math.max(maxfreq,map.get(ch));
        int chg=i-left+1-(maxfreq);
        if(chg>k){
            map.put(s.charAt(left),map.get(s.charAt(left))-1);
            if(map.get(s.charAt(left))==0) map.remove(s.charAt(left));
            left++;

        }
        maxlen=Math.max(i-left+1,maxlen);
        }
        return maxlen;
    }
}
