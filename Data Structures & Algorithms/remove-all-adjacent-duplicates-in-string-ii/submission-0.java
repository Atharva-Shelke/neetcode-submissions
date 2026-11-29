class Solution {
    public String removeDuplicates(String s, int k) {
        Deque<Character> st=new ArrayDeque<>();
        int ct=0;
        for(char c:s.toCharArray()){
            if(st.peek()!=null && st.peek()==c){
                st.push(c);
                for(int i=0;i<k;i++){
                    if(st.peek()!=null && st.peek()==c){
                        st.pop();
                        ct++;
                        continue;
                    }
                    break;
                }
                if(ct==k){
                    ct=0;
                }else{
                    while(ct>0){
                        st.push(c);
                        ct--;
                    }
                }
                continue;
            }
            st.push(c);
        }

        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.peek());
            st.pop();
        }
        return sb.reverse().toString();
    }
}