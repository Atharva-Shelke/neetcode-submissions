class Solution {
    public String reorganizeString(String s) {
        
        Map<Character,Integer> fmap = new HashMap<>();
        for(char c:s.toCharArray()){
            fmap.put(c,fmap.getOrDefault(c,0)+1);
        }

        record Pair(int frequency, Character character){};
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->{
            if(a.frequency()!=b.frequency()){
                return Integer.compare(b.frequency(),a.frequency());
            }
            return b.character().compareTo(a.character());
        });

        for(var entry:fmap.entrySet()){
            int f = entry.getValue();
            char c = entry.getKey();
            Pair p = new Pair(f,c);
            pq.offer(p);
        }

        StringBuilder res = new StringBuilder();
        int seat = 0;
        while(!pq.isEmpty()){
            Pair p1 = pq.poll();
            if(seat==0 || p1.character()!=res.charAt(seat-1)){
                res.append(p1.character());
                seat++;

                Pair p = new Pair(p1.frequency()-1,p1.character());
                if(p.frequency()>0){
                    pq.offer(p);
                }
            }
            else{
                if(pq.isEmpty()){
                    return "";
                }
                Pair p2 = pq.poll();
                res.append(p2.character());
                seat++;
                Pair p = new Pair(p2.frequency()-1,p2.character());
                if(p.frequency()>0){
                    pq.offer(p);
                }
                pq.offer(p1);
                
            }
            
        }
        return res.toString();
    }
}