class Solution {
    public List<String> letterCombinations(String digits) {
        Map<Character,String> phoneNo = new HashMap<>();
        phoneNo.put('2',"abc");
        phoneNo.put('3',"def");
        phoneNo.put('4',"ghi");
        phoneNo.put('5',"jkl");
        phoneNo.put('6',"mno");
        phoneNo.put('7',"pqrs");
        phoneNo.put('8',"tuv");
        phoneNo.put('9',"wxyz");

        int i=0, n=digits.length();
        StringBuilder sb = new StringBuilder();
        List<String> ans = new ArrayList<>();
        comb(digits, i, n, phoneNo, ans,sb);
        return ans;
    }

    void comb(String digits, int i, int n, Map<Character,String> phoneNo, List<String> ans, StringBuilder sb){
        if(digits.isEmpty()){
            return;
        }
        if(i==n){
            ans.add(sb.toString());
            return;
        }

        String options = phoneNo.get(digits.charAt(i));
        for(char c:options.toCharArray()){
            sb.append(c);
            comb(digits, i+1, n, phoneNo, ans,sb);
            sb.deleteCharAt(sb.length()-1);
        }
        return;
    }
}
