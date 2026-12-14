class Solution {
    public String reverseWords(String s) {
        String[] s1=s.trim().split("\\s+");
        reverse(s1);
        return String.join(" ",s1);
    }
   String[] reverse(String[] s){
            int i=0,j=s.length-1;
            while(i<j){
                String temp=s[i];
                s[i]=s[j];
                s[j]=temp;
                i++;j--;
            }
    return s;
    }
}