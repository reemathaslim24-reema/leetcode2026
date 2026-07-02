class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans=new ArrayList<>();
        if(p.length()>s.length()){
            return ans;
        }
        int[] x=new int[26];

        int[] y=new int[26];

        for(int i=0;i<p.length();i++){
            x[p.charAt(i)-'a']++;
            y[s.charAt(i)-'a']++;
        }
        if(Arrays.equals(x,y)){
            ans.add(0);
        }

        for(int i=p.length();i<s.length();i++){
            y[s.charAt(i)-'a']++;

            y[s.charAt(i-p.length())-'a']--;

             if(Arrays.equals(x,y)){
            ans.add(i-p.length()+1);
        }
        }
       
        return ans;
        
    }
}