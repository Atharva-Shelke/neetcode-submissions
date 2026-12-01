class Solution {
    public int maxNumberOfBalloons(String text) {
        String balloon = "balloon";
        int[] need = new int[26];
        for(char c:balloon.toCharArray()){
            need[c-'a']++;
        }

        int[] have = new int[26];
        for(char c:text.toCharArray()){
            have[c-'a']++;
        }

        int res = Integer.MAX_VALUE;
        int i=0;
        while(i<26){
            if(need[i]>0){
                int frequency = have[i]/need[i];
                res=Math.min(res,frequency);
            }
            i++;
        }

        return res;
    }
}