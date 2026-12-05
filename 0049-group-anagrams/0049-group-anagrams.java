class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String ,List<String>> hm=new LinkedHashMap<>();
        for(String x:strs){
            char[] ch=x.toCharArray();
            Arrays.sort(ch);
            String s1=new String(ch);
            hm.putIfAbsent(s1,new ArrayList<>());
            hm.get(s1).add(x);
        }
        return new ArrayList<>(hm.values());
    }
}