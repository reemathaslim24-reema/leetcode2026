class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>>map=new HashMap<>();
        for(int i=0;i<strs.length;i++){
            char[] arr=strs[i].toCharArray();
            Arrays.sort(arr);
            String st=new String(arr);
            if(map.containsKey(st)){
                map.get(st).add(strs[i]);

            }
            else{
                  List<String>list=new ArrayList<>();
            list.add(strs[i]);
            map.put(st,list);

            }
          
        }
        return new ArrayList<>(map.values());
    }
}