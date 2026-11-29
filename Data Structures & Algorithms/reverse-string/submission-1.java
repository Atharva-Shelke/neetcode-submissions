class Solution {
    public void reverseString(char[] s) {
        Deque<Character> st=new ArrayDeque<>();
        for(char c:s){
            st.push(c);
        }
        for(int i=0;i<s.length;i++){
            s[i]=st.peek();
            st.pop();
        }
    }
}