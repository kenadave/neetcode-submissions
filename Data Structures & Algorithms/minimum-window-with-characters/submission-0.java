class Solution {
    public String minWindow(String s, String t) {
        if(s==null || t==null || s.length() < t.length()){
            return "";
        }
        int[] targetCount = new int[128];
        for(char cc : t.toCharArray()){
            targetCount[cc]++;
        }
        int left=0;
        int right=0;
        int minLen = Integer.MAX_VALUE;
        int minStart =0;
        int required = t.length();
        char[] sChars = s.toCharArray();
        for(char cc : sChars){
            if(targetCount[cc]>0){
                required--;
            }
            targetCount[cc]--;
            right++;
            while(required==0){
                char lChar = sChars[left];
                if(right-left<minLen){
                    minLen = right-left;
                    minStart = left;
                }
                targetCount[lChar]++;
                if(targetCount[lChar]>0){
                    required++;
                }
                left++;
            }
        }
        return minLen == Integer.MAX_VALUE?"":s.substring(minStart,minStart+minLen);
    }
}
