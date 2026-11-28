class Solution {
    public int characterReplacement(String s, int k) {
        
        char[] chrs = s.toCharArray();
        int len = chrs.length;
        int maxCounter=0;
        int maxFreq=0;
        int[] freq = new int[26];
        int windowlen=0;
        int a=0;
        for(int i=0;i<len;i++){
            freq[chrs[i]-'A']++;
            maxFreq=Math.max(maxFreq,freq[chrs[i]-'A']);
            windowlen++;
            if(windowlen-maxFreq>k){
                freq[chrs[a]-'A']--;
                a++;
                windowlen--;
                //System.out.println(windowlen);
            }

        }
        return windowlen;
    }
}
