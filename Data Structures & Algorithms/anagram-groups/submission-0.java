class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>>res=new ArrayList<>();
        HashMap<String,List<String>>map=new HashMap();
        for(String str:strs){
            char []arr=str.toCharArray();
            Arrays.sort(arr); //to get the key sorted
            String key=String.valueOf(arr);
            if(!map.containsKey(key)){
                map.put(key,new ArrayList<>());
            }
            map.get(key).add(str);
        }
        for(List<String>list:map.values()){
            res.add(list);
        }
        return res;
    }
}
