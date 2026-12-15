class Solution {
    public int climbStairs(int n) {
        int i=1,j=2;
        if(n<=2){
            return n;
        }
        for(int k=3;k<=n;k++){
            int m=i+j;
            i=j;
            j=m;
        }
        return j;
    }
}