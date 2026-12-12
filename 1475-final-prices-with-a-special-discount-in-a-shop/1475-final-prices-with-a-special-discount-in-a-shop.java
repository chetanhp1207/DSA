class Solution {
    public int[] finalPrices(int[] prices) {
        Stack<Integer> st=new Stack<>();
        for(int i=prices.length-1;i>=0;i--){
            int temp=prices[i];
            while(!st.isEmpty() && st.peek()>temp){
                st.pop();
            }
            if(!st.isEmpty()){
                prices[i]=temp-st.peek();
            }
            st.push(temp);
        }
        return prices;
    }
}