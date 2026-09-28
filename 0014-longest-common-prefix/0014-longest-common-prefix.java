class Solution {
    public String longestCommonPrefix(String[] strs) {
        int shortest=strs[0].length();
        for(int i=0;i<strs.length;i++){
            if(strs[i].length()<shortest){
                shortest=strs[i].length();
            }
        }
        String ans="";
        for(int i=0;i<shortest;i++){
            char current=strs[0].charAt(i);
            for(int j=1;j<strs.length;j++){
                if(strs[j].charAt(i)!=current){
                    return ans;
                }
            }
            ans=ans+current;
        }
        return ans;
    }
}