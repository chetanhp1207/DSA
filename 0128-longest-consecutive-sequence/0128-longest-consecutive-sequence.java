class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> s=new HashSet<Integer>();
        for(int x:nums){
            s.add(x);
        }
        int n=0;
        for(int x:s){
            if(!s.contains(x-1)){
                int count=1;
                while(s.contains(x+1)){
                    x++;
                    count++;
                }
                n=Math.max(count,n);            }
        }
        return n;
    }
}