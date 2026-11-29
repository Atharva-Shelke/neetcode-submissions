class Solution {
    public void reverseString(char[] s) {
        Deque<Character> st=new ArrayDeque<>();
        for(char c:s){
            st.push(c);
        }
        int i=0;
        while(!st.isEmpty()){
            s[i++]=st.pop();
        }
    }
}