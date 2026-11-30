class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] res=new int[temperatures.length];
        res[temperatures.length-1]=0;
        Deque<Integer> st=new ArrayDeque<>();
        st.push(temperatures.length-1);

        for(int i = temperatures.length-2;i>=0;i--){
            while(!st.isEmpty() && temperatures[st.peek()]<=temperatures[i]){
                st.pop();
            }
            if(st.isEmpty()){
                res[i]=0;
            }else{
                res[i]=st.peek()-i;
            }
            st.push(i);
        }
        return res;
    }
}
