class Solution {
    public String removeDuplicates(String s, int k) {
        Deque<int[]> st=new ArrayDeque<>();
        for(char c:s.toCharArray()){
            if(!st.isEmpty() && (char)st.peek()[0]==c){
                st.peek()[1]++;
            } else{
                st.push(new int[]{c,1});
            }

            if(st.peek()[1]==k){
                st.pop();
            }
            
        }

        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            // int[] top=st.pop();
            // sb.append(String.valueOf((char) top[0]).repeat(top[1]));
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