class Solution {
    public String mergeAlternately(String word1, String word2) {
        String merged = "";
        int i =0;
        int j=0;

        while(i<word1.length() || j<word2.length()){
            if(i<word1.length()){
                merged = merged+word1.charAt(i);
                i++;
            }
            if(j<word2.length()){
                merged = merged+word2.charAt(j);
                j++;
            }           
        }
        return merged;
    }
}