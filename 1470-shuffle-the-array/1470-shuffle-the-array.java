class Solution {
    public int[] shuffle(int[] nums, int n) {
        int a[]=new int[2*n];
        int i=0,j=n;
        while(i<n){
            a[2*i]=nums[i];
            a[2*i+1]=nums[j];
            i++;
            j++;
        }
       return a; 
    }
}