class Solution {
    public String removeDuplicates(String s, int k) {
        Deque<int[]> st=new ArrayDeque<>();
        for(char c:s.toCharArray()){
            if(!st.isEmpty() && (char)st.peek()[0]==c){
                int peekct=st.peek()[1];
                if(peekct==k-1){
                    st.pop();
                }else{
                    st.pop();
                    st.push(new int[]{c,++peekct});
                }
                continue;
            }
            st.push(new int[]{c,1});
        }

        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            char ch=(char) st.peek()[0];
            int ct=st.peek()[1];

            while(ct>0){
                sb.append(ch);
                ct--;
            }
            st.pop();
        }
        return sb.reverse().toString();
    }
}