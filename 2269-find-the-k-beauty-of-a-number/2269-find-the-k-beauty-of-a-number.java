class Solution {
    public int divisorSubstrings(int num, int k) {
        int count=0;
        String s=String.valueOf(num);
         String s1=s.substring(0,k);
         int val=Integer.parseInt(s1);
         if(val!=0 && num%val==0)
            count++;
        for(int i=1;i<=s.length()-k;i++){
            s1=s.substring(i,i+k);
            val=Integer.parseInt(s1);
            if(val!=0 && num%val==0)
                count++;
        }
        return count;
    }
}