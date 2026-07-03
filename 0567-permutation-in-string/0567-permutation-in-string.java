class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length()){
            return false;
        }
        int x[]=new int[26];
        int y[]=new int[26];

        for(int i=0;i<s1.length();i++){
            x[s1.charAt(i)-'a']++;
            y[s2.charAt(i)-'a']++;
        }
        if(Arrays.equals(x,y)){
            return true;
        }
        for(int i=s1.length();i<s2.length();i++){
            y[s2.charAt(i)-'a']++;

            y[s2.charAt(i-s1.length())-'a']--;

         if(Arrays.equals(x,y)){
                return true;
            }
        }
        return false;
    }
}