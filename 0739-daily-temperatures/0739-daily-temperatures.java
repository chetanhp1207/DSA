class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> st=new Stack<Integer>();
        int[] a=new int[temperatures.length];
        for(int i=0;i<temperatures.length;i++){
            while(!st.isEmpty()&& temperatures[i]>temperatures[st.peek()]){
                int index=st.pop();
                a[index]=i-index;
            }
            st.push(i);
        }
        return a;
    }
}