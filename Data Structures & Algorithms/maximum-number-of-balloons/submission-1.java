class Solution {
    public int maxNumberOfBalloons(String text) {
        Map<Character,Integer> need = new HashMap<>();
        for(char c:"balloon".toCharArray()){
            need.put(c,need.getOrDefault(c,0)+1);
        }

        Map<Character,Integer> have = new HashMap<>();
        for(char c:text.toCharArray()){
            have.put(c,have.getOrDefault(c,0)+1);
        }

        int res = Integer.MAX_VALUE;
        for(var entry:need.entrySet()){
            char c=entry.getKey();
            int n=entry.getValue();
            int h=have.containsKey(c)?have.get(c):0;
            int f=h/n;
            res=Math.min(res,f);
        }
        return res;
    }
}