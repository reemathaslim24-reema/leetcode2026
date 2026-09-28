class Solution {
    public boolean isIsomorphic(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        HashMap<Character,Character>mapS=new HashMap<>();
        HashMap<Character,Character>mapT=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char a=s.charAt(i);
            char b=t.charAt(i);

            while(mapS.containsKey(a) && mapS.get(a)!=b){
                return false;
            }
            while(mapT.containsKey(b)&& mapT.get(b)!=a){
                return false;
            }
            mapS.put(a,b);
            mapT.put(b,a);
        }
        return true;
        
    }
}