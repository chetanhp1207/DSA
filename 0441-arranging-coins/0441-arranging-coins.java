class Solution {
    public int arrangeCoins(int n) {
        long low=0,high=n;
        while(low<=high){
            long mid=(low+high)/2;
            long coin=(mid*(mid+1))/2;

            if (coin<=n) 
                low=mid+1;
             else 
                high=mid-1;
            
        }
        
        return (int)high;
    }
}